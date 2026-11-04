package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(tableName = "categoria_receta", foreignKeys = [ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["creadaPorUsuarioId"], onDelete = ForeignKey.SET_NULL)], indices = [Index(value = ["nombre"], unique = true), Index(value = ["creadaPorUsuarioId"])])
data class CategoriaRecetaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val creadaPorUsuarioId: Int? = null
)
