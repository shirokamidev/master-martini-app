package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.MensajeErrorFondo
import cl.duoc.mastermartini.ui.theme.MensajeExitoFondo
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun MensajeFormulario(texto: String, correcto: Boolean, modifier: Modifier = Modifier) {
    if (texto.isBlank()) return
    val esConfirmacion = correcto || esMensajeCorrecto(texto)
    val color = if (esConfirmacion) VerdePino else ErrorRojo
    val fondo = if (esConfirmacion) MensajeExitoFondo else MensajeErrorFondo
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = Dimensiones.espacioError)
            .background(fondo, RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioFiltro))
            .border(BorderStroke(1.dp, color), RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioFiltro))
            .padding(12.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = if (esConfirmacion) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
            contentDescription = if (esConfirmacion) "Confirmación" else "Error",
            tint = color,
            modifier = Modifier.size(20.dp).alinearPrimeraLinea(22.sp, 20.dp)
        )
        Text(texto, color = color, fontWeight = FontWeight.Bold, fontSize = EscalaTexto.etiqueta,
            lineHeight = EspaciadoLineasTexto.linea22, modifier = Modifier.weight(1f))
    }
}

fun esMensajeCorrecto(texto: String): Boolean {
    val mensaje = texto.trim().lowercase()
    if (mensaje.isBlank()) return false
    val alertas = listOf(
        "no ", "no se ", "no puedes", "no tiene", "sin ", "error", "revisa", "debes",
        "ingresa", "falta", "incorrect", "inválid", "invalido", "ya existe",
        "ya está registrado", "es obligatorio", "debe tener", "el formato", "no fue posible"
    )
    if (mensaje.contains("incorrectamente") || alertas.any { mensaje.startsWith(it) } || listOf(
            " no se ", " no puedes ", " ya está registrado", " no corresponde", " no está "
        ).any { mensaje.contains(it) }) return false
    return listOf(
        "guardad", "actualizad", "publicad", "cread", "eliminad", "registrad",
        "enviad", "correctamente", "cargad", "seleccionad", "restablecid", "agregad", "retirad"
    ).any { mensaje.contains(it) }
}
