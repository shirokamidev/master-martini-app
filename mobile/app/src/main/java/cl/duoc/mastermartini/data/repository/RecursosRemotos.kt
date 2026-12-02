package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.BuildConfig
import cl.duoc.mastermartini.data.remote.ApiService
import cl.duoc.mastermartini.data.remote.ErrorServicio
import cl.duoc.mastermartini.data.remote.RetrofitInstance
import cl.duoc.mastermartini.data.remote.IdentificadorMongo
import cl.duoc.mastermartini.data.remote.mensajeError
import com.google.gson.JsonObject

class RecursosRemotos(private val api: ApiService = RetrofitInstance.api) {
    suspend fun listarEmpresasPublicas(): List<JsonObject> {
        val respuesta = api.listarEmpresasPublicas()
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo consultar el directorio de empresas."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió el directorio de empresas.")
    }

    suspend fun listar(recurso: String): List<JsonObject> {
        val respuesta = api.listar(recurso)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo consultar $recurso."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió $recurso.")
    }

    suspend fun guardar(recurso: String, datos: JsonObject, id: String? = null): JsonObject {
        val respuesta = if (id == null) {
            api.crear(recurso, datos)
        } else {
            api.actualizar(recurso, IdentificadorMongo.validar(id), datos)
        }
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo guardar el registro."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió el registro guardado.")
    }

    suspend fun eliminar(recurso: String, id: String) {
        val respuesta = api.eliminar(recurso, IdentificadorMongo.validar(id))
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo eliminar el registro."))
        }
    }
}

internal fun JsonObject.texto(campo: String): String {
    val valor = get(campo)
    if (valor == null || valor.isJsonNull) {
        return ""
    }
    return valor.asString
}

internal fun JsonObject.entero(campo: String, defecto: Int = 0): Int {
    return texto(campo).toIntOrNull() ?: defecto
}

internal fun JsonObject.idMongo(): String = IdentificadorMongo.validar(texto("id"))

internal fun JsonObject.multimedia(campo: String): String {
    val ruta = texto(campo)
    if (ruta.startsWith("/api/")) {
        return BuildConfig.MARTINI_API_URL.trimEnd('/') + ruta
    }
    return ruta
}
