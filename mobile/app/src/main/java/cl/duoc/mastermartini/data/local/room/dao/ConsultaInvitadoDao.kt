package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.RespuestaConsultaInvitadoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConsultaInvitadoDao {
    @Query("SELECT * FROM consulta_invitado ORDER BY fecha DESC")
    fun observarConsultas(): Flow<List<ConsultaInvitadoEntity>>

    @Query("SELECT * FROM contacto_invitado")
    fun observarContactos(): Flow<List<ContactoInvitadoEntity>>

    @Query("SELECT * FROM respuesta_consulta_invitado ORDER BY fecha ASC")
    fun observarRespuestas(): Flow<List<RespuestaConsultaInvitadoEntity>>

    @Insert
    suspend fun guardarContacto(contacto: ContactoInvitadoEntity): Long

    @androidx.room.Upsert
    suspend fun guardarConsulta(consulta: ConsultaInvitadoEntity): Long

    @androidx.room.Upsert
    suspend fun guardarRespuesta(respuesta: RespuestaConsultaInvitadoEntity): Long

    @Transaction
    suspend fun crearConsulta(contacto: ContactoInvitadoEntity, asunto: String, actividad: String,
                              mensaje: String, fecha: Long = System.currentTimeMillis()) {
        val contactoId = guardarContacto(contacto).toInt()
        guardarConsulta(ConsultaInvitadoEntity(contactoId = contactoId, asunto = asunto,
            actividad = actividad, mensaje = mensaje, fecha = fecha))
    }

    @Query("UPDATE consulta_invitado SET estado = 'Respondida' WHERE id = :consultaId AND estado != 'Cerrada'")
    suspend fun marcarRespondida(consultaId: Int)

    @Query("UPDATE consulta_invitado SET estado = 'Cerrada' WHERE id = :consultaId")
    suspend fun cerrar(consultaId: Int)

    @Query("SELECT COUNT(*) FROM consulta_invitado")
    suspend fun contar(): Int
}
