package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoCursoEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoVideoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Dao
interface FavoritoDao {
    @Query("SELECT productoId FROM favorito_producto WHERE usuarioId = :usuarioId")
    fun obtenerIdsProductosFavoritos(usuarioId: Int): Flow<List<Int>>

    @Query("SELECT recetaId FROM favorito_receta WHERE usuarioId = :usuarioId")
    fun obtenerIdsRecetasFavoritas(usuarioId: Int): Flow<List<Int>>

    @Query("SELECT cursoId FROM favorito_curso WHERE usuarioId = :usuarioId")
    fun obtenerIdsCursosFavoritos(usuarioId: Int): Flow<List<Int>>

    @Query("SELECT videoId FROM favorito_video WHERE usuarioId = :usuarioId")
    fun obtenerIdsVideosFavoritos(usuarioId: Int): Flow<List<Int>>

    @Query("SELECT c.* FROM contenido_tecnico c INNER JOIN favorito_video f ON c.id = f.videoId WHERE f.usuarioId = :usuarioId AND c.tipo = 'VIDEO'")
    fun obtenerVideosFavoritos(usuarioId: Int): Flow<List<ContenidoTecnicoEntity>>

    @Query("SELECT c.* FROM contenido_tecnico c INNER JOIN favorito_curso f ON c.id = f.cursoId WHERE f.usuarioId = :usuarioId AND c.tipo = 'CURSO'")
    fun obtenerCursosFavoritos(usuarioId: Int): Flow<List<ContenidoTecnicoEntity>>

    @Query("SELECT p.* FROM producto p INNER JOIN favorito_producto f ON p.id = f.productoId WHERE f.usuarioId = :usuarioId")
    fun obtenerProductosFavoritos(usuarioId: Int): Flow<List<ProductoEntity>>

    @Query("SELECT r.* FROM receta r INNER JOIN favorito_receta f ON r.id = f.recetaId WHERE f.usuarioId = :usuarioId")
    fun obtenerRecetasFavoritas(usuarioId: Int): Flow<List<RecetaEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun agregarProducto(favorito: FavoritoProductoEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun agregarReceta(favorito: FavoritoRecetaEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun agregarCurso(favorito: FavoritoCursoEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun agregarVideo(favorito: FavoritoVideoEntity): Long

    @Query("DELETE FROM favorito_producto WHERE usuarioId = :usuarioId AND productoId = :itemId")
    suspend fun quitarProducto(usuarioId: Int, itemId: Int): Int

    @Query("DELETE FROM favorito_receta WHERE usuarioId = :usuarioId AND recetaId = :itemId")
    suspend fun quitarReceta(usuarioId: Int, itemId: Int): Int

    @Query("DELETE FROM favorito_curso WHERE usuarioId = :usuarioId AND cursoId = :itemId")
    suspend fun quitarCurso(usuarioId: Int, itemId: Int): Int

    @Query("DELETE FROM favorito_video WHERE usuarioId = :usuarioId AND videoId = :itemId")
    suspend fun quitarVideo(usuarioId: Int, itemId: Int): Int

    @Query("SELECT tipo FROM contenido_tecnico WHERE id = :id LIMIT 1")
    suspend fun tipoContenido(id: Int): String?

    @Transaction
    suspend fun agregarFavorito(favorito: FavoritoEntity): Long {
        if (favorito.usuarioId <= 0 || favorito.itemId <= 0) return -1L
        return when (favorito.tipoItem) {
            "PRODUCTO" -> agregarProducto(FavoritoProductoEntity(usuarioId = favorito.usuarioId, productoId = favorito.itemId))
            "RECETA" -> agregarReceta(FavoritoRecetaEntity(usuarioId = favorito.usuarioId, recetaId = favorito.itemId))
            "CURSO" -> if (tipoContenido(favorito.itemId) == "CURSO") agregarCurso(FavoritoCursoEntity(usuarioId = favorito.usuarioId, cursoId = favorito.itemId)) else -1L
            "VIDEO" -> if (tipoContenido(favorito.itemId) == "VIDEO") agregarVideo(FavoritoVideoEntity(usuarioId = favorito.usuarioId, videoId = favorito.itemId)) else -1L
            else -> -1L
        }
    }

    @Transaction
    suspend fun eliminarFavorito(usuarioId: Int, tipoItem: String, itemId: Int): Int = when (tipoItem) {
        "PRODUCTO" -> quitarProducto(usuarioId, itemId)
        "RECETA" -> quitarReceta(usuarioId, itemId)
        "CURSO" -> quitarCurso(usuarioId, itemId)
        "VIDEO" -> quitarVideo(usuarioId, itemId)
        else -> 0
    }

    fun esFavorito(usuarioId: Int, tipoItem: String, itemId: Int): Flow<Boolean> = when (tipoItem) {
        "PRODUCTO" -> obtenerIdsProductosFavoritos(usuarioId)
        "RECETA" -> obtenerIdsRecetasFavoritas(usuarioId)
        "CURSO" -> obtenerIdsCursosFavoritos(usuarioId)
        else -> obtenerIdsVideosFavoritos(usuarioId)
    }.map { ids -> itemId in ids }

    @Query("DELETE FROM favorito_producto WHERE usuarioId = :usuarioId")
    suspend fun vaciarProductos(usuarioId: Int)

    @Query("DELETE FROM favorito_receta WHERE usuarioId = :usuarioId")
    suspend fun vaciarRecetas(usuarioId: Int)

    @Query("DELETE FROM favorito_curso WHERE usuarioId = :usuarioId")
    suspend fun vaciarCursos(usuarioId: Int)

    @Query("DELETE FROM favorito_video WHERE usuarioId = :usuarioId")
    suspend fun vaciarVideos(usuarioId: Int)

    @Transaction
    suspend fun eliminarPorUsuario(usuarioId: Int) {
        vaciarProductos(usuarioId)
        vaciarRecetas(usuarioId)
        vaciarCursos(usuarioId)
        vaciarVideos(usuarioId)
    }
}
