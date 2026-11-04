package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaMensajeEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ConsultaContactoDao {
    @Query("SELECT * FROM consulta_contacto WHERE usuarioId = :usuarioId AND ocultaHistorial = 0 ORDER BY fecha DESC")
    fun observarPorUsuario(usuarioId: Int): Flow<List<ConsultaContactoEntity>>

    @Query("SELECT * FROM consulta_contacto ORDER BY fecha DESC")
    fun observarTodas(): Flow<List<ConsultaContactoEntity>>

    @Query("UPDATE consulta_contacto SET respuesta = :respuesta, estado = 'Respondida' WHERE id = :consultaId")
    suspend fun responder(consultaId: Int, respuesta: String)

    @Query("SELECT * FROM consulta_mensaje WHERE consultaId = :consultaId ORDER BY fecha ASC, id ASC")
    fun observarMensajes(consultaId: Int): Flow<List<ConsultaMensajeEntity>>

    @Query("SELECT * FROM consulta_contacto WHERE id = :consultaId LIMIT 1")
    suspend fun buscarPorId(consultaId: Int): ConsultaContactoEntity?

    @Insert
    suspend fun guardarMensaje(mensaje: ConsultaMensajeEntity): Long

    @Query("UPDATE consulta_contacto SET estado = 'Respondida' WHERE id = :consultaId AND estado != 'Cerrada'")
    suspend fun marcarRespondida(consultaId: Int)

    @Query("UPDATE consulta_contacto SET estado = 'Cerrada' WHERE id = :consultaId AND estado != 'Cerrada'")
    suspend fun cerrar(consultaId: Int)

    @Query("UPDATE consulta_contacto SET ocultaHistorial = 1 WHERE id = :consultaId AND usuarioId = :usuarioId")
    suspend fun ocultarHistorial(consultaId: Int, usuarioId: Int)

    @Query("UPDATE consulta_contacto SET ocultaHistorial = 1 WHERE usuarioId = :usuarioId")
    suspend fun ocultarTodoHistorial(usuarioId: Int)

    @Query("SELECT m.* FROM consulta_mensaje m JOIN (SELECT consultaId, MAX(id) AS ultimoId FROM consulta_mensaje GROUP BY consultaId) ultimos ON ultimos.ultimoId = m.id")
    fun observarUltimosMensajes(): Flow<List<ConsultaMensajeEntity>>

    @Query("SELECT COUNT(*) FROM consulta_contacto")
    suspend fun contar(): Int

    @Insert
    suspend fun guardar(consulta: ConsultaContactoEntity): Long
}
