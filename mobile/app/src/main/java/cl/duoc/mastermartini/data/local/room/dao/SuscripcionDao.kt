package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.SuscripcionEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface SuscripcionDao {
    @Query("SELECT * FROM suscripcion ORDER BY fecha DESC")
    fun observarSuscripciones(): Flow<List<SuscripcionEntity>>

    @Query("SELECT COUNT(*) FROM suscripcion")
    suspend fun contar(): Int

    @Query("SELECT * FROM suscripcion WHERE correo = :correo LIMIT 1")
    suspend fun buscarPorCorreo(correo: String): SuscripcionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(suscripcion: SuscripcionEntity)

    @Query("UPDATE suscripcion SET interes = :interes WHERE id = :id")
    suspend fun actualizarInteres(id: Int, interes: String)

    @Query("DELETE FROM suscripcion WHERE id = :id")
    suspend fun eliminar(id: Int)
}
