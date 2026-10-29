package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(tableName = "contenido_tecnico", indices = [Index(value = ["tipo", "titulo"], unique = true), Index(value = ["tipo", "categoria"]), Index(value = ["autorUsuarioId"])], foreignKeys = [
        ForeignKey(entity = CategoriaContenidoEntity::class, parentColumns = ["tipo", "nombre"], childColumns = ["tipo", "categoria"], onDelete = ForeignKey.RESTRICT, onUpdate = ForeignKey.CASCADE),
        ForeignKey(entity = UsuarioEntity::class, parentColumns = ["id"], childColumns = ["autorUsuarioId"], onDelete = ForeignKey.SET_NULL)
    ])
data class ContenidoTecnicoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipo: String,
    val titulo: String,
    val categoria: String,
    val descripcion: String,
    val duracionMinutos: Int,
    val dificultad: String,
    val imagenUri: String = "",
    val videoUri: String = "",
    val publicado: Boolean = true,
    val autorUsuarioId: Int? = null,
    val contenidoDetallado: String = ""
)
