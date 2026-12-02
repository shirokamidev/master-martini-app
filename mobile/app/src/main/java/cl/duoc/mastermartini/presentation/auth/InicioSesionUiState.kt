package cl.duoc.mastermartini.presentation.auth

data class InicioSesionUiState(
    val correo: String = "",
    val errorCorreo: String? = null,
    val clave: String = "",
    val errorClave: String? = null,
    val claveVisible: Boolean = false,
    val errorGeneral: String? = null,
    val procesando: Boolean = false,
    val loginExitoso: Boolean = false
)
