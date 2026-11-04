package cl.duoc.mastermartini.domain.model

data class RespuestaSeguimiento(
    val nombreAutor: String,
    val texto: String,
    val fecha: Long?
)

data class SeguimientoConsulta(
    val asunto: String,
    val mensaje: String,
    val fecha: Long?,
    val estado: String,
    val respuesta: String?,
    val respuestas: List<RespuestaSeguimiento>,
    val actividad: String?,
    val primerNombre: String?,
    val segundoNombre: String?,
    val primerApellido: String?,
    val segundoApellido: String?,
    val correo: String?,
    val telefono: String?,
    val razonSocial: String?,
    val codigoPostal: String?,
    val region: String?,
    val comunicaciones: Boolean?
) {
    val nombreCompleto: String
        get() = listOf(primerNombre, segundoNombre, primerApellido, segundoApellido)
            .filterNotNull().filter { it.isNotBlank() }.joinToString(" ").ifBlank { "Solicitante" }
}
