package cl.duoc.mastermartini.presentation.auth

import androidx.lifecycle.ViewModel
import cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
import cl.duoc.mastermartini.domain.usecase.validation.LimitesEntrada
import cl.duoc.mastermartini.domain.usecase.validation.ValidarCorreoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarContrasenaUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AutenticacionViewModel : ViewModel() {
    private val validarCorreo = ValidarCorreoUseCase()
    private val validarClave = ValidarContrasenaUseCase()

    private val _loginState = MutableStateFlow(InicioSesionUiState())
    val loginState: StateFlow<InicioSesionUiState> = _loginState.asStateFlow()

    fun onLoginCorreoChange(valor: String) {
        val correo = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CORREO)
        _loginState.update {
            it.copy(correo = correo, errorCorreo = if (correo.isBlank()) null else validarCorreo(correo).mensajeError, errorGeneral = null)
        }
    }

    fun onLoginClaveChange(valor: String) {
        val clave = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE)
        _loginState.update { it.copy(clave = clave, errorClave = null, errorGeneral = null) }
    }

    fun toggleClaveVisible() {
        _loginState.update { it.copy(claveVisible = !it.claveVisible) }
    }

    fun validarAcceso() {
        val estado = _loginState.value
        val correo = validarCorreo(estado.correo)
        val clave = validarClave(estado.clave)
        _loginState.update {
            it.copy(
                errorCorreo = correo.mensajeError,
                errorClave = clave.mensajeError,
                errorGeneral = if (!correo.esValido || !clave.esValido) MENSAJE_CAMPOS_PENDIENTES
                else "El acceso con cuenta todavía no está disponible. Puedes continuar como invitado.",
                loginExitoso = false
            )
        }
    }

    fun iniciarSesionComoInvitado(onSuccess: () -> Unit) {
        _loginState.value = InicioSesionUiState()
        onSuccess()
    }
}
