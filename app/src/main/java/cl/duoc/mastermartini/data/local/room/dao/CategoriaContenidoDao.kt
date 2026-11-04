package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import cl.duoc.mastermartini.data.local.room.entity.CategoriaContenidoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface CategoriaContenidoDao {
    @Query("SELECT * FROM categoria_contenido ORDER BY nombre COLLATE NOCASE")
    fun observar(): Flow<List<CategoriaContenidoEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertar(categoria: CategoriaContenidoEntity): Long

    @Update
    suspend fun actualizar(categoria: CategoriaContenidoEntity)

    @Delete
    suspend fun eliminar(categoria: CategoriaContenidoEntity)
}
