package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "valoracion_contenido_tecnico",
    foreignKeys = [
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ContenidoTecnicoEntity::class, parentColumns = ["id"], childColumns = ["contenidoTecnicoId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["usuarioId", "contenidoTecnicoId"], unique = true), Index(value = ["contenidoTecnicoId"])]
)
data class ValoracionContenidoTecnicoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val contenidoTecnicoId: Int,
    val puntuacion: Int
)
