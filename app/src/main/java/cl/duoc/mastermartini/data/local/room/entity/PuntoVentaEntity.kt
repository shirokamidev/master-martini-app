package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import cl.duoc.mastermartini.domain.model.UbicacionesLocales

@Entity(
    tableName = "punto_venta",
    foreignKeys = [ForeignKey(
        entity = UsuarioEntity::class,
        parentColumns = ["id"],
        childColumns = ["empresaId"],
        onDelete = ForeignKey.SET_NULL
    ), ForeignKey(
        entity = ComunaEntity::class,
        parentColumns = ["id"],
        childColumns = ["comunaId"],
        onDelete = ForeignKey.RESTRICT,
        onUpdate = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["empresaId"]), Index(value = ["comunaId"])]
)
data class PuntoVentaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val empresaId: Int? = null,
    val nombre: String,
    val direccion: String,
    val comunaId: Int,
    val latitud: Double,
    val longitud: Double,
    val telefono: String
) {
    @get:Ignore
    val comuna: String get() = UbicacionesLocales.nombreComuna(comunaId)
}
