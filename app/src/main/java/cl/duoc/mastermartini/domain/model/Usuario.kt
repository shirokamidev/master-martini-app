package cl.duoc.mastermartini.domain.model

data class Usuario(
    val id: Int = 0,
    val nombre: String,
    val rut: String,
    val correo: String,
    val telefono: String,
    val comuna: String,
    val tipoCuenta: String,
    val razonSocial: String? = null,
    val rubro: String? = null
)
