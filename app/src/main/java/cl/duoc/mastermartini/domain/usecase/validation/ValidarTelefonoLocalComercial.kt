package cl.duoc.mastermartini.domain.usecase.validation

class ValidarTelefonoLocalComercial {
    operator fun invoke(telefono: String): Boolean {
        val numero = telefono.trim().replace(" ", "")
        if (numero.isEmpty()) return true
        if (!numero.startsWith("+56") || numero.any { !it.isDigit() && it != '+' }) return false
        val nacional = numero.removePrefix("+56")
        return when {
            nacional.length == 9 && nacional[0] == '9' -> true
            nacional.length == 9 && nacional[0] in '2'..'7' -> true
            nacional.length == 9 && nacional.startsWith("600") -> true
            nacional.length == 9 && nacional.startsWith("800") -> true
            else -> false
        }
    }
}
