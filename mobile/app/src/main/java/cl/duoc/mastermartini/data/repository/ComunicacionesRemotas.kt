package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.*
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ComunicacionesRemotas(private val database: BaseDatosAplicacion, private val remoto: RecursosRemotos = RecursosRemotos(), private val context: android.content.Context? = null) {
    private val gestion = GestionRemota(database, remoto)
    private val ids = database.identificadorRemotoDao()

    suspend fun sincronizar(usuarioId: Int) = mutex.withLock {
        val correo = gestion.correo(usuarioId)
        val perfiles = remoto.listar("perfiles")
        val usuarioActivo = database.usuarioDao().obtenerPorId(usuarioId)
        val cuentas = if (usuarioActivo?.tipoCuenta == "ADMIN") remoto.listar("cuentas") else emptyList()
        val inactivas = cuentas.filter { it.texto("activa") == "false" }.map { it.texto("correo") }.toSet()
        for (perfil in perfiles) {
            val email = perfil.texto("correo")
            if (email in inactivas) {
                val anterior = database.usuarioDao().buscarPorEmail(email)
                if (anterior != null) {
                    database.usuarioDao().marcarActiva(anterior.id, false)
                }
                continue
            }
            val comuna = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(perfil.texto("comuna"))
            if (comuna <= 0) {
                continue
            }
            val anterior = database.usuarioDao().buscarPorEmail(email)
            database.usuarioDao().guardarUsuario(UsuarioEntity(
                id = anterior?.id ?: 0,
                primerNombre = perfil.texto("primerNombre"), segundoNombre = perfil.texto("segundoNombre"),
                primerApellido = perfil.texto("primerApellido"), segundoApellido = perfil.texto("segundoApellido"),
                email = email, password = "", telefono = perfil.texto("telefono"), comunaId = comuna,
                tipoCuenta = perfil.texto("tipoCuenta"), razonSocial = perfil.texto("razonSocial").ifBlank { null },
                rutNumero = perfil.texto("rutNumero").ifBlank { null }, rutDv = perfil.texto("rutDv").ifBlank { null },
                giroComercial = perfil.texto("giroComercial").ifBlank { null }, esSesionActiva = anterior?.esSesionActiva ?: false,
                tamanoNegocio = perfil.texto("tamanoNegocio")
            ))
        }
        val consultas = remoto.listar("consultas")
        val mensajes = remoto.listar("mensajes")
        database.withTransaction {
            for (consulta in consultas) {
                guardarConsulta(consulta)
            }
            for (mensaje in mensajes) {
                guardarMensaje(mensaje)
            }
        }
        guardarAvisos(usuarioId)
    }

    suspend fun sincronizarAvisos(usuarioId: Int) = mutex.withLock {
        guardarAvisos(usuarioId)
    }

    private suspend fun guardarAvisos(usuarioId: Int) {
        val correo = gestion.correo(usuarioId)
        val usuarioActivo = database.usuarioDao().obtenerPorId(usuarioId)
        val avisos = remoto.listar("notificaciones")
        val lecturas = remoto.listar("lecturas").filter { it.texto("usuarioId") == correo }
        database.withTransaction {
            val vigentes = avisos.filter { it.texto("ocultaHistorialPublicacion") != "true" && it.texto("tipo") != "FAVORITOS" }
            val idsVigentes = vigentes.map { it.idMongo() }.toSet()
            for (vinculo in ids.listar("notificaciones")) {
                val previo = database.notificacionDao().buscarNotificacion(vinculo.idLocal)
                if (previo != null && (previo.usuarioId == null || previo.usuarioId == usuarioId || usuarioActivo?.tipoCuenta in listOf("ADMIN", "MARKETING")) && vinculo.idRemoto !in idsVigentes) {
                    context?.let { cl.duoc.mastermartini.data.notification.EmisorNotificacionesLocales(it).cancelar(vinculo.idLocal) }
                    database.notificacionDao().eliminarRemota(vinculo.idLocal)
                    ids.eliminar("notificaciones", vinculo.idRemoto)
                }
            }
            for (aviso in vigentes) {
                val destinatario = aviso.texto("usuarioId")
                val esPersonal = usuarioActivo?.tipoCuenta in listOf("ADMIN", "MARKETING")
                val avisoPersonal = aviso.texto("audiencia") == "PERSONAL_CONTACTO"
                if (avisoPersonal && !esPersonal) {
                    continue
                }
                val destinoLocal = if (avisoPersonal) usuarioId else if (destinatario.isBlank()) null else database.usuarioDao().buscarPorEmail(destinatario)?.id
                if (destinatario.isNotBlank() && (destinoLocal == null || (destinatario != correo && (!esPersonal || aviso.texto("tipo") != "NOVEDADES")))) {
                    continue
                }
                val id = aviso.idMongo()
                val local = ids.buscarRemoto("notificaciones", id)?.idLocal ?: 0
                val previo = database.notificacionDao().buscarNotificacion(local)
                val lectura = lecturas.firstOrNull { it.texto("notificacionId") == id }
                val entidad = NotificacionEntity(
                    id = local, usuarioId = destinoLocal,
                    titulo = aviso.texto("titulo"), descripcion = aviso.texto("descripcion"),
                    tipo = aviso.texto("tipo").ifBlank { "NOVEDADES" }, fecha = aviso.fecha(),
                    leida = lectura?.texto("leida") == "true",
                    entregadaSistema = if (previo?.usuarioId == destinoLocal) previo?.entregadaSistema ?: false else false,
                    rutaDestino = rutaLocal(aviso.texto("rutaDestino")), ocultaHistorialPublicacion = aviso.texto("ocultaHistorialPublicacion") == "true"
                )
                val guardado = database.notificacionDao().guardar(entidad).toInt()
                gestion.vincular("notificaciones", id, if (local > 0) local else guardado)
                val clave = if (local > 0) local else guardado
                if (lectura?.texto("leida") == "true" && destinoLocal == null) {
                    database.notificacionDao().registrarLectura(usuarioId, clave)
                    database.notificacionDao().marcarLectura(usuarioId, clave)
                }
                if (lectura?.texto("oculta") == "true") {
                    database.notificacionDao().registrarOculta(usuarioId, clave)
                    database.notificacionDao().marcarOculta(usuarioId, clave)
                }
            }
        }
    }

    suspend fun guardarConsulta(datos: JsonObject) {
        val id = datos.idMongo()
        val correo = datos.texto("usuarioId")
        val estado = datos.texto("estado").ifBlank { "Recibida" }
        if (correo.isNotBlank()) {
            val usuario = database.usuarioDao().buscarPorEmail(correo) ?: return
            val anterior = database.consultaContactoDao().observarTodas().first().firstOrNull {
                it.usuarioId == usuario.id && it.asunto == datos.texto("asunto") && it.mensaje == datos.texto("mensaje") && ids.buscarLocal("consultas", it.id) == null
            }
            val local = ids.buscarRemoto("consultas", id)?.idLocal ?: anterior?.id ?: 0
            val entidad = ConsultaContactoEntity(local, usuario.id, datos.texto("asunto"), datos.texto("mensaje"), datos.fecha(), datos.texto("actividad"), estado, datos.texto("respuesta"), datos.texto("ocultaHistorial") == "true")
            val guardado = database.consultaContactoDao().guardar(entidad).toInt()
            gestion.vincular("consultas", id, if (local > 0) local else guardado)
        } else {
            val dao = database.consultaInvitadoDao()
            val local = ids.buscarRemoto("consultas_invitados", id)?.idLocal ?: 0
            val anterior = dao.observarConsultas().first().firstOrNull { it.id == local }
            val contacto = anterior?.contactoId ?: dao.guardarContacto(ContactoInvitadoEntity(
                primerNombre = datos.texto("primerNombre"), segundoNombre = datos.texto("segundoNombre"), primerApellido = datos.texto("primerApellido"), segundoApellido = datos.texto("segundoApellido"), correo = datos.texto("correo"), telefono = datos.texto("telefono"), razonSocial = datos.texto("razonSocial"), codigoPostal = datos.texto("codigoPostal"), region = datos.texto("region"), comunicaciones = datos.texto("comunicaciones") == "true"
            )).toInt()
            val guardado = dao.guardarConsulta(ConsultaInvitadoEntity(local, contacto, datos.texto("asunto"), datos.texto("actividad"), datos.texto("mensaje"), datos.fecha(), estado)).toInt()
            gestion.vincular("consultas_invitados", id, if (local > 0) local else guardado)
        }
    }

    private suspend fun guardarMensaje(datos: JsonObject) {
        val id = datos.idMongo()
        val autor = database.usuarioDao().buscarPorEmail(datos.texto("autorUsuarioId")) ?: return
        val consulta = ids.buscarRemoto("consultas", datos.texto("consultaId"))
        if (consulta != null) {
            val local = ids.buscarRemoto("mensajes", id)?.idLocal ?: 0
            val guardado = database.consultaContactoDao().guardarMensaje(ConsultaMensajeEntity(local, consulta.idLocal, autor.id, datos.texto("texto"), datos.fecha())).toInt()
            gestion.vincular("mensajes", id, if (local > 0) local else guardado)
        } else {
            val invitado = ids.buscarRemoto("consultas_invitados", datos.texto("consultaId")) ?: return
            val local = ids.buscarRemoto("mensajes_invitados", id)?.idLocal ?: 0
            val guardado = database.consultaInvitadoDao().guardarRespuesta(RespuestaConsultaInvitadoEntity(local, invitado.idLocal, autor.id, datos.texto("texto"), datos.fecha())).toInt()
            gestion.vincular("mensajes_invitados", id, if (local > 0) local else guardado)
        }
    }

    suspend fun responder(local: Int, texto: String, invitado: Boolean, administrador: Boolean) {
        val recurso = if (invitado) "consultas_invitados" else "consultas"
        val id = gestion.id(recurso, local)
        val datos = JsonObject().apply {
            addProperty("consultaId", id)
            addProperty("texto", texto)
        }
        guardarMensaje(remoto.guardar("mensajes", datos))
        if (administrador) {
            cambiarConsulta(local, invitado, "Respondida")
        }
    }

    suspend fun cambiarConsulta(local: Int, invitado: Boolean, estado: String? = null, oculta: Boolean = false) {
        val id = gestion.id(if (invitado) "consultas_invitados" else "consultas", local)
        val datos = remoto.listar("consultas").firstOrNull { it.idMongo() == id } ?: throw ErrorServicio("Consulta inexistente.")
        if (estado != null) {
            datos.addProperty("estado", estado)
        }
        if (oculta) {
            datos.addProperty("ocultaHistorial", true)
        }
        guardarConsulta(remoto.guardar("consultas", datos, id))
    }

    suspend fun notificar(usuarioId: Int?, aviso: NotificacionEntity): Long {
        val datos = gestion.datos(aviso)
        datos.addProperty("usuarioId", gestion.correo(usuarioId))
        datos.addProperty("rutaDestino", rutaRemota(aviso.rutaDestino))
        val guardado = remoto.guardar("notificaciones", datos)
        return database.withTransaction {
            val existente = ids.buscarRemoto("notificaciones", guardado.idMongo())
            if (existente != null) {
                existente.idLocal.toLong()
            } else {
                val local = database.notificacionDao().guardar(aviso)
                gestion.vincular("notificaciones", guardado.idMongo(), local.toInt())
                local
            }
        }
    }

    suspend fun lectura(usuarioId: Int, notificacionId: Int, leida: Boolean, oculta: Boolean) {
        val id = ids.buscarLocal("notificaciones", notificacionId)?.idRemoto ?: return
        val correo = gestion.correo(usuarioId)
        val anterior = remoto.listar("lecturas").firstOrNull { it.texto("usuarioId") == correo && it.texto("notificacionId") == id }
        val datos = anterior ?: JsonObject()
        datos.addProperty("usuarioId", correo)
        datos.addProperty("notificacionId", id)
        if (leida) {
            datos.addProperty("leida", true)
        }
        if (oculta) {
            datos.addProperty("oculta", true)
        }
        remoto.guardar("lecturas", datos, anterior?.idMongo())
    }

    suspend fun ocultarPublicacion(titulo: String, descripcion: String) = mutex.withLock {
        for (aviso in remoto.listar("notificaciones")) {
            if (aviso.texto("tipo") == "NOVEDADES" && aviso.texto("titulo") == titulo && aviso.texto("descripcion") == descripcion) {
                aviso.addProperty("ocultaHistorialPublicacion", true)
                remoto.guardar("notificaciones", aviso, aviso.idMongo())
                val local = ids.buscarRemoto("notificaciones", aviso.idMongo())?.idLocal
                if (local != null) context?.let { cl.duoc.mastermartini.data.notification.EmisorNotificacionesLocales(it).cancelar(local) }
            }
        }
        database.notificacionDao().ocultarPublicacion(titulo, descripcion)
    }

    private fun recursoRuta(ruta: String): String? = when (ruta) {
        "detalle_producto/" -> "productos"
        "detalle_receta/" -> "recetas"
        "detalle_contenido/" -> "contenidos"
        "contacto?consultaId=" -> "consultas"
        else -> null
    }

    private suspend fun rutaRemota(ruta: String): String {
        val prefijo = listOf("detalle_producto/", "detalle_receta/", "detalle_contenido/", "contacto?consultaId=").firstOrNull { ruta.startsWith(it) } ?: return ruta
        val recurso = recursoRuta(prefijo) ?: return ruta
        val local = ruta.removePrefix(prefijo).toIntOrNull() ?: return ruta
        val id = ids.buscarLocal(recurso, local)?.idRemoto ?: return when (recurso) {
            "productos" -> "catalogo"
            "recetas" -> "recetas"
            "contenidos" -> "cursos"
            else -> "contacto"
        }
        return prefijo + id
    }

    private suspend fun rutaLocal(ruta: String): String {
        val prefijo = listOf("detalle_producto/", "detalle_receta/", "detalle_contenido/", "contacto?consultaId=").firstOrNull { ruta.startsWith(it) } ?: return ruta
        val recurso = recursoRuta(prefijo) ?: return ruta
        val id = ids.buscarRemoto(recurso, ruta.removePrefix(prefijo))?.idLocal ?: return when (recurso) {
            "productos" -> "catalogo"
            "recetas" -> "recetas"
            "contenidos" -> "cursos"
            else -> "contacto"
        }
        return prefijo + id
    }

    private fun JsonObject.fecha(): Long = texto("fecha").toLongOrNull() ?: System.currentTimeMillis()

    companion object {
        private val mutex = Mutex()
    }
}
