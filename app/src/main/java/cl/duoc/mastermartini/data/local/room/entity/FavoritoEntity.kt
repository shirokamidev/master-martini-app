package cl.duoc.mastermartini.data.local.room.entity

data class FavoritoEntity(
    val id: Int = 0,
    val usuarioId: Int,
    val tipoItem: String,
    val itemId: Int
)
