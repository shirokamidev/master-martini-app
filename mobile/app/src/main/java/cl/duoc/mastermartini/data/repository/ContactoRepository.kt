package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import cl.duoc.mastermartini.data.local.room.dao.ConsultaContactoDao
import cl.duoc.mastermartini.data.local.room.dao.ConsultaInvitadoDao
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaMensajeEntity
import cl.duoc.mastermartini.data.remote.ApiService
import cl.duoc.mastermartini.data.remote.RetrofitInstance
import cl.duoc.mastermartini.data.local.room.dao.UsuarioDao
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.first
import cl.duoc.mastermartini.data.remote.mensajeError


class ContactoRepository(
    private val dao: ConsultaContactoDao,
    private val guestDao: ConsultaInvitadoDao,
    private val usuarioDao: UsuarioDao? = null,
    private val api: ApiService = RetrofitInstance.api,
    private val apiPublica: ApiService = RetrofitInstance.apiPublica,
    private val comunicaciones: ComunicacionesRemotas? = null
) {
    fun consultasInvitados() = guestDao.observarConsultas()
    fun contactosInvitados() = guestDao.observarContactos()
    fun respuestasInvitados() = guestDao.observarRespuestas()

    suspend fun guardarInvitado(contacto: ContactoInvitadoEntity, asunto: String, actividad: String, mensaje: String): String {
        val datos = JsonObject().apply {
            addProperty("correo", contacto.correo)
            addProperty("asunto", asunto)
            addProperty("actividad", actividad)
            addProperty("mensaje", mensaje)
            addProperty("primerNombre", contacto.primerNombre)
            addProperty("segundoNombre", contacto.segundoNombre)
            addProperty("primerApellido", contacto.primerApellido)
            addProperty("segundoApellido", contacto.segundoApellido)
            addProperty("telefono", contacto.telefono)
            addProperty("razonSocial", contacto.razonSocial)
            addProperty("codigoPostal", contacto.codigoPostal)
            addProperty("region", contacto.region)
            addProperty("comunicaciones", contacto.comunicaciones)
        }
        val respuesta = apiPublica.crear("consultas", datos)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo guardar la consulta (${respuesta.code()})."))
        }
        val cuerpo = respuesta.body() ?: throw ErrorServicio("Consulta sin respuesta.")
        val codigo = cuerpo.get("codigo")?.asString
        if (codigo.isNullOrBlank()) {
            throw ErrorServicio("La consulta se envió, pero no se recibió su código.")
        }
        return codigo
    }

    suspend fun consultarCodigo(codigo: String): cl.duoc.mastermartini.data.remote.SeguimientoConsultaDTO {
        val respuesta = apiPublica.consultarCodigo(cl.duoc.mastermartini.data.remote.CodigoConsultaDTO(codigo))
        if (respuesta.code() == 404) {
            throw retrofit2.HttpException(respuesta)
        }
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo consultar el código."))
        }
        return respuesta.body() ?: throw ErrorServicio("No se recibió el seguimiento de la consulta.")
    }

    fun historial(usuarioId: Int) = dao.observarPorUsuario(usuarioId)

    fun todas() = dao.observarTodas()

    fun mensajes(consultaId: Int) = dao.observarMensajes(consultaId)

    fun ultimosMensajes() = dao.observarUltimosMensajes()

    suspend fun ocultarTodoHistorial(usuarioId: Int) {
        for (consulta in dao.observarPorUsuario(usuarioId).first()) {
            ocultarHistorial(consulta.id, usuarioId)
        }
    }

    suspend fun seguimiento(consultaId: Int, usuarioId: Int, texto: String, administrador: Boolean): Boolean {
        val consulta = dao.buscarPorId(consultaId) ?: return false
        if (consulta.estado == "Cerrada" || texto.trim().length !in 5..600 || usuarioId <= 0) return false
        if (!administrador && consulta.usuarioId != usuarioId) return false
        if (comunicaciones != null) {
            comunicaciones.responder(consultaId, texto.trim(), false, administrador)
            return true
        }
        dao.guardarMensaje(ConsultaMensajeEntity(consultaId = consultaId, autorUsuarioId = usuarioId, texto = texto.trim()))
        if (administrador) dao.marcarRespondida(consultaId)
        return true
    }

    suspend fun cerrar(consultaId: Int) {
        if (comunicaciones != null) {
            comunicaciones.cambiarConsulta(consultaId, false, "Cerrada")
        } else {
            dao.cerrar(consultaId)
        }
    }

    suspend fun ocultarHistorial(consultaId: Int, usuarioId: Int) {
        if (comunicaciones != null) {
            comunicaciones.cambiarConsulta(consultaId, false, oculta = true)
        } else {
            dao.ocultarHistorial(consultaId, usuarioId)
        }
    }

    suspend fun guardar(usuarioId: Int, asunto: String, mensaje: String, actividad: String) {
        val usuario = usuarioDao?.obtenerPorId(usuarioId) ?: throw ErrorServicio("No se encontró el usuario.")
        if (RetrofitInstance.token.isNullOrBlank()) {
            throw ErrorServicio("Inicia sesión para enviar la consulta.")
        }
        val datos = JsonObject().apply {
            addProperty("correo", usuario.email)
            addProperty("asunto", asunto)
            addProperty("mensaje", mensaje)
            addProperty("actividad", actividad)
        }
        val respuesta = api.crear("consultas", datos)
        if (!respuesta.isSuccessful) {
            throw ErrorServicio(respuesta.mensajeError("No se pudo guardar la consulta (${respuesta.code()})."))
        }
        if (comunicaciones != null) {
            comunicaciones.guardarConsulta(respuesta.body() ?: throw ErrorServicio("Consulta sin respuesta."))
        } else {
            dao.guardar(ConsultaContactoEntity(usuarioId = usuarioId, asunto = asunto,
                mensaje = mensaje, fecha = System.currentTimeMillis(), actividad = actividad))
        }
    }
}
