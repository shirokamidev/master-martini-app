package cl.duoc.mastermartini.domain.usecase.validation

class ValidarTelefonoUseCase {
    private val phoneRegex = Regex("""^\+56(9|2)\d{8}$""")

    operator fun invoke(telefono: String): ResultadoValidacion {
        val cleanPhone = telefono.trim()
        return when {
            cleanPhone.isBlank() -> ResultadoValidacion(false, "El teléfono de contacto es obligatorio")
            cleanPhone.any { it == '-' } -> ResultadoValidacion(false, "El teléfono no puede contener números negativos ni guiones.")
            cleanPhone.any { it.isLetter() } -> ResultadoValidacion(false, "El teléfono solo permite números y el prefijo +56.")
            cleanPhone.any { it == ' ' } -> ResultadoValidacion(false, "El teléfono no debe contener espacios.")
            !cleanPhone.startsWith("+56") -> ResultadoValidacion(false, "Debe incluir el código de país +56")
            !cleanPhone.startsWith("+569") && !cleanPhone.startsWith("+562") -> {
                ResultadoValidacion(false, "Debe iniciar con +569 (móvil) o +562 (fijo RM)")
            }
            cleanPhone.length != 12 || !phoneRegex.matches(cleanPhone) -> {
                ResultadoValidacion(false, "Debe tener 8 dígitos tras el prefijo (ej: +56912345678)")
            }
            else -> ResultadoValidacion(true)
        }
    }
}
