package cl.duoc.mastermartini.ui.design.foundations

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


fun etiquetaFormulario(etiqueta: String, obligatorio: Boolean = etiqueta.trimEnd().endsWith("*")): String {
    var texto = etiqueta.trim().removeSuffix("*").trim()
    if (texto.endsWith("(Opcional)", ignoreCase = true)) {
        texto = texto.dropLast("(Opcional)".length).trim()
    }
    return if (obligatorio) "$texto *" else "$texto (Opcional)"
}

fun referenciaCampoFormulario(etiqueta: String): String {
    val campo = etiqueta.trim().removeSuffix("*").replace("(Opcional)", "").trim()
    return when {
        campo.contains("RUT", ignoreCase = true) ->
            "Ej.: 123456785 (sin puntos ni guion)"
        campo.contains("correo", ignoreCase = true) -> "ejemplo@correo.cl"
        campo.contains("teléfono", ignoreCase = true) || campo.contains("telefono", ignoreCase = true) -> "+56912345678"
        campo.contains("contraseña", ignoreCase = true) || campo.contains("clave", ignoreCase = true) -> "Ingresa tu contraseña"
        campo.contains("nombre", ignoreCase = true) || campo.contains("apellido", ignoreCase = true) -> "Escribe tu ${campo.lowercase()}"
        campo.contains("razón social", ignoreCase = true) -> "Ej.: Obrador Los Aromos SpA"
        else -> "Escribe ${campo.lowercase()}"
    }
}

@Composable
fun EtiquetaFormulario(
    etiqueta: String,
    obligatorio: Boolean = etiqueta.trimEnd().endsWith("*"),
    modifier: Modifier = Modifier
) {
    Text(
        text = etiquetaFormulario(etiqueta, obligatorio),
        color = TextoPrincipal,
        modifier = modifier
    )
}

@Composable
fun coloresCampoFormulario(
    error: Boolean = false,
    valido: Boolean = false,
    bordeSinFoco: Color? = null
): TextFieldColors {
    val borde = bordeSinFoco ?: if (error) ErrorRojo else if (valido) VerdePino else BordeLino
    return OutlinedTextFieldDefaults.colors(
        focusedContainerColor = CremaCampo,
        unfocusedContainerColor = CremaCampo,
        errorContainerColor = CremaCampo,
        disabledContainerColor = CremaCampo,
        focusedTextColor = TextoPrincipal,
        unfocusedTextColor = TextoPrincipal,
        errorTextColor = TextoPrincipal,
        focusedLabelColor = TextoPrincipal,
        unfocusedLabelColor = TextoPrincipal,
        errorLabelColor = TextoPrincipal,
        focusedPlaceholderColor = TextoSecundario,
        unfocusedPlaceholderColor = TextoSecundario,
        focusedBorderColor = if (error) ErrorRojo else VerdePino,
        unfocusedBorderColor = borde,
        errorBorderColor = ErrorRojo,
        cursorColor = VerdePino
    )
}
