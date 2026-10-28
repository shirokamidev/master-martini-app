package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "progreso_modulo",
    foreignKeys = [
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["usuarioId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ModuloCursoEntity::class, parentColumns = ["id"], childColumns = ["moduloId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["usuarioId", "moduloId"], unique = true), Index(value = ["moduloId"])]
)
data class ProgresoModuloEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val moduloId: Int,
    val completado: Boolean,
    val fechaActualizacion: Long
)
