package cl.duoc.mastermartini.data.local.room.entity

data class ValoracionContenidoEntity(
    val id: Int = 0,
    val tipo: String,
    val contenidoId: Int,
    val usuarioId: Int,
    val puntuacion: Int
)
