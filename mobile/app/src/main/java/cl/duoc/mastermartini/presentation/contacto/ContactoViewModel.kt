package cl.duoc.mastermartini.presentation.contacto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mastermartini.data.repository.ContactoRepository
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class ContactoViewModel(private val repository: ContactoRepository) : ViewModel() {
    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()
    private val _codigo = MutableStateFlow("")
    val codigo = _codigo.asStateFlow()
    private val _seguimiento = MutableStateFlow<cl.duoc.mastermartini.data.remote.SeguimientoConsultaDTO?>(null)
    val seguimiento = _seguimiento.asStateFlow()
    private val _errorSeguimiento = MutableStateFlow("")
    val errorSeguimiento = _errorSeguimiento.asStateFlow()
    private val _errorCodigo = MutableStateFlow("")
    val errorCodigo = _errorCodigo.asStateFlow()
    private val _procesando = MutableStateFlow(false)
    val procesando = _procesando.asStateFlow()
    private val _consultando = MutableStateFlow(false)
    val consultando = _consultando.asStateFlow()

    fun limpiarSeguimiento() {
        _seguimiento.value = null
        _errorSeguimiento.value = ""
        _errorCodigo.value = ""
    }

    fun consultarCodigo(codigo: String) {
        if (_procesando.value) return
        limpiarSeguimiento()
        val normalizado = codigo.trim().uppercase()
        if (!normalizado.matches(Regex("[A-F0-9]{24}"))) {
            _errorCodigo.value = if (normalizado.isBlank()) {
                "Ingresa tu código de consulta."
            } else {
                "El código debe tener 24 caracteres hexadecimales (0-9 y A-F)."
            }
            return
        }
        _procesando.value = true
        _consultando.value = true
        viewModelScope.launch {
            try {
                _seguimiento.value = repository.consultarCodigo(normalizado)
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                if (error is retrofit2.HttpException && error.code() == 404) {
                    _errorCodigo.value = "No se encontró una consulta con ese código."
                    cl.duoc.mastermartini.data.remote.MensajesServicio.registrar("Seguimiento: HTTP 404")
                } else {
                    _errorSeguimiento.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo consultar el código.")
                }
            } finally {
                _consultando.value = false
                _procesando.value = false
            }
        }
    }

    fun consultasInvitados() = repository.consultasInvitados()
    fun contactosInvitados() = repository.contactosInvitados()
    fun respuestasInvitados() = repository.respuestasInvitados()

    fun enviarInvitado(contacto: ContactoInvitadoEntity, asunto: String, actividad: String,
                       contenido: String, onGuardado: () -> Unit) {
        if (asunto.trim().length !in 5..80 || contenido.trim().length !in 10..600) {
            _mensaje.value = "Revisa el asunto y el contenido de tu solicitud."
            return
        }
        if (_procesando.value) return
        _procesando.value = true
        _codigo.value = ""
        _mensaje.value = ""
        viewModelScope.launch {
            try {
                _codigo.value = repository.guardarInvitado(contacto, asunto.trim(), actividad, contenido.trim())
                _mensaje.value = "Tu consulta quedó guardada."
                onGuardado()
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo enviar la consulta. Inténtalo nuevamente.")
            } finally {
                _procesando.value = false
            }
        }
    }

    fun historial(usuarioId: Int) = repository.historial(usuarioId)

    fun todas() = repository.todas()

    fun mensajes(consultaId: Int) = repository.mensajes(consultaId)

    fun ultimosMensajes() = repository.ultimosMensajes()

    suspend fun ocultarTodoHistorial(usuarioId: Int) = repository.ocultarTodoHistorial(usuarioId)

    suspend fun guardarSeguimiento(consultaId: Int, usuarioId: Int, texto: String, administrador: Boolean): Boolean {
        return try {
            repository.seguimiento(consultaId, usuarioId, texto, administrador)
        } catch (cancelacion: kotlinx.coroutines.CancellationException) {
            throw cancelacion
        } catch (error: Exception) {
            _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar el mensaje.")
            false
        }
    }

    suspend fun cerrar(consultaId: Int) = repository.cerrar(consultaId)

    suspend fun ocultarDelHistorial(consultaId: Int, usuarioId: Int) = repository.ocultarHistorial(consultaId, usuarioId)

    fun enviar(usuarioId: Int, asunto: String, contenido: String, actividad: String, onGuardado: () -> Unit) {
        if (_procesando.value) return
        when {
            usuarioId <= 0 -> _mensaje.value = "Inicia sesión para guardar la consulta en tu historial."
            asunto.trim().length !in 5..80 -> _mensaje.value = "El asunto debe tener entre 5 y 80 caracteres."
            contenido.trim().length !in 10..600 -> _mensaje.value = "La consulta debe tener entre 10 y 600 caracteres."
            else -> {
                _procesando.value = true
                _mensaje.value = ""
                viewModelScope.launch {
                    try {
                        repository.guardar(usuarioId, asunto.trim(), contenido.trim(), actividad)
                        _mensaje.value = "Tu consulta quedó guardada."
                        onGuardado()
                    } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                        throw cancelacion
                    } catch (error: Exception) {
                        _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo enviar la consulta. Inténtalo nuevamente.")
                    } finally {
                        _procesando.value = false
                    }
                }
            }
        }
    }

    fun limpiarMensaje() {
        _mensaje.value = ""
        _codigo.value = ""
        limpiarSeguimiento()
    }
}
