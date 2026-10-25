package cl.duoc.mastermartini.presentation.auth

import androidx.lifecycle.ViewModel
import cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
import cl.duoc.mastermartini.domain.usecase.validation.LimitesEntrada
import cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarTelefonoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarCorreoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarContrasenaUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AutenticacionViewModel : ViewModel() {
    private val validarCorreo = ValidarCorreoUseCase()
    private val validarClave = ValidarContrasenaUseCase()
    private val validateRutUseCase = ValidarRutUseCase()
    private val validateEmailUseCase = validarCorreo
    private val validatePasswordUseCase = validarClave
    private val validatePhoneUseCase = ValidarTelefonoUseCase()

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

    private val _registroPersonaState = MutableStateFlow(RegistroPersonaUiState())
    val registroPersonaState: StateFlow<RegistroPersonaUiState> = _registroPersonaState.asStateFlow()

    fun onNombrePersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(nombre = LimitesEntrada.texto(valor, 80), errorNombre = null, errorGeneral = null) }
    }

    fun onSegundoNombrePersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(segundoNombre = LimitesEntrada.texto(valor, 60), errorGeneral = null) }
    }

    fun onPrimerApellidoPersonaChange(valor: String) {
        _registroPersonaState.update {
            it.copy(primerApellido = LimitesEntrada.texto(valor, 60), errorPrimerApellido = null, errorGeneral = null)
        }
    }

    fun onSegundoApellidoPersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(segundoApellido = LimitesEntrada.texto(valor, 60), errorGeneral = null) }
    }

    fun onRutPersonaChange(valor: String) {
        val rut = LimitesEntrada.rut(valor)
        val error = if (rut.isBlank()) null else validateRutUseCase(rut).mensajeError
        _registroPersonaState.update { it.copy(rut = rut, errorRut = error, errorGeneral = null) }
    }

    fun onCorreoPersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(correo = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CORREO), errorCorreo = if (valor.isBlank()) null else validateEmailUseCase(LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CORREO)).mensajeError, errorGeneral = null) }
    }

    fun onClavePersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(clave = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE), errorClave = if (valor.isBlank()) null else validatePasswordUseCase(LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE)).mensajeError, errorGeneral = null) }
    }

    fun toggleClavePersonaVisible() {
        _registroPersonaState.update { it.copy(claveVisible = !it.claveVisible) }
    }

    fun onConfirmarClavePersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(confirmarClave = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE), errorConfirmarClave = null, errorGeneral = null) }
    }

    fun toggleConfirmarClavePersonaVisible() {
        _registroPersonaState.update { it.copy(confirmarClaveVisible = !it.confirmarClaveVisible) }
    }

    fun onTelefonoPersonaChange(valor: String) {
        val telefono = LimitesEntrada.telefono(valor)
        val errorTelefono = if (telefono.isBlank()) null else validatePhoneUseCase(telefono).mensajeError
        _registroPersonaState.update {
            it.copy(telefono = telefono, errorTelefono = errorTelefono, errorGeneral = null)
        }
    }

    fun onComunaPersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(comuna = valor, errorComuna = null, errorGeneral = null) }
    }

    fun onRegionPersonaChange(valor: String) {
        _registroPersonaState.update { it.copy(region = valor, comuna = "", errorRegion = null, errorComuna = null, errorGeneral = null) }
    }

    fun onTerminosPersonaChange(acepta: Boolean) {
        _registroPersonaState.update { it.copy(aceptaTerminos = acepta, errorTerminos = null) }
    }

    fun toggleInteresPersona(interes: String) {
        _registroPersonaState.update {
            val actuales = it.intereses.toMutableSet()
            if (actuales.contains(interes)) {
                if (actuales.size > 1) actuales.remove(interes)
            } else {
                actuales.add(interes)
            }
            it.copy(intereses = actuales)
        }
    }

    fun registrarPersona(onSuccess: () -> Unit) {
        val state = _registroPersonaState.value
        if (state.procesando) return
        val nombreError = when {
            state.nombre.isBlank() -> "Escribe tu nombre para completar el registro."
            state.nombre.any { it.isDigit() } -> "El nombre no debe contener números."
            state.nombre.length > 80 -> "El nombre no debe superar los 80 caracteres."
            else -> null
        }
        val apellidoError = when {
            state.primerApellido.isBlank() -> "Ingresa tu primer apellido."
            state.primerApellido.any { it.isDigit() } -> "El primer apellido no debe contener números."
            else -> null
        }
        val segundoNombreError = state.segundoNombre.any { it.isDigit() }
        val segundoApellidoError = state.segundoApellido.any { it.isDigit() }
        val emailValidation = validateEmailUseCase(state.correo)
        val phoneValidation = validatePhoneUseCase(state.telefono)
        val rutValidation = validateRutUseCase(state.rut)
        val passwordValidation = validatePasswordUseCase(state.clave)

        val regionValida = state.region in cl.duoc.mastermartini.domain.model.UbicacionesLocales.regiones
        val comunaValida = state.comuna in cl.duoc.mastermartini.domain.model.UbicacionesLocales.comunasSugeridas(state.region)

        val confirmacionError = when {
            state.confirmarClave.isBlank() -> "Debes confirmar tu contraseña"
            state.clave != state.confirmarClave -> "Las contraseñas no coinciden"
            else -> null
        }

        if (nombreError != null || apellidoError != null || segundoNombreError || segundoApellidoError ||
            !emailValidation.esValido || !phoneValidation.exitoso || !rutValidation.esValido ||
            !passwordValidation.esValido || confirmacionError != null ||
            !regionValida || !comunaValida || !state.aceptaTerminos
        ) {
            _registroPersonaState.update {
                it.copy(
                    errorNombre = nombreError,
                    errorPrimerApellido = apellidoError,
                    errorCorreo = emailValidation.mensajeError,
                    errorRut = rutValidation.mensajeError,
                    errorTelefono = phoneValidation.mensajeError,
                    errorClave = passwordValidation.mensajeError,
                    errorConfirmarClave = confirmacionError,
                    errorRegion = if (!regionValida) "Selecciona una región válida." else null,
                    errorComuna = if (!comunaValida) "Selecciona una comuna de la región indicada." else null,
                    errorTerminos = if (state.aceptaTerminos) null else "Debes aceptar los términos para crear tu cuenta.",
                    errorGeneral = cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
                )
            }
            return
        }

        _registroPersonaState.update {
            it.copy(errorGeneral = "El registro todavía no está disponible en este dispositivo.", registroExitoso = false)
        }
    }

    private val _registroEmpresaState = MutableStateFlow(RegistroEmpresaUiState())
    val registroEmpresaState: StateFlow<RegistroEmpresaUiState> = _registroEmpresaState.asStateFlow()

    fun onRazonSocialEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(razonSocial = LimitesEntrada.texto(valor, 100), errorRazonSocial = null, errorGeneral = null) }
    }

    fun onRutEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(rutEmpresa = LimitesEntrada.rut(valor), errorRutEmpresa = if (valor.isBlank()) null else validateRutUseCase(LimitesEntrada.rut(valor)).mensajeError, errorGeneral = null) }
    }

    fun onRubroEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(rubro = valor) }
    }

    fun onCorreoComercialChange(valor: String) {
        _registroEmpresaState.update { it.copy(correoComercial = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CORREO), errorCorreoComercial = if (valor.isBlank()) null else validateEmailUseCase(LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CORREO)).mensajeError, errorGeneral = null) }
    }

    fun onClaveEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(clave = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE), errorClave = if (valor.isBlank()) null else validatePasswordUseCase(LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE)).mensajeError, errorGeneral = null) }
    }

    fun toggleClaveEmpresaVisible() {
        _registroEmpresaState.update { it.copy(claveVisible = !it.claveVisible) }
    }

    fun onConfirmarClaveEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(confirmarClave = LimitesEntrada.texto(valor, LimitesEntrada.MAXIMO_CLAVE), errorConfirmarClave = null, errorGeneral = null) }
    }

    fun toggleConfirmarClaveEmpresaVisible() {
        _registroEmpresaState.update { it.copy(confirmarClaveVisible = !it.confirmarClaveVisible) }
    }

    fun onTelefonoEmpresaChange(valor: String) {
        val telefono = LimitesEntrada.telefono(valor)
        val errorTelefono = if (telefono.isBlank()) null else validatePhoneUseCase(telefono).mensajeError
        _registroEmpresaState.update {
            it.copy(telefono = telefono, errorTelefono = errorTelefono, errorGeneral = null)
        }
    }

    fun onComunaEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(comuna = valor, errorComuna = null, errorGeneral = null) }
    }

    fun onRegionEmpresaChange(valor: String) {
        _registroEmpresaState.update { it.copy(region = valor, comuna = "", errorRegion = null, errorComuna = null, errorGeneral = null) }
    }

    fun onTerminosEmpresaChange(acepta: Boolean) {
        _registroEmpresaState.update { it.copy(aceptaTerminos = acepta, errorTerminos = null) }
    }

    fun toggleInteresEmpresa(interes: String) {
        _registroEmpresaState.update {
            val actuales = it.intereses.toMutableSet()
            if (actuales.contains(interes)) {
                if (actuales.size > 1) actuales.remove(interes)
            } else {
                actuales.add(interes)
            }
            it.copy(intereses = actuales)
        }
    }

    fun registrarEmpresa(onSuccess: () -> Unit) {
        val state = _registroEmpresaState.value
        if (state.procesando) return
        val razonSocialError = when {
            state.razonSocial.isBlank() -> "Ingresa la razón social de tu empresa."
            state.razonSocial.length > 100 -> "La razón social no debe superar los 100 caracteres."
            else -> null
        }
        val rutValidation = validateRutUseCase(state.rutEmpresa)
        val emailValidation = validateEmailUseCase(state.correoComercial)
        val phoneValidation = validatePhoneUseCase(state.telefono)
        val passwordValidation = validatePasswordUseCase(state.clave)

        val regionValida = state.region in cl.duoc.mastermartini.domain.model.UbicacionesLocales.regiones
        val comunaValida = state.comuna in cl.duoc.mastermartini.domain.model.UbicacionesLocales.comunasSugeridas(state.region)

        val confirmacionError = when {
            state.confirmarClave.isBlank() -> "Debes confirmar tu contraseña"
            state.clave != state.confirmarClave -> "Las contraseñas no coinciden"
            else -> null
        }

        if (razonSocialError != null || !rutValidation.esValido || !emailValidation.esValido ||
            !phoneValidation.exitoso || !passwordValidation.esValido || confirmacionError != null ||
            !regionValida || !comunaValida || !state.aceptaTerminos
        ) {
            _registroEmpresaState.update {
                it.copy(
                    errorRazonSocial = razonSocialError,
                    errorRutEmpresa = rutValidation.mensajeError,
                    errorCorreoComercial = emailValidation.mensajeError,
                    errorTelefono = phoneValidation.mensajeError,
                    errorClave = passwordValidation.mensajeError,
                    errorConfirmarClave = confirmacionError,
                    errorRegion = if (!regionValida) "Selecciona una región válida." else null,
                    errorComuna = if (!comunaValida) "Selecciona una comuna de la región indicada." else null,
                    errorTerminos = if (state.aceptaTerminos) null else "Debes aceptar los términos para crear tu cuenta.",
                    errorGeneral = cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
                )
            }
            return
        }

        _registroEmpresaState.update {
            it.copy(errorGeneral = "El registro todavía no está disponible en este dispositivo.", registroExitoso = false)
        }
    }
}
