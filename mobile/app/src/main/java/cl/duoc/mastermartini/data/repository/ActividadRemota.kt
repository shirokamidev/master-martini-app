package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.FavoritoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProgresoModuloEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionProductoEntity
import cl.duoc.mastermartini.data.remote.IdentificadorMongo
import com.google.gson.JsonObject
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ActividadRemota(private val database: BaseDatosAplicacion, private val remoto: RecursosRemotos = RecursosRemotos()) {
    private val identificadores = database.identificadorRemotoDao()

    private suspend fun correo(usuarioId: Int): String {
        return database.usuarioDao().obtenerPorId(usuarioId)?.email
            ?: throw ErrorServicio("No se encontró el usuario.")
    }

    private suspend fun idRemoto(recurso: String, local: Int): String {
        return identificadores.buscarLocal(recurso, local)?.idRemoto
            ?: throw ErrorServicio("Actualiza el catálogo antes de continuar.")
    }

    suspend fun sincronizar(usuarioId: Int) = mutex.withLock {
        val correo = correo(usuarioId)
        val favoritos = remoto.listar("favoritos").filter { it.texto("usuarioId").equals(correo, true) }
        val progreso = remoto.listar("progreso-modulos").filter { it.texto("usuarioId").equals(correo, true) }
        val valoracionesProductos = remoto.listar("valoraciones-productos").filter { it.texto("usuarioId").equals(correo, true) }
        val valoracionesRecetas = remoto.listar("valoraciones-recetas").filter { it.texto("usuarioId").equals(correo, true) }
        val valoracionesContenidos = remoto.listar("valoraciones-contenidos").filter { it.texto("usuarioId").equals(correo, true) }
        database.withTransaction {
            database.valoracionProductoDao().quitarPorUsuario(usuarioId)
            database.valoracionContenidoDao().quitarRecetasPorUsuario(usuarioId)
            database.valoracionContenidoDao().quitarContenidosPorUsuario(usuarioId)
            for (valoracion in valoracionesProductos) {
                val local = identificadores.buscarRemoto("productos", valoracion.texto("productoId"))
                if (local != null) {
                    database.valoracionProductoDao().guardar(ValoracionProductoEntity(productoId = local.idLocal, usuarioId = usuarioId, puntuacion = valoracion.entero("puntuacion")))
                }
            }
            for (valoracion in valoracionesRecetas) {
                val local = identificadores.buscarRemoto("recetas", valoracion.texto("recetaId"))
                if (local != null) {
                    database.valoracionContenidoDao().guardar(ValoracionContenidoEntity(tipo = "RECETA", contenidoId = local.idLocal, usuarioId = usuarioId, puntuacion = valoracion.entero("puntuacion")))
                }
            }
            for (valoracion in valoracionesContenidos) {
                val local = identificadores.buscarRemoto("contenidos", valoracion.texto("contenidoId"))
                if (local != null) {
                    database.valoracionContenidoDao().guardar(ValoracionContenidoEntity(tipo = valoracion.texto("tipo"), contenidoId = local.idLocal, usuarioId = usuarioId, puntuacion = valoracion.entero("puntuacion")))
                }
            }
            val dao = database.favoritoDao()
            dao.eliminarPorUsuario(usuarioId)
            for (favorito in favoritos) {
                val tipo = favorito.texto("tipo")
                if (tipo !in listOf("PRODUCTO", "RECETA", "CURSO", "VIDEO")) {
                    continue
                }
                val recurso = IdentificadorMongo.recursoFavorito(tipo)
                val local = identificadores.buscarRemoto(recurso, favorito.texto("contenidoId"))
                if (local != null) {
                    dao.agregarFavorito(FavoritoEntity(usuarioId = usuarioId, tipoItem = tipo, itemId = local.idLocal))
                }
            }
            val moduloDao = database.moduloCursoDao()
            moduloDao.borrarProgresoPorUsuario(usuarioId)
            for (registro in progreso) {
                val local = identificadores.buscarRemoto("modulos", registro.texto("moduloId"))
                if (local != null) {
                    moduloDao.guardarProgreso(ProgresoModuloEntity(
                        usuarioId = usuarioId,
                        moduloId = local.idLocal,
                        completado = registro.texto("completado") == "true",
                        fechaActualizacion = registro.texto("fechaActualizacion").toLongOrNull() ?: 0L
                    ))
                }
            }
        }
    }

    suspend fun favorito(usuarioId: Int, tipo: String, itemId: Int, guardar: Boolean) = mutex.withLock {
        val correo = correo(usuarioId)
        val contenidoId = idRemoto(IdentificadorMongo.recursoFavorito(tipo), itemId)
        val existente = remoto.listar("favoritos").firstOrNull {
            it.texto("usuarioId").equals(correo, true) && it.texto("tipo") == tipo && it.texto("contenidoId") == contenidoId
        }
        val dao = database.favoritoDao()
        if (guardar) {
            if (existente == null) {
                val datos = JsonObject().apply {
                    addProperty("usuarioId", correo)
                    addProperty("tipo", tipo)
                    addProperty("contenidoId", contenidoId)
                }
                remoto.guardar("favoritos", datos)
            }
            dao.agregarFavorito(FavoritoEntity(usuarioId = usuarioId, tipoItem = tipo, itemId = itemId))
        } else {
            if (existente != null) {
                remoto.eliminar("favoritos", existente.idMongo())
            }
            dao.eliminarFavorito(usuarioId, tipo, itemId)
        }
    }

    suspend fun progreso(usuarioId: Int, moduloId: Int, completado: Boolean) = mutex.withLock {
        val correo = correo(usuarioId)
        val id = idRemoto("modulos", moduloId)
        val existente = remoto.listar("progreso-modulos").firstOrNull {
            it.texto("usuarioId").equals(correo, true) && it.texto("moduloId") == id
        }
        val fecha = System.currentTimeMillis()
        val datos = JsonObject().apply {
            addProperty("usuarioId", correo)
            addProperty("moduloId", id)
            addProperty("completado", completado)
            addProperty("fechaActualizacion", fecha)
        }
        remoto.guardar("progreso-modulos", datos, existente?.idMongo())
        database.moduloCursoDao().guardarProgreso(ProgresoModuloEntity(
            usuarioId = usuarioId, moduloId = moduloId, completado = completado, fechaActualizacion = fecha
        ))
    }

    suspend fun valoracion(usuarioId: Int, tipo: String, itemId: Int, puntuacion: Int?) = mutex.withLock {
        val correo = correo(usuarioId)
        val id = idRemoto(IdentificadorMongo.recursoFavorito(tipo), itemId)
        val recurso = when (tipo) {
            "PRODUCTO" -> "valoraciones-productos"
            "RECETA" -> "valoraciones-recetas"
            else -> "valoraciones-contenidos"
        }
        val campo = when (tipo) {
            "PRODUCTO" -> "productoId"
            "RECETA" -> "recetaId"
            else -> "contenidoId"
        }
        val existente = remoto.listar(recurso).firstOrNull {
            it.texto("usuarioId").equals(correo, true) && it.texto(campo) == id
        }
        if (puntuacion == null) {
            if (existente != null) {
                remoto.eliminar(recurso, existente.idMongo())
            }
            if (tipo == "PRODUCTO") {
                database.valoracionProductoDao().quitar(itemId, usuarioId)
            } else {
                database.valoracionContenidoDao().quitar(tipo, itemId, usuarioId)
            }
        } else {
            val datos = JsonObject().apply {
                addProperty("usuarioId", correo)
                addProperty(campo, id)
                addProperty("puntuacion", puntuacion)
                if (tipo == "CURSO" || tipo == "VIDEO") {
                    addProperty("tipo", tipo)
                }
            }
            remoto.guardar(recurso, datos, existente?.idMongo())
            if (tipo == "PRODUCTO") {
                database.valoracionProductoDao().guardar(ValoracionProductoEntity(productoId = itemId, usuarioId = usuarioId, puntuacion = puntuacion))
            } else {
                database.valoracionContenidoDao().guardar(ValoracionContenidoEntity(tipo = tipo, contenidoId = itemId, usuarioId = usuarioId, puntuacion = puntuacion))
            }
        }
    }

    companion object {
        private val mutex = Mutex()
    }
}
