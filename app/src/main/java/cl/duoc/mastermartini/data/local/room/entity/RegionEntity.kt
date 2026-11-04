package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "region", indices = [Index(value = ["nombre"], unique = true)])
data class RegionEntity(
    @PrimaryKey val id: Int,
    val nombre: String
)
