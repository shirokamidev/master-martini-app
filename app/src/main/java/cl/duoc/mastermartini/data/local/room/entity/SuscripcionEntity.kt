package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "suscripcion",
    foreignKeys = [ForeignKey(entity = InteresEntity::class, parentColumns = ["nombre"], childColumns = ["interes"], onDelete = ForeignKey.RESTRICT)],
    indices = [Index(value = ["correo"], unique = true), Index(value = ["interes"])]
)
data class SuscripcionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val primerNombre: String,
    val segundoNombre: String = "",
    val primerApellido: String = "",
    val segundoApellido: String = "",
    val correo: String,
    val interes: String,
    val aceptoPrivacidad: Boolean,
    val aceptoComunicaciones: Boolean,
    val fecha: Long = System.currentTimeMillis()
) {
    @get:Ignore
    val nombre: String get() = listOf(primerNombre, segundoNombre).filter { it.isNotBlank() }.joinToString(" ")
    @get:Ignore
    val apellido: String get() = listOf(primerApellido, segundoApellido).filter { it.isNotBlank() }.joinToString(" ")
}
