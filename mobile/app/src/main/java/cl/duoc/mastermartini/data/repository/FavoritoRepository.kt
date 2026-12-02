package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.FavoritoDao
import cl.duoc.mastermartini.data.local.room.entity.FavoritoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import kotlinx.coroutines.flow.Flow


class FavoritoRepository(
    private val favoritoDao: FavoritoDao,
    private val actividadRemota: ActividadRemota? = null
) {
    fun idsProductos(usuarioId: Int): Flow<List<Int>> = favoritoDao.obtenerIdsProductosFavoritos(usuarioId)
    fun idsRecetas(usuarioId: Int): Flow<List<Int>> = favoritoDao.obtenerIdsRecetasFavoritas(usuarioId)
    fun idsCursos(usuarioId: Int): Flow<List<Int>> = favoritoDao.obtenerIdsCursosFavoritos(usuarioId)
    fun idsVideos(usuarioId: Int): Flow<List<Int>> = favoritoDao.obtenerIdsVideosFavoritos(usuarioId)
    fun videos(usuarioId: Int): Flow<List<cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity>> = favoritoDao.obtenerVideosFavoritos(usuarioId)
    fun cursos(usuarioId: Int): Flow<List<cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity>> = favoritoDao.obtenerCursosFavoritos(usuarioId)
    fun productos(usuarioId: Int): Flow<List<ProductoEntity>> = favoritoDao.obtenerProductosFavoritos(usuarioId)
    fun recetas(usuarioId: Int): Flow<List<RecetaEntity>> = favoritoDao.obtenerRecetasFavoritas(usuarioId)

    suspend fun cambiar(usuarioId: Int, tipoItem: String, itemId: Int, esFavorito: Boolean) {
        if (usuarioId <= 0) {
            return
        }
        if (actividadRemota != null) {
            actividadRemota.favorito(usuarioId, tipoItem, itemId, !esFavorito)
            return
        }
        if (esFavorito) {
            favoritoDao.eliminarFavorito(usuarioId, tipoItem, itemId)
        } else {
            favoritoDao.agregarFavorito(FavoritoEntity(usuarioId = usuarioId, tipoItem = tipoItem, itemId = itemId))
        }
    }

    suspend fun quitar(usuarioId: Int, tipoItem: String, itemId: Int) {
        if (usuarioId <= 0) {
            return
        }
        if (actividadRemota != null) {
            actividadRemota.favorito(usuarioId, tipoItem, itemId, false)
        } else {
            favoritoDao.eliminarFavorito(usuarioId, tipoItem, itemId)
        }
    }
}
