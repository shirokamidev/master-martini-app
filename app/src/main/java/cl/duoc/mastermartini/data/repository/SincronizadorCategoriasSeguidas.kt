package cl.duoc.mastermartini.data.repository

import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.InteresEntity
import kotlinx.coroutines.flow.first

object SincronizadorCategoriasSeguidas {
    suspend fun sincronizar(database: BaseDatosAplicacion, previousName: String = "", currentName: String = "") {
        val names = (
            database.categoriaProductoDao().observarCategorias().first().map { it.nombre } +
                database.categoriaRecetaDao().observarTodas().first().map { it.nombre } +
                database.categoriaContenidoDao().observar().first().map { it.nombre }
            ).map { it.trim() }.filter { it.isNotBlank() }.distinctBy { it.lowercase() }
        val availableNames = names.map { it.lowercase() }.toSet()
        database.withTransaction {
            val dao = database.interesesDao()
            names.forEach { name ->
                if (dao.buscarId(name) == null) {
                    dao.insertarInteres(InteresEntity(nombre = name))
                } else {
                    dao.activar(name)
                }
            }
            if (previousName.isNotBlank() && currentName.isNotBlank() &&
                !previousName.equals(currentName, true) && previousName.lowercase() !in availableNames
            ) {
                val previousId = dao.buscarId(previousName)
                val currentId = dao.buscarIdDisponible(currentName)
                if (previousId != null && currentId != null && previousId != currentId) {
                    dao.transferirSeguimientos(previousId, currentId)
                }
            }
            dao.obtenerTodos().filter { it.nombre.lowercase() !in availableNames }.forEach { category ->
                dao.eliminarVinculosPorInteres(category.id)
                dao.desactivarPorId(category.id)
            }
        }
    }
}
