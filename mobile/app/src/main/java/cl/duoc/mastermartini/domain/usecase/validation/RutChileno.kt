package cl.duoc.mastermartini.domain.usecase.validation

object RutChileno {
    fun limpiar(valor: String): String {
        return valor.uppercase().filter { it.isDigit() || it == 'K' }
    }

    fun cuerpo(valor: String): String {
        val limpio = limpiar(valor)
        return if (limpio.length in 8..9) limpio.dropLast(1) else ""
    }

    fun dv(valor: String): String {
        val limpio = limpiar(valor)
        return if (limpio.length in 8..9) limpio.takeLast(1) else ""
    }
}
