package cl.duoc.mastermartini.domain.model

data class UbicacionFavorita(
    val nombre: String,
    val cadena: String,
    val direccion: String,
    val comuna: String,
    val latitud: Double,
    val longitud: Double,
    val telefono: String,
    val horario: String = ""
) {
    val clave get() = "$nombre|$direccion|$comuna"
}
