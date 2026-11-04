package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "modulo_curso",
    foreignKeys = [ForeignKey(entity = ContenidoTecnicoEntity::class, parentColumns = ["id"], childColumns = ["cursoId"], onDelete = ForeignKey.CASCADE)],
    indices = [Index(value = ["cursoId", "orden"], unique = true)]
)
data class ModuloCursoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val cursoId: Int,
    val orden: Int,
    val titulo: String,
    val descripcion: String,
    val videoUri: String = "",
    @ColumnInfo(defaultValue = "''") val imagenUri: String = ""
)
