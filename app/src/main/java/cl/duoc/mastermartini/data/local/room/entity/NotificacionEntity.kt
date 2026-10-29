package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "notificacion",
    foreignKeys = [ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["usuarioId"])]
)
data class NotificacionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int? = null,
    val titulo: String,
    val descripcion: String,
    @ColumnInfo(defaultValue = "'NOVEDADES'") val tipo: String = "NOVEDADES",
    val fecha: Long = System.currentTimeMillis(),
    val leida: Boolean = false,
    @ColumnInfo(defaultValue = "0") val entregadaSistema: Boolean = false,
    @ColumnInfo(defaultValue = "''") val rutaDestino: String = "",
    @ColumnInfo(defaultValue = "0") val ocultaHistorialPublicacion: Boolean = false
)
