package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Ignore
import androidx.room.PrimaryKey
import cl.duoc.mastermartini.domain.model.UbicacionesLocales


@Entity(
    tableName = "usuario",
    foreignKeys = [
        ForeignKey(entity = ComunaEntity::class, parentColumns = ["id"], childColumns = ["comunaId"], onDelete = ForeignKey.RESTRICT, onUpdate = ForeignKey.CASCADE),
        ForeignKey(entity = RolEntity::class, parentColumns = ["codigo"], childColumns = ["tipoCuenta"], onDelete = ForeignKey.RESTRICT, onUpdate = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["email"], unique = true), Index(value = ["rutNumero"], unique = true), Index(value = ["comunaId"]), Index(value = ["tipoCuenta"])]
)
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(defaultValue = "''") val primerNombre: String = "",
    @ColumnInfo(defaultValue = "''") val segundoNombre: String = "",
    @ColumnInfo(defaultValue = "''") val primerApellido: String = "",
    @ColumnInfo(defaultValue = "''") val segundoApellido: String = "",
    val email: String,
    val password: String,
    val telefono: String,
    val comunaId: Int,
    val tipoCuenta: String,
    val razonSocial: String? = null,
    val rutNumero: String? = null,
    val rutDv: String? = null,
    val giroComercial: String? = null,
    val esSesionActiva: Boolean = false,
    @ColumnInfo(defaultValue = "''") val tamanoNegocio: String = "",
    @ColumnInfo(defaultValue = "1") val activa: Boolean = true
) {
    @Ignore
    var interesesContenido: String = ""

    @get:Ignore
    val region: String get() = UbicacionesLocales.buscarRegion(comunaId)

    @get:Ignore
    val comuna: String get() = UbicacionesLocales.nombreComuna(comunaId)
    @get:Ignore
    val correo: String get() = email
    @get:Ignore
    val rutEmpresa: String?
        get() = if (rutNumero.isNullOrBlank() || rutDv.isNullOrBlank()) null else "$rutNumero-${rutDv.uppercase()}"
    @get:Ignore
    val nombre: String
        get() = if (esEmpresa) razonSocial.orEmpty() else listOf(primerNombre, segundoNombre, primerApellido, segundoApellido)
            .filter { it.isNotBlank() }.joinToString(" ")
    @get:Ignore
    val rut: String get() = rutEmpresa.orEmpty()
    @get:Ignore
    val rubro: String? get() = giroComercial
    @get:Ignore
    val esEmpresa: Boolean get() = tipoCuenta.equals("EMPRESA", ignoreCase = true)
}
