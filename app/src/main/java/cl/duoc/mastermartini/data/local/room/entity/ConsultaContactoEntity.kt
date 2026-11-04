package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "consulta_contacto",
    foreignKeys = [ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["usuarioId"])]
)
data class ConsultaContactoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val asunto: String,
    val mensaje: String,
    val fecha: Long,
    @ColumnInfo(defaultValue = "''") val actividad: String = "",
    val estado: String = "Recibida",
    @ColumnInfo(defaultValue = "''") val respuesta: String = "",
    @ColumnInfo(defaultValue = "0") val ocultaHistorial: Boolean = false
)
