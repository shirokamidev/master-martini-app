package cl.duoc.mastermartini.ui.components

object FiltrosBiblioteca {
    private val filtrosPrincipales = listOf("Todos", "Favoritos", "Mis intereses")

    fun opciones(vararg grupos: List<String>): List<String> {
        val categorias = grupos.asSequence()
            .flatMap { it.asSequence() }
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .filterNot { categoria -> filtrosPrincipales.any { it.equals(categoria, ignoreCase = true) } }
            .distinctBy { it.lowercase() }
            .sortedBy { it.lowercase() }
            .toList()
        return filtrosPrincipales + categorias
    }
}
