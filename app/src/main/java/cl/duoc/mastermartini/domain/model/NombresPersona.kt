package cl.duoc.mastermartini.domain.model

object NombresPersona {
    fun completo(primerNombre: String, segundoNombre: String, primerApellido: String, segundoApellido: String): String {
        return listOf(primerNombre, segundoNombre, primerApellido, segundoApellido)
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .joinToString(" ")
    }

    fun separar(nombreCompleto: String): List<String> {
        val palabras = nombreCompleto.trim().split(" ").filter { it.isNotBlank() }
        return when (palabras.size) {
            0 -> listOf("", "", "", "")
            1 -> listOf(palabras[0], "", "", "")
            2 -> listOf(palabras[0], "", palabras[1], "")
            3 -> listOf(palabras[0], "", palabras[1], palabras[2])
            else -> listOf(palabras[0], palabras[1], palabras.drop(2).dropLast(1).joinToString(" "), palabras.last())
        }
    }
}
