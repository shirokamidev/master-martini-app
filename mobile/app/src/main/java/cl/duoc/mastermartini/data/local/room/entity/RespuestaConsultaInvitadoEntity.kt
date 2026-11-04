package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "respuesta_consulta_invitado",
    foreignKeys = [
        ForeignKey(entity = ConsultaInvitadoEntity::class, parentColumns = ["id"],
            childColumns = ["consultaId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"],
            childColumns = ["administradorId"], onDelete = ForeignKey.RESTRICT)
    ],
    indices = [Index(value = ["consultaId"]), Index(value = ["administradorId"])]
)
data class RespuestaConsultaInvitadoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val consultaId: Int,
    val administradorId: Int,
    val texto: String,
    val fecha: Long = System.currentTimeMillis()
)
