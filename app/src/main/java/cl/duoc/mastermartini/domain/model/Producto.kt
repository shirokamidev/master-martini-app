package cl.duoc.mastermartini.domain.model

data class Producto(
    val id: Int = 0,
    val sku: String,
    val codigoBarras: String,
    val nombre: String,
    val linea: String,
    val descripcion: String,
    val formato: String,
    val puntoFusion: String,
    val fluidez: Int,
    val esFavorito: Boolean = false
)
