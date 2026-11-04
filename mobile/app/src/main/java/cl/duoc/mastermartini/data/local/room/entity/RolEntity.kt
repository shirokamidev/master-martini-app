package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "rol", indices = [Index(value = ["codigo"], unique = true)])
data class RolEntity(
    @PrimaryKey val id: Int,
    val codigo: String,
    val nombre: String
)
