package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface PuntoVentaDao {
    @Query("SELECT * FROM punto_venta ORDER BY nombre")
    fun obtenerTodos(): Flow<List<PuntoVentaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(punto: PuntoVentaEntity): Long

    @Delete
    suspend fun eliminar(punto: PuntoVentaEntity)
    @Query("DELETE FROM punto_venta WHERE empresaId = :empresaId")
    suspend fun eliminarPorEmpresa(empresaId: Int)

}
