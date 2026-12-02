package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor
import kotlinx.coroutines.delay


@Composable
fun BotonPerfil(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interaccion = remember { MutableInteractionSource() }
    val pulsado by interaccion.collectIsPressedAsState()
    var seleccionadoTemporal by remember { mutableStateOf(false) }
    LaunchedEffect(seleccionadoTemporal) {
        if (seleccionadoTemporal) {
            delay(350)
            seleccionadoTemporal = false
        }
    }
    OutlinedButton(
        onClick = { seleccionadoTemporal = true; onClick() },
        modifier = modifier.heightIn(min = Dimensiones.altoBotonMinimo),
        shape = RoundedCornerShape(Dimensiones.radioBoton),
        interactionSource = interaccion,
        border = BorderStroke(1.dp, if (pulsado || seleccionadoTemporal) VerdePino else BordeLino),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (pulsado || seleccionadoTemporal) VerdePinoContenedor else Color.Transparent,
            contentColor = VerdePino
        )
    ) {
        Text(texto, fontWeight = FontWeight.Bold, maxLines = 1, textAlign = TextAlign.Center, softWrap = false)
    }
}
