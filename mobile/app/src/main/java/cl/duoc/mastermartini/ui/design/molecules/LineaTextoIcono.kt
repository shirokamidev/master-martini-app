package cl.duoc.mastermartini.ui.design.molecules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun LineaTextoIcono(icono: ImageVector, texto: String) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(icono, contentDescription = null, modifier = Modifier.size(20.dp).alinearPrimeraLinea(24.sp, 20.dp), tint = VerdePino)
        Text(texto, modifier = Modifier.weight(1f), color = TextoSecundario,
            lineHeight = EspaciadoLineasTexto.linea24, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}
