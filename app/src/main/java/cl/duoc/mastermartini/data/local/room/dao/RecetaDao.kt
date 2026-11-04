package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Upsert
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Transaction
import cl.duoc.mastermartini.data.local.room.entity.FavoritoRecetaEntity
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface RecetaDao {

    @Query("SELECT * FROM receta")
    fun obtenerTodas(): Flow<List<RecetaEntity>>

    @Query("SELECT r.* FROM receta r INNER JOIN favorito_receta f ON r.id = f.recetaId INNER JOIN usuario u ON u.id = f.usuarioId WHERE u.esSesionActiva = 1")
    fun obtenerFavoritas(): Flow<List<RecetaEntity>>

    @Query("SELECT * FROM receta WHERE id = :id")
    suspend fun obtenerPorId(id: Int): RecetaEntity?

    @Query("SELECT id FROM usuario WHERE esSesionActiva = 1 LIMIT 1")
    suspend fun usuarioActivoId(): Int?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun agregarFavorita(favorito: FavoritoRecetaEntity): Long

    @Query("DELETE FROM favorito_receta WHERE usuarioId = :usuarioId AND recetaId = :recetaId")
    suspend fun quitarFavorita(usuarioId: Int, recetaId: Int): Int

    @Transaction
    suspend fun actualizarFavorita(id: Int, esFavorita: Boolean): Int {
        val usuarioId = usuarioActivoId() ?: return 0
        if (esFavorita) {
            return if (agregarFavorita(FavoritoRecetaEntity(usuarioId = usuarioId, recetaId = id)) > 0) 1 else 0
        }
        return quitarFavorita(usuarioId, id)
    }

    @Query("UPDATE receta SET categoria = :nueva WHERE categoria = :anterior COLLATE NOCASE")
    suspend fun renombrarCategoria(anterior: String, nueva: String): Int

    @Query("SELECT COUNT(*) FROM receta")
    suspend fun contar(): Int

    @Upsert
    suspend fun insertarTodas(recetas: List<RecetaEntity>): List<Long>
    @Upsert
    suspend fun guardar(receta: RecetaEntity): Long

    @Query("DELETE FROM receta WHERE id = :id")
    suspend fun eliminar(id: Int)
}
