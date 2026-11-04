package cl.duoc.mastermartini.domain.usecase.validation

object LimitesEntrada {
    const val MAXIMO_TELEFONO = 12
    const val MAXIMO_RUT = 9
    const val MAXIMO_CORREO = 254
    const val MAXIMO_CLAVE = 72

    fun telefono(valor: String): String {
        if (valor.isEmpty()) return ""

        val texto = if (valor.startsWith("+")) {
            valor
        } else if (valor.startsWith("56")) {
            "+$valor"
        } else {
            "+56$valor"
        }

        return texto.filterIndexed { indice, caracter ->
            (indice == 0 && caracter == '+') || caracter.isDigit()
        }.take(MAXIMO_TELEFONO)
    }

    fun rut(valor: String): String {
        return valor.uppercase()
            .filter { caracter -> caracter.isDigit() || caracter == 'K' }
            .take(MAXIMO_RUT)
    }

    fun texto(valor: String, maximo: Int): String {
        return valor.filter { caracter ->
            caracter == '\n' || caracter == '\t' ||
                (!caracter.isISOControl() && caracter !in listOf('\u202A', '\u202B', '\u202C', '\u202D', '\u202E'))
        }.take(maximo)
    }
}
