package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "usuario_interes",
    foreignKeys = [
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = InteresEntity::class, parentColumns = ["id"], childColumns = ["interesId"], onDelete = ForeignKey.RESTRICT)
    ],
    indices = [Index(value = ["usuarioId", "interesId"], unique = true), Index(value = ["interesId"])]
)
data class UsuarioInteresEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val interesId: Int
)
