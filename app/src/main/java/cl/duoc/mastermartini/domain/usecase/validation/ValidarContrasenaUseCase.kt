package cl.duoc.mastermartini.domain.usecase.validation

class ValidarContrasenaUseCase {
    operator fun invoke(password: String): ResultadoValidacion {
        val error = when {
            password.isBlank() -> "Ingresa una contraseña."
            password.length < 6 -> "La contraseña debe tener al menos 6 caracteres."
            password.length > 72 -> "La contraseña no debe superar los 72 caracteres."
            password.any { it.isWhitespace() } -> "La contraseña no debe contener espacios."
            else -> null
        }
        return ResultadoValidacion(esValido = error == null, mensajeError = error)
    }
}
