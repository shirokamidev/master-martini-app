package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "contacto_invitado")
data class ContactoInvitadoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val primerNombre: String,
    val segundoNombre: String,
    val primerApellido: String,
    val segundoApellido: String,
    val correo: String,
    val telefono: String,
    val razonSocial: String,
    val codigoPostal: String,
    val region: String,
    val comunicaciones: Boolean
) {
    @get:Ignore
    val nombreCompleto: String
        get() = listOf(primerNombre, segundoNombre, primerApellido, segundoApellido)
            .filter { it.isNotBlank() }.joinToString(" ")
}
