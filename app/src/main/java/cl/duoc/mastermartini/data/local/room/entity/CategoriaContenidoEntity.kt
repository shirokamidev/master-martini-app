package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "categoria_contenido",
    indices = [Index(value = ["tipo", "nombre"], unique = true)]
)
data class CategoriaContenidoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipo: String,
    val nombre: String
)
