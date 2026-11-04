package cl.duoc.mastermartini.presentation.dondecomprar

data class AlmacenProductos(
    val nombre: String,
    val cadena: String,
    val direccion: String,
    val comuna: String,
    val latitud: Double,
    val longitud: Double,
    val telefono: String,
    val horario: String,
    val esDistribuidorMayorista: Boolean,
    val productosDisponibles: String = ""
)
