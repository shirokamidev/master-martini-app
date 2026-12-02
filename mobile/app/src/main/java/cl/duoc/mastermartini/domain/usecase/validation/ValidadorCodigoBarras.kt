package cl.duoc.mastermartini.domain.usecase.validation

object ValidadorCodigoBarras {
    fun esValido(codigo: String): Boolean {
        if (codigo.length != 13 || codigo.any { !it.isDigit() }) return false
        var suma = 0
        for (indice in 0 until 12) {
            val multiplicador = if (indice % 2 == 0) 1 else 3
            suma += codigo[indice].digitToInt() * multiplicador
        }
        val digitoControl = (10 - suma % 10) % 10
        return digitoControl == codigo.last().digitToInt()
    }
}
