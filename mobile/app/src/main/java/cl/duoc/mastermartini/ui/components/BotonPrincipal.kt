package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun BotonPrincipal(texto: String, alPresionar: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = alPresionar,
        shape = RoundedCornerShape(Dimensiones.radioBoton),
        modifier = modifier.heightIn(min = Dimensiones.altoBotonMinimo),
        colors = ButtonDefaults.buttonColors(containerColor = VerdePino, contentColor = Color.White),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp)
    ) {
        Text(text = texto, maxLines = 1, softWrap = false, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}
