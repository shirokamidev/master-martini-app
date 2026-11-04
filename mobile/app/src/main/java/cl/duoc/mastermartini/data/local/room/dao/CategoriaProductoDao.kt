package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface CategoriaProductoDao {
    @Query("SELECT * FROM categoria_producto ORDER BY nombre COLLATE NOCASE")
    fun observarCategorias(): Flow<List<CategoriaProductoEntity>>

    @Query("SELECT * FROM categoria_producto WHERE LOWER(nombre) = LOWER(:nombre) LIMIT 1")
    suspend fun buscarNombre(nombre: String): CategoriaProductoEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun guardar(categoria: CategoriaProductoEntity): Long

    @Query("UPDATE categoria_producto SET nombre = :nuevoNombre WHERE id = :id")
    suspend fun actualizarNombre(id: Int, nuevoNombre: String)

    @Query("DELETE FROM categoria_producto WHERE id = :id")
    suspend fun eliminar(id: Int)
}
