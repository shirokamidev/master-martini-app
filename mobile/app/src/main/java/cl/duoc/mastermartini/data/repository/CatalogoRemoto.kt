package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import cl.duoc.mastermartini.data.remote.ApiService
import cl.duoc.mastermartini.data.remote.RetrofitInstance
import cl.duoc.mastermartini.data.remote.mensajeError
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import com.google.gson.JsonObject

class CatalogoRemoto(private val api: ApiService = RetrofitInstance.api) {
    suspend fun listar(recurso: String): List<JsonObject> {
        val respuesta = api.listar(recurso)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo consultar el catálogo."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió el catálogo.")
    }

    suspend fun guardarCategoria(nombre: String, nombreAnterior: String? = null) {
        val categorias = listar("categorias-productos")
        val datos = JsonObject().apply { addProperty("nombre", nombre) }
        val respuesta = if (nombreAnterior == null) {
            api.crear("categorias-productos", datos)
        } else {
            val categoria = categorias.firstOrNull { it.get("nombre").asString == nombreAnterior }
                ?: throw ErrorServicio("La categoría no existe en el servidor.")
            api.actualizar("categorias-productos", categoria.get("id").asString, datos)
        }
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo guardar la categoría."))
        }
    }

    suspend fun eliminarCategoria(nombre: String) {
        val categoria = listar("categorias-productos").firstOrNull { it.get("nombre").asString == nombre }
            ?: throw ErrorServicio("La categoría no existe en el servidor.")
        val respuesta = api.eliminar("categorias-productos", categoria.get("id").asString)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo eliminar la categoría."))
        }
    }

    suspend fun guardarProducto(producto: ProductoEntity, skuAnterior: String? = null, idRemoto: String? = null): JsonObject {
        val categoria = listar("categorias-productos").firstOrNull { it.get("nombre").asString == producto.linea }
            ?: throw ErrorServicio("La categoría no existe en el servidor.")
        val datos = JsonObject().apply {
            addProperty("nombre", producto.nombre)
            addProperty("sku", producto.sku)
            addProperty("codigoBarras", producto.codigoBarras)
            addProperty("linea", producto.linea)
            addProperty("categoriaId", categoria.get("id").asString)
            addProperty("descripcion", producto.descripcion)
            addProperty("formato", producto.formato)
            addProperty("puntoFusion", producto.puntoFusion)
            addProperty("fluidez", producto.fluidez)
            addProperty("valoracionBase", producto.valoracionBase)
            addProperty("votosBase", producto.votosBase)
            addProperty("imagenUri", producto.imagenUri)
        }
        val respuesta = if (skuAnterior == null && idRemoto == null) {
            api.crear("productos", datos)
        } else {
            val anterior = listar("productos").firstOrNull {
                if (idRemoto != null) it.texto("id") == idRemoto else it.texto("sku") == skuAnterior
            }
                ?: throw ErrorServicio("El producto no existe en el servidor.")
            val idLocal = anterior.get("idLocal")
            if (idLocal != null && !idLocal.isJsonNull) {
                datos.add("idLocal", idLocal)
            }
            api.actualizar("productos", anterior.get("id").asString, datos)
        }
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo guardar el producto."))
        }
        return respuesta.body() ?: throw ErrorServicio("El servidor no devolvió el producto guardado.")
    }

    suspend fun eliminarProducto(sku: String, idRemoto: String? = null) {
        val producto = listar("productos").firstOrNull {
            if (idRemoto != null) it.texto("id") == idRemoto else it.texto("sku") == sku
        }
            ?: throw ErrorServicio("El producto no existe en el servidor.")
        val respuesta = api.eliminar("productos", producto.get("id").asString)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo eliminar el producto."))
        }
    }
}
