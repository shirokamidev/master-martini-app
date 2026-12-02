package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun TextoConIcono(
    icono: ImageVector,
    texto: String,
    color: Color,
    modifier: Modifier = Modifier,
    tamanoIcono: Dp = 20.dp,
    tamanoTexto: TextUnit = 14.sp,
    pesoTexto: FontWeight = FontWeight.Medium
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(tamanoIcono).alinearPrimeraLinea(tamanoTexto * 1.45f, tamanoIcono)
        )
        Text(
            text = texto,
            color = color,
            fontSize = tamanoTexto,
            lineHeight = tamanoTexto * 1.45f,
            fontWeight = pesoTexto,
            modifier = Modifier.weight(1f)
        )
    }
}
