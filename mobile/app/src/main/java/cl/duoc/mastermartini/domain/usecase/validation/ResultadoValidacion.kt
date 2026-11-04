package cl.duoc.mastermartini.domain.usecase.validation

data class ResultadoValidacion(
    val esValido: Boolean,
    val mensajeError: String? = null
) {
    val exitoso: Boolean get() = esValido
}
