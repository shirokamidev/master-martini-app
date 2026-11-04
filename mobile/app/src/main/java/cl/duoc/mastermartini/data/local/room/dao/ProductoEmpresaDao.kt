package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ProductoEmpresaEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ProductoEmpresaDao {
    @Query("SELECT * FROM producto_empresa")
    fun obtenerTodos(): Flow<List<ProductoEmpresaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(relacion: ProductoEmpresaEntity)

    @Query("DELETE FROM producto_empresa WHERE empresaId = :empresaId AND productoId = :productoId")
    suspend fun quitar(empresaId: Int, productoId: Int)

    @Query("DELETE FROM producto_empresa WHERE empresaId = :empresaId")
    suspend fun desvincularEmpresa(empresaId: Int)

    @Query("DELETE FROM producto_empresa WHERE productoId = :productoId")
    suspend fun desvincularProducto(productoId: Int)
}
