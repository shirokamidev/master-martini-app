package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(tableName = "categoria_producto", indices = [Index(value = ["nombre"], unique = true)])
data class CategoriaProductoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String
)
