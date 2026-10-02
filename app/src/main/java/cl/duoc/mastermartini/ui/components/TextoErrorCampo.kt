package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto


@Composable
fun TextoErrorCampo(mensaje: String, modifier: Modifier = Modifier) {
    if (mensaje.isBlank()) return
    Text(
        text = mensaje,
        color = ErrorRojo,
        fontSize = EscalaTexto.detalle,
        lineHeight = EspaciadoLineasTexto.linea18,
        fontWeight = FontWeight.Bold,
        modifier = modifier.fillMaxWidth()
    )
}
