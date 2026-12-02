package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ValoracionProductoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ValoracionProductoDao {
    @Query("SELECT * FROM valoracion_producto")
    fun observarTodas(): Flow<List<ValoracionProductoEntity>>

    @Query("UPDATE valoracion_producto SET puntuacion = :puntuacion WHERE productoId = :productoId AND usuarioId = :usuarioId")
    suspend fun actualizar(productoId: Int, usuarioId: Int, puntuacion: Int): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertar(valoracion: ValoracionProductoEntity): Long

    @androidx.room.Transaction
    suspend fun guardar(valoracion: ValoracionProductoEntity) {
        val actualizadas = actualizar(valoracion.productoId, valoracion.usuarioId, valoracion.puntuacion)
        if (actualizadas == 0) {
            insertar(valoracion)
        }
    }
    @Query("DELETE FROM valoracion_producto WHERE usuarioId = :usuarioId")
    suspend fun quitarPorUsuario(usuarioId: Int)

    @Query("DELETE FROM valoracion_producto WHERE productoId = :productoId AND usuarioId = :usuarioId")
    suspend fun quitar(productoId: Int, usuarioId: Int)
}
