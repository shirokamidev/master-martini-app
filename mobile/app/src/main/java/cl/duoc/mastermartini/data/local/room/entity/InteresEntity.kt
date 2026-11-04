package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "interes", indices = [Index(value = ["nombre"], unique = true)])
data class InteresEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val personalizado: Boolean = false,
    @ColumnInfo(defaultValue = "1") val activo: Boolean = true
)
