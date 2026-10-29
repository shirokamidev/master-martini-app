package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "comuna",
    foreignKeys = [ForeignKey(entity = RegionEntity::class, parentColumns = ["id"], childColumns = ["regionId"], onDelete = ForeignKey.RESTRICT)],
    indices = [Index(value = ["regionId"]), Index(value = ["regionId", "nombre"], unique = true), Index(value = ["nombre"], unique = true)]
)
data class ComunaEntity(
    @PrimaryKey val id: Int,
    val regionId: Int,
    val nombre: String
)
