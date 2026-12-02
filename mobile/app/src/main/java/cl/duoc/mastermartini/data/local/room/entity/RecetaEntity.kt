package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Ignore
import androidx.room.PrimaryKey


@Entity(
    tableName = "receta",
    foreignKeys = [
        ForeignKey(entity = CategoriaRecetaEntity::class, parentColumns = ["nombre"], childColumns = ["categoria"], onDelete = ForeignKey.RESTRICT, onUpdate = ForeignKey.CASCADE),
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["autorUsuarioId"], onDelete = ForeignKey.SET_NULL)
    ],
    indices = [Index(value = ["categoria"]), Index(value = ["autorUsuarioId"])]
)
data class RecetaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val categoria: String,
    val duracionMinutos: Int,
    val dificultad: String,
    @ColumnInfo(defaultValue = "10")
    val rendimientoPorciones: Int = 10,
    @ColumnInfo(name = "insumoEstrella") val productoEstrella: String,
    val ingredientes: String,
    val pasoAPaso: String,
    @ColumnInfo(defaultValue = "''")
    val descripcion: String = "",
    val autorUsuarioId: Int? = null,
    @ColumnInfo(defaultValue = "''")
    val imagenUri: String = "",
    @ColumnInfo(defaultValue = "''")
    val videoUri: String = "",
    @ColumnInfo(defaultValue = "0") val fechaPublicacion: Long = 0L
) {
    @get:Ignore
    val esFavorita: Boolean get() = false
}

