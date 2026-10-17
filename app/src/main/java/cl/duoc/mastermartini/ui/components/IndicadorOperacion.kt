package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
internal fun IndicadorOperacion() {
    CircularProgressIndicator(
        modifier = Modifier.size(20.dp),
        color = Color.White,
        strokeWidth = 2.dp
    )
}

@Composable
internal fun TextoBotonOperacion(texto: String, procesando: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (procesando) {
            IndicadorOperacion()
            Spacer(modifier = Modifier.size(10.dp))
        }
        Text(texto, color = Color.White, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
    }
}
