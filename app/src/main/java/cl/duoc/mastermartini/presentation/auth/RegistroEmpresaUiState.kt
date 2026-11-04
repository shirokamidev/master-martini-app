package cl.duoc.mastermartini.presentation.auth

data class RegistroEmpresaUiState(
    val razonSocial: String = "",
    val errorRazonSocial: String? = null,
    val rutEmpresa: String = "",
    val errorRutEmpresa: String? = null,
    val rubro: String = "",
    val correoComercial: String = "",
    val errorCorreoComercial: String? = null,
    val clave: String = "",
    val errorClave: String? = null,
    val claveVisible: Boolean = false,
    val confirmarClave: String = "",
    val errorConfirmarClave: String? = null,
    val confirmarClaveVisible: Boolean = false,
    val telefono: String = "",
    val errorTelefono: String? = null,
    val comuna: String = "",
    val errorComuna: String? = null,
    val region: String = "",
    val errorRegion: String? = null,
    val aceptaTerminos: Boolean = false,
    val errorTerminos: String? = null,
    val intereses: Set<String> = setOf("Chocolatería", "Pastelería"),
    val errorGeneral: String? = null,
    val registroExitoso: Boolean = false,
    val procesando: Boolean = false
)
