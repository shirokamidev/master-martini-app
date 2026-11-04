package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "consulta_mensaje",
    foreignKeys = [
        ForeignKey(entity = ConsultaContactoEntity::class, parentColumns = ["id"], childColumns = ["consultaId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["autorUsuarioId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["consultaId"]), Index(value = ["autorUsuarioId"])]
)
data class ConsultaMensajeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val consultaId: Int,
    val autorUsuarioId: Int,
    val texto: String,
    val fecha: Long = System.currentTimeMillis()
)
