package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "consulta_invitado",
    foreignKeys = [ForeignKey(entity = ContactoInvitadoEntity::class, parentColumns = ["id"],
        childColumns = ["contactoId"], onDelete = ForeignKey.RESTRICT)],
    indices = [Index(value = ["contactoId"]), Index(value = ["codigo"], unique = true)]
)
data class ConsultaInvitadoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val contactoId: Int,
    val asunto: String,
    val actividad: String,
    val mensaje: String,
    val fecha: Long = System.currentTimeMillis(),
    val estado: String = "Recibida",
    val codigo: String = java.util.UUID.randomUUID().toString().replace("-", "").take(24).uppercase()
)
