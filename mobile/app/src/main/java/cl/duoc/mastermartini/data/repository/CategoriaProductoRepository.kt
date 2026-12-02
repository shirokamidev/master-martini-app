package cl.duoc.mastermartini.data.repository

import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity


class CategoriaProductoRepository(
    private val database: BaseDatosAplicacion,
    private val catalogoRemoto: CatalogoRemoto = CatalogoRemoto()
) {
    private val categoriaDao = database.categoriaProductoDao()
    val categorias = categoriaDao.observarCategorias()

    suspend fun guardar(nombre: String): Boolean {
        val categoria = categoriaDao.buscarNombre(nombre)
        if (categoria != null) return false
        catalogoRemoto.guardarCategoria(nombre)
        val guardada = categoriaDao.guardar(CategoriaProductoEntity(nombre = nombre)) > 0
        if (guardada) SincronizadorCategoriasSeguidas.sincronizar(database)
        return guardada
    }

    suspend fun actualizar(categoria: CategoriaProductoEntity, nuevoNombre: String): Boolean {
        val duplicada = categoriaDao.buscarNombre(nuevoNombre)
        if (duplicada != null && duplicada.id != categoria.id) return false
        catalogoRemoto.guardarCategoria(nuevoNombre, categoria.nombre)
        database.withTransaction {
            categoriaDao.actualizarNombre(categoria.id, nuevoNombre)
            database.productoDao().renombrarLinea(categoria.nombre, nuevoNombre)
        }
        SincronizadorCategoriasSeguidas.sincronizar(database, categoria.nombre, nuevoNombre)
        return true
    }

    suspend fun eliminar(categoria: CategoriaProductoEntity): Boolean {
        val existeProducto = database.productoDao().contarPorLinea(categoria.nombre) > 0
        if (existeProducto) return false
        catalogoRemoto.eliminarCategoria(categoria.nombre)
        categoriaDao.eliminar(categoria.id)
        SincronizadorCategoriasSeguidas.sincronizar(database)
        return true
    }
}
