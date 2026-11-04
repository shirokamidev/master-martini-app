package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "producto_empresa",
    foreignKeys = [
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["empresaId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ProductoEntity::class, parentColumns = ["id"], childColumns = ["productoId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["empresaId", "productoId"], unique = true), Index(value = ["productoId"])]
)
data class ProductoEmpresaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val empresaId: Int,
    val productoId: Int,
    @ColumnInfo(defaultValue = "0") val precioReferencial: Int = 0,
    @ColumnInfo(defaultValue = "''") val observaciones: String = ""
)
