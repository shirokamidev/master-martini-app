package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ConsultaContactoDao
import cl.duoc.mastermartini.data.local.room.dao.ConsultaInvitadoDao
import cl.duoc.mastermartini.data.local.room.dao.UsuarioDao
import cl.duoc.mastermartini.domain.model.SeguimientoConsulta
import cl.duoc.mastermartini.domain.model.RespuestaSeguimiento
import kotlinx.coroutines.flow.first
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaMensajeEntity


class ContactoRepository(private val dao: ConsultaContactoDao, private val guestDao: ConsultaInvitadoDao, private val usuarioDao: UsuarioDao) {
    fun consultasInvitados() = guestDao.observarConsultas()
    fun contactosInvitados() = guestDao.observarContactos()
    fun respuestasInvitados() = guestDao.observarRespuestas()

    suspend fun guardarInvitado(contacto: ContactoInvitadoEntity, asunto: String, actividad: String, mensaje: String) =
        guestDao.crearConsulta(contacto, asunto, actividad, mensaje)

    suspend fun consultarCodigo(codigo: String): SeguimientoConsulta? {
        val consulta = guestDao.buscarPorCodigo(codigo) ?: return null
        val contacto = guestDao.buscarContacto(consulta.contactoId) ?: return null
        val usuarios = usuarioDao.obtenerTodos().first().associateBy { it.id }
        val respuestas = guestDao.buscarRespuestas(consulta.id).map { respuesta ->
            RespuestaSeguimiento(usuarios[respuesta.administradorId]?.nombre ?: "Administrador", respuesta.texto, respuesta.fecha)
        }
        return SeguimientoConsulta(consulta.asunto, consulta.mensaje, consulta.fecha, consulta.estado,
            null, respuestas, consulta.actividad, contacto.primerNombre, contacto.segundoNombre,
            contacto.primerApellido, contacto.segundoApellido, contacto.correo, contacto.telefono,
            contacto.razonSocial, contacto.codigoPostal, contacto.region, contacto.comunicaciones)
    }

    fun historial(usuarioId: Int) = dao.observarPorUsuario(usuarioId)

    fun todas() = dao.observarTodas()

    fun mensajes(consultaId: Int) = dao.observarMensajes(consultaId)

    fun ultimosMensajes() = dao.observarUltimosMensajes()

    suspend fun ocultarTodoHistorial(usuarioId: Int) = dao.ocultarTodoHistorial(usuarioId)

    suspend fun seguimiento(consultaId: Int, usuarioId: Int, texto: String, administrador: Boolean): Boolean {
        val consulta = dao.buscarPorId(consultaId) ?: return false
        if (consulta.estado == "Cerrada" || texto.trim().length !in 5..600 || usuarioId <= 0) return false
        if (administrador && !guestDao.administradorActivo(usuarioId)) return false
        if (!administrador && consulta.usuarioId != usuarioId) return false
        dao.guardarMensaje(ConsultaMensajeEntity(consultaId = consultaId, autorUsuarioId = usuarioId, texto = texto.trim()))
        if (administrador) dao.marcarRespondida(consultaId)
        return true
    }

    suspend fun cerrar(consultaId: Int) = dao.cerrar(consultaId)

    suspend fun ocultarHistorial(consultaId: Int, usuarioId: Int) = dao.ocultarHistorial(consultaId, usuarioId)

    suspend fun guardar(usuarioId: Int, asunto: String, mensaje: String, actividad: String) {
        dao.guardar(ConsultaContactoEntity(usuarioId = usuarioId, asunto = asunto,
            mensaje = mensaje, fecha = System.currentTimeMillis(), actividad = actividad))
    }
}
