package cl.duoc.mastermartini.ui.design.atoms

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun BotonAccion(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    procesando: Boolean = false,
    habilitado: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
        enabled = habilitado && !procesando,
        colors = ButtonDefaults.buttonColors(containerColor = VerdePino, disabledContainerColor = if (procesando) VerdePino else Color.LightGray, disabledContentColor = Color.White),
        shape = RoundedCornerShape(Dimensiones.radioBoton)
    ) {
        if (procesando) {
            cl.duoc.mastermartini.ui.components.IndicadorOperacion()
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.size(10.dp))
        }
        Text(
            texto,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}
