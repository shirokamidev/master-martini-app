package cl.duoc.mastermartini.data.repository


import cl.duoc.mastermartini.data.local.room.dao.UsuarioDao
import cl.duoc.mastermartini.data.local.room.dao.InteresDao
import kotlinx.coroutines.flow.combine
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import kotlinx.coroutines.flow.Flow
import cl.duoc.mastermartini.data.remote.AccesoRemoto
import cl.duoc.mastermartini.data.remote.ApiService
import cl.duoc.mastermartini.data.remote.RetrofitInstance
import cl.duoc.mastermartini.domain.model.UbicacionesLocales
import com.google.gson.JsonObject
import cl.duoc.mastermartini.data.remote.ErrorServicio
import cl.duoc.mastermartini.data.remote.mensajeError


class UsuarioRepository(
    private val usuarioDao: UsuarioDao,
    private val interesesDao: InteresDao,
    private val api: ApiService = RetrofitInstance.api
) {

    fun obtenerUsuario(): Flow<UsuarioEntity?> {
        return combine(usuarioDao.obtenerUsuario(), interesesDao.observarUsuariosIntereses()) { usuario, relaciones ->
            usuario?.apply {
                interesesContenido = relaciones.filter { it.usuarioId == id }.joinToString(", ") { it.nombre }
            }
        }
    }

    suspend fun buscarPorEmail(email: String): UsuarioEntity? {
        return usuarioDao.buscarPorEmail(email)
    }

    suspend fun buscarPorRut(rut: String): UsuarioEntity? {
        val normalizado = rut.replace(".", "").replace("-", "").replace(" ", "").uppercase()
        return usuarioDao.buscarPorRutNormalizado(normalizado)
    }

    suspend fun obtenerPorId(id: Int): UsuarioEntity? {
        return usuarioDao.obtenerPorId(id)
    }

    suspend fun guardarUsuario(usuario: UsuarioEntity): Long {
        val id = usuarioDao.guardarUsuario(usuario)
        if (usuario.interesesContenido.isNotBlank()) {
            interesesDao.guardarNombres(if (usuario.id > 0) usuario.id else id.toInt(), usuario.interesesContenido.split(","))
        }
        return id
    }

    suspend fun iniciarSesion(correo: String, clave: String): UsuarioEntity? {
        RetrofitInstance.token = null
        val sesion = AccesoRemoto(api).iniciarSesion(correo, clave) ?: return null
        RetrofitInstance.token = sesion.token
        try {
            val perfil = buscarPerfilRemoto(sesion.correo)
                ?: throw ErrorServicio("La cuenta no tiene un perfil registrado.")
            val anterior = usuarioDao.buscarPorEmail(sesion.correo)
            val usuario = UsuarioEntity(
                id = anterior?.id ?: 0,
                primerNombre = texto(perfil, "primerNombre"),
                segundoNombre = texto(perfil, "segundoNombre"),
                primerApellido = texto(perfil, "primerApellido"),
                segundoApellido = texto(perfil, "segundoApellido"),
                email = sesion.correo,
                password = "",
                telefono = texto(perfil, "telefono"),
                comunaId = UbicacionesLocales.idComuna(texto(perfil, "comuna")),
                tipoCuenta = sesion.rol,
                razonSocial = texto(perfil, "razonSocial").ifBlank { null },
                rutNumero = texto(perfil, "rutNumero").ifBlank { null },
                rutDv = texto(perfil, "rutDv").ifBlank { null },
                giroComercial = texto(perfil, "giroComercial").ifBlank { null },
                tamanoNegocio = texto(perfil, "tamanoNegocio")
            )
            if (usuario.comunaId <= 0) {
                throw ErrorServicio("El perfil no tiene una comuna válida.")
            }
            usuarioDao.guardarUsuario(usuario)
            val guardado = usuarioDao.buscarPorEmail(sesion.correo)
                ?: throw ErrorServicio("No se pudo actualizar el perfil local.")
            sincronizarIntereses(guardado.id)
            return guardado
        } catch (error: Exception) {
            RetrofitInstance.token = null
            throw error
        }
    }

    suspend fun registrarUsuario(usuario: UsuarioEntity): Long {
        RetrofitInstance.token = null
        val acceso = AccesoRemoto(api)
        val sesion = try {
            acceso.registrar(usuario.email, usuario.nombre, usuario.password, usuario.tipoCuenta)
        } catch (error: retrofit2.HttpException) {
            if (error.code() != 409) {
                throw error
            }
            acceso.iniciarSesion(usuario.email, usuario.password)
                ?: throw ErrorServicio("El correo ya está registrado.")
        }
        if (sesion.rol != usuario.tipoCuenta) {
            throw ErrorServicio("El correo ya está registrado con otro tipo de cuenta.")
        }
        RetrofitInstance.token = sesion.token
        try {
            if (buscarPerfilRemoto(sesion.correo) != null) {
                throw ErrorServicio("El correo ya está registrado. Inicia sesión.")
            }
            val datos = datosPerfil(usuario.copy(email = sesion.correo), sesion.correo)
            val respuesta = api.crear("perfiles", datos)
            if (!respuesta.isSuccessful) {
                throw ErrorServicio(respuesta.mensajeError("La cuenta se creó, pero no se pudo registrar su perfil (${respuesta.code()})."))
            }
            val copia = usuario.copy(email = sesion.correo, password = "")
            copia.interesesContenido = usuario.interesesContenido
            guardarUsuario(copia)
            val guardado = usuarioDao.buscarPorEmail(sesion.correo)
                ?: throw ErrorServicio("No se pudo actualizar el perfil local.")
            guardarIntereses(guardado.id, copia.tamanoNegocio, copia.interesesContenido)
            return guardado.id.toLong()
        } catch (error: Exception) {
            RetrofitInstance.token = null
            throw error
        }
    }

    suspend fun verificarClave(usuario: UsuarioEntity, clave: String): Boolean {
        return AccesoRemoto(api).iniciarSesion(usuario.email, clave) != null
    }

    private suspend fun buscarPerfilRemoto(correo: String): JsonObject? {
        val respuesta = api.listar("perfiles")
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo consultar el perfil (${respuesta.code()})."))
        }
        return respuesta.body()?.firstOrNull { texto(it, "correo").equals(correo, ignoreCase = true) }
    }

    private fun texto(datos: JsonObject, campo: String): String {
        val valor = datos.get(campo)
        if (valor == null || valor.isJsonNull) {
            return ""
        }
        return valor.asString
    }

    private fun datosPerfil(usuario: UsuarioEntity, correo: String): JsonObject {
        return JsonObject().apply {
            addProperty("usuarioId", correo)
            addProperty("correo", correo)
            addProperty("email", correo)
            addProperty("nombre", usuario.nombre)
            addProperty("primerNombre", usuario.primerNombre)
            addProperty("segundoNombre", usuario.segundoNombre)
            addProperty("primerApellido", usuario.primerApellido)
            addProperty("segundoApellido", usuario.segundoApellido)
            addProperty("telefono", usuario.telefono)
            addProperty("comuna", usuario.comuna)
            addProperty("comunaId", usuario.comunaId)
            addProperty("tipoCuenta", usuario.tipoCuenta)
            addProperty("razonSocial", usuario.razonSocial)
            addProperty("rutNumero", usuario.rutNumero)
            addProperty("rutDv", usuario.rutDv)
            addProperty("giroComercial", usuario.giroComercial)
            addProperty("tamanoNegocio", usuario.tamanoNegocio)
        }
    }

    suspend fun activarSesion(usuarioId: Int): Int {
        return usuarioDao.activarSesionUnica(usuarioId)
    }

    suspend fun desactivarSesiones(): Int {
        RetrofitInstance.token = null
        return usuarioDao.desactivarSesiones()
    }

    suspend fun cerrarTodasLasSesiones(): Int {
        RetrofitInstance.token = null
        return usuarioDao.cerrarTodasLasSesiones()
    }

    suspend fun guardarIntereses(id: Int, tamano: String, intereses: String) {
        val usuario = usuarioDao.obtenerPorId(id) ?: throw ErrorServicio("No se encontró el usuario.")
        val remoto = RecursosRemotos(api)
        val perfil = buscarPerfilRemoto(usuario.email)
            ?: throw ErrorServicio("No se encontró el perfil en el servidor.")
        val nombres = intereses.split(",").map { it.trim() }
            .filter { it.isNotBlank() }.distinctBy { it.lowercase() }
        val existentes = remoto.listar("intereses").filter {
            it.texto("usuarioId").equals(usuario.email, ignoreCase = true)
        }

        perfil.addProperty("tamanoNegocio", tamano)
        remoto.guardar("perfiles", perfil, perfil.idMongo())

        for (nombre in nombres) {
            val anterior = existentes.firstOrNull { it.texto("nombre").equals(nombre, ignoreCase = true) }
            if (anterior == null || anterior.texto("activo") == "false") {
                val datos = JsonObject().apply {
                    addProperty("usuarioId", usuario.email)
                    addProperty("nombre", nombre)
                    addProperty("personalizado", false)
                    addProperty("activo", true)
                }
                remoto.guardar("intereses", datos, anterior?.idMongo())
            }
        }

        for (anterior in existentes) {
            if (nombres.none { it.equals(anterior.texto("nombre"), ignoreCase = true) }) {
                remoto.eliminar("intereses", anterior.idMongo())
            }
        }

        usuarioDao.guardarTamanoNegocio(id, tamano)
        interesesDao.guardarNombres(id, nombres)
    }

    suspend fun obtenerFotoPerfil(id: Int): String {
        val usuario = usuarioDao.obtenerPorId(id) ?: throw ErrorServicio("No se encontró el usuario.")
        val perfil = buscarPerfilRemoto(usuario.email) ?: throw ErrorServicio("No se encontró el perfil.")
        return perfil.multimedia("imagenUri")
    }

    suspend fun sincronizarIntereses(id: Int) {
        val usuario = usuarioDao.obtenerPorId(id) ?: return
        val registros = RecursosRemotos(api).listar("intereses").filter {
            it.texto("usuarioId").equals(usuario.email, ignoreCase = true) && it.texto("activo") != "false"
        }
        interesesDao.guardarNombres(id, registros.map { it.texto("nombre") })
    }

    suspend fun actualizarPerfil(usuario: UsuarioEntity) {
        val anterior = usuarioDao.obtenerPorId(usuario.id)
            ?: throw ErrorServicio("No se encontró la cuenta.")
        if (!usuario.email.equals(anterior.email, ignoreCase = true)) {
            throw ErrorServicio("El cambio de correo no está habilitado en el servidor.")
        }
        val perfil = buscarPerfilRemoto(anterior.email)
            ?: throw ErrorServicio("No se encontró el perfil en el servidor.")
        val identificador = texto(perfil, "id")
        val datos = datosPerfil(usuario, anterior.email)
        datos.addProperty("imagenUri", perfil.texto("imagenUri"))
        val respuesta = api.actualizar("perfiles", identificador, datos)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo actualizar el perfil (${respuesta.code()})."))
        }
        guardarUsuario(usuario.copy(email = anterior.email, password = ""))
    }

    suspend fun cambiarContrasena(usuario: UsuarioEntity, actual: String, nueva: String) {
        val datos = JsonObject().apply {
            addProperty("actual", actual)
            addProperty("nueva", nueva)
        }
        val respuesta = api.actualizar("accesos", "clave", datos)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo actualizar la contraseña (${respuesta.code()})."))
        }
        guardarUsuario(usuario.copy(password = ""))
    }

    suspend fun eliminarCuenta(usuarioId: Int, clave: String) {
        val usuario = usuarioDao.obtenerPorId(usuarioId) ?: throw ErrorServicio("No se encontró la cuenta.")
        val datos = JsonObject().apply { addProperty("clave", clave) }
        val respuesta = api.desactivarCuenta(datos)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo desactivar la cuenta."))
        }
        usuarioDao.marcarActiva(usuario.id, false)
        usuarioDao.cerrarSesion()
        RetrofitInstance.token = null
    }

    suspend fun cerrarSesion(): Int {
        RetrofitInstance.token = null
        return usuarioDao.cerrarSesion()
    }
}
