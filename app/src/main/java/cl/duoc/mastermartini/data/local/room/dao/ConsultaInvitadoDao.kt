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

    @Insert
    suspend fun guardarConsulta(consulta: ConsultaInvitadoEntity): Long

    @Insert
    suspend fun guardarRespuesta(respuesta: RespuestaConsultaInvitadoEntity): Long

    @Transaction
    suspend fun crearConsulta(contacto: ContactoInvitadoEntity, asunto: String, actividad: String,
                              mensaje: String, fecha: Long = System.currentTimeMillis()): String {
        val contactoId = guardarContacto(contacto).toInt()
        val consulta = ConsultaInvitadoEntity(contactoId = contactoId, asunto = asunto,
            actividad = actividad, mensaje = mensaje, fecha = fecha)
        guardarConsulta(consulta)
        return consulta.codigo
    }

    @Query("SELECT * FROM consulta_invitado WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): ConsultaInvitadoEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM usuario WHERE id = :id AND tipoCuenta = 'ADMIN' AND esSesionActiva = 1)")
    suspend fun administradorActivo(id: Int): Boolean

    @Transaction
    suspend fun responder(respuesta: RespuestaConsultaInvitadoEntity): Boolean {
        if (!administradorActivo(respuesta.administradorId)) return false
        val consulta = buscarPorId(respuesta.consultaId) ?: return false
        if (consulta.estado == "Cerrada") return false
        guardarRespuesta(respuesta)
        marcarRespondida(consulta.id)
        return true
    }

    @Query("UPDATE consulta_invitado SET estado = 'Respondida' WHERE id = :consultaId AND estado != 'Cerrada'")
    suspend fun marcarRespondida(consultaId: Int)

    @Query("UPDATE consulta_invitado SET estado = 'Cerrada' WHERE id = :consultaId")
    suspend fun cerrar(consultaId: Int)

    @Query("SELECT * FROM consulta_invitado WHERE codigo = :codigo LIMIT 1")
    suspend fun buscarPorCodigo(codigo: String): ConsultaInvitadoEntity?

    @Query("SELECT * FROM contacto_invitado WHERE id = :id LIMIT 1")
    suspend fun buscarContacto(id: Int): ContactoInvitadoEntity?

    @Query("SELECT * FROM respuesta_consulta_invitado WHERE consultaId = :id ORDER BY fecha ASC, id ASC")
    suspend fun buscarRespuestas(id: Int): List<RespuestaConsultaInvitadoEntity>

    @Query("SELECT COUNT(*) FROM consulta_invitado")
    suspend fun contar(): Int
}
