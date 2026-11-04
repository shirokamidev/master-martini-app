package cl.duoc.mastermartini.domain.usecase.validation

class ValidarCorreoUseCase {
    private val formatoCorreo = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    operator fun invoke(email: String): ResultadoValidacion {
        val correo = email.trim()
        val error = when {
            correo.isBlank() -> "Ingresa tu correo electrónico."
            correo.any { it.isWhitespace() } -> "El correo no debe contener espacios."
            !correo.contains('@') -> "Falta el símbolo @ en el correo electrónico."
            correo.count { it == '@' } != 1 -> "El correo debe contener un solo símbolo @."
            correo.startsWith('@') -> "Escribe el nombre de usuario antes del @."
            correo.substringAfter('@').isBlank() -> "Escribe el dominio después del @."
            !correo.substringAfter('@').contains('.') -> "Falta el punto del dominio, por ejemplo .cl o .com."
            !formatoCorreo.matches(correo) -> "Revisa el formato del correo, por ejemplo chef@correo.cl."
            correo.length > 254 -> "El correo electrónico es demasiado largo."
            else -> null
        }
        return ResultadoValidacion(esValido = error == null, mensajeError = error)
    }
}
