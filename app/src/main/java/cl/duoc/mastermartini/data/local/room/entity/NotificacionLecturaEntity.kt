package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "notificacion_lectura",
    foreignKeys = [
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = NotificacionEntity::class, parentColumns = ["id"], childColumns = ["notificacionId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["usuarioId", "notificacionId"], unique = true), Index(value = ["notificacionId"])]
)
data class NotificacionLecturaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val notificacionId: Int,
    val leida: Boolean = false,
    @ColumnInfo(defaultValue = "0") val entregadaSistema: Boolean = false,
    @ColumnInfo(defaultValue = "0") val oculta: Boolean = false
)
