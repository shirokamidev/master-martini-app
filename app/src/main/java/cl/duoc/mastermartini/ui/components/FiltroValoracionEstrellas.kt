package cl.duoc.mastermartini.ui.components

object FiltroValoracionEstrellas {
    val opciones: List<String> = (5 downTo 1).map { if (it == 1) "1 estrella" else "$it estrellas" }

    fun coincide(opcion: String, promedio: Float): Boolean {
        val minimo = opcion.substringBefore(" ").toIntOrNull() ?: return false
        if (minimo !in 1..5 || promedio <= 0f) return false
        return promedio >= minimo && (minimo == 5 || promedio < minimo + 1)
    }
}
