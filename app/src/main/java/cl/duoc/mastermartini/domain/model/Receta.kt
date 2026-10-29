package cl.duoc.mastermartini.domain.model

data class Receta(
    val id: Int = 0,
    val titulo: String,
    val categoria: String,
    val duracionMinutos: Int,
    val dificultad: String,
    val rendimientoPorciones: Int = 10,
    val productoEstrella: String,
    val ingredientes: String,
    val pasoAPaso: String,
    val esFavorita: Boolean = false
)
