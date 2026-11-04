package cl.duoc.mastermartini.domain.usecase.validation

class ValidarRutUseCase {

    operator fun invoke(rut: String): ResultadoValidacion {

        val rutLimpio = rut
            .replace(".", "")
            .replace("-", "")
            .replace(" ", "")
            .trim()
            .uppercase()

        if (rut.isBlank()) return ResultadoValidacion(false, "Ingresa tu RUT para continuar.")
        if (rutLimpio.length < 8 || rutLimpio.length > 9) {
            return ResultadoValidacion(false, "Ingresa 7 u 8 números y el dígito verificador, sin puntos ni guion.")
        }

        val cuerpo = rutLimpio.substring(0, rutLimpio.length - 1)
        val dvIngresado = rutLimpio.last()

        if (!cuerpo.all { it.isDigit() }) {
            return ResultadoValidacion(
                esValido = false,
                mensajeError = "El RUT solo puede contener números y un dígito verificador válido (0-9 o K)"
            )
        }

        var suma = 0
        var multiplicador = 2

        for (indiceDigito in cuerpo.length - 1 downTo 0) {
            val digito = cuerpo[indiceDigito].digitToInt()
            suma += digito * multiplicador

            multiplicador = if (multiplicador == 7) 2 else multiplicador + 1
        }

        val resto = suma % 11
        val valorResta = 11 - resto

        val dvEsperado = when (valorResta) {
            11 -> '0'
            10 -> 'K'
            else -> valorResta.digitToChar()
        }

        return if (dvIngresado == dvEsperado) {
            ResultadoValidacion(esValido = true)
        } else {
            ResultadoValidacion(
                esValido = false,
                mensajeError = "El dígito verificador no corresponde al RUT ingresado."
            )
        }
    }
}
