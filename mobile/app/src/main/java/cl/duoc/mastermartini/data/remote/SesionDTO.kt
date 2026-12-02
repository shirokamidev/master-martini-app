package cl.duoc.mastermartini.data.remote

data class SesionDTO(
    val token: String,
    val usuarioId: String,
    val nombre: String,
    val correo: String,
    val rol: String
)
