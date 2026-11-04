package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface CategoriaRecetaDao {
    @Query("SELECT * FROM categoria_receta ORDER BY nombre")
    fun observarTodas(): Flow<List<CategoriaRecetaEntity>>

    @Query("SELECT * FROM categoria_receta WHERE nombre = :nombre COLLATE NOCASE LIMIT 1")
    suspend fun buscarPorNombre(nombre: String): CategoriaRecetaEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun guardar(categoria: CategoriaRecetaEntity): Long

    @Query("UPDATE categoria_receta SET nombre = :nombre WHERE id = :id")
    suspend fun actualizarNombre(id: Int, nombre: String): Int

    @Query("DELETE FROM categoria_receta WHERE id = :id")
    suspend fun eliminar(id: Int): Int
}
