package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.RecetaDao
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import kotlinx.coroutines.flow.Flow


class RecetaRepository(
    private val recetaDao: RecetaDao
) {

    fun obtenerTodas(): Flow<List<RecetaEntity>> {
        return recetaDao.obtenerTodas()
    }

    suspend fun obtenerPorId(id: Int): RecetaEntity? {
        return recetaDao.obtenerPorId(id)
    }

    suspend fun toggleFavorita(id: Int, estadoActual: Boolean): Int {
        return recetaDao.actualizarFavorita(id = id, esFavorita = !estadoActual)
    }
}
