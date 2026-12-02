package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ProductoDao
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import kotlinx.coroutines.flow.Flow


class ProductoRepository(
    private val productoDao: ProductoDao
) {

    fun obtenerTodos(): Flow<List<ProductoEntity>> {
        return productoDao.obtenerTodos()
    }

    fun obtenerPorLinea(linea: String): Flow<List<ProductoEntity>> {
        return productoDao.obtenerPorLinea(linea)
    }

    suspend fun obtenerPorId(id: Int): ProductoEntity? {
        return productoDao.obtenerPorId(id)
    }

    suspend fun buscarPorCodigoBarras(codigo: String): ProductoEntity? {
        return productoDao.buscarPorCodigoBarras(codigo)
    }

    suspend fun toggleFavorito(id: Int, estadoActual: Boolean): Int {
        return productoDao.actualizarFavorito(id = id, esFavorito = !estadoActual)
    }
}
