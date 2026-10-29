package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Ignore
import androidx.room.PrimaryKey


@Entity(tableName = "producto", foreignKeys = [ForeignKey(entity = CategoriaProductoEntity::class, parentColumns = ["nombre"], childColumns = ["linea"], onDelete = ForeignKey.RESTRICT, onUpdate = ForeignKey.CASCADE)], indices = [Index(value = ["linea"]), Index(value = ["sku"], unique = true), Index(value = ["codigoBarras"], unique = true)])
data class ProductoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val sku: String,
    val codigoBarras: String,
    val nombre: String,
    val linea: String,
    val descripcion: String,
    val formato: String,
    val puntoFusion: String,
    val fluidez: Int,
    @ColumnInfo(defaultValue = "4.5") val valoracionBase: Float = 4.5f,
    @ColumnInfo(defaultValue = "8") val votosBase: Int = 8,
    @ColumnInfo(defaultValue = "''")
    val imagenUri: String = ""
) {
    @get:Ignore
    val esFavorito: Boolean get() = false
}

