package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity


data class NombresPerfil(
    val primerNombre: String,
    val segundoNombre: String,
    val primerApellido: String,
    val segundoApellido: String
)

fun obtenerNombresPerfil(cuenta: UsuarioEntity): NombresPerfil {
    val palabras = cuenta.nombre.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    val primerNombre = cuenta.primerNombre.ifBlank { palabras.firstOrNull().orEmpty() }
    val primerApellido = cuenta.primerApellido.ifBlank { palabras.getOrNull(1).orEmpty() }
    val segundoApellido = cuenta.segundoApellido.ifBlank { palabras.getOrNull(2).orEmpty() }
    return NombresPerfil(primerNombre, cuenta.segundoNombre, primerApellido, segundoApellido)
}

fun validarNombresPerfil(nombres: NombresPerfil): String? {
    if (nombres.primerNombre.trim().length !in 2..60) return "Ingresa un primer nombre válido."
    if (nombres.primerApellido.trim().length !in 2..60) return "Ingresa el primer apellido."
    if (listOf(nombres.primerNombre, nombres.segundoNombre, nombres.primerApellido, nombres.segundoApellido)
        .any { valor -> valor.any { caracter -> caracter.isDigit() } || valor.length > 60 }) {
        return "Revisa los nombres y apellidos."
    }
    return null
}

@Composable
fun CamposNombrePerfil(
    nombres: NombresPerfil,
    onCambiar: (NombresPerfil) -> Unit,
    mostrarErrores: Boolean = false
) {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CampoNombreRegistro(
            etiqueta = "Primer nombre *",
            valor = nombres.primerNombre,
            onValorChange = { onCambiar(nombres.copy(primerNombre = it.take(60))) },
            error = if (mostrarErrores && (nombres.primerNombre.trim().length < 2 || nombres.primerNombre.any { it.isDigit() })) "Ingresa un primer nombre válido." else null
        )
        CampoNombreRegistro(
            etiqueta = "Segundo nombre (Opcional)",
            valor = nombres.segundoNombre,
            onValorChange = { onCambiar(nombres.copy(segundoNombre = it.take(60))) },
            error = if (mostrarErrores && nombres.segundoNombre.any { it.isDigit() }) "El segundo nombre no admite números." else null
        )
        CampoNombreRegistro(
            etiqueta = "Primer apellido *",
            valor = nombres.primerApellido,
            onValorChange = { onCambiar(nombres.copy(primerApellido = it.take(60))) },
            error = if (mostrarErrores && (nombres.primerApellido.trim().length < 2 || nombres.primerApellido.any { it.isDigit() })) "Ingresa un primer apellido válido." else null
        )
        CampoNombreRegistro(
            etiqueta = "Segundo apellido (Opcional)",
            valor = nombres.segundoApellido,
            onValorChange = { onCambiar(nombres.copy(segundoApellido = it.take(60))) },
            error = if (mostrarErrores && nombres.segundoApellido.any { it.isDigit() }) "El segundo apellido no admite números." else null
        )
    }
}
