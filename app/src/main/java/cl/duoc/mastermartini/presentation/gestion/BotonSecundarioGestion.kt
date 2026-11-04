package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.DoradoBoton

@Composable
internal fun BotonSecundarioGestion(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(Dimensiones.radioBoton),
    border: BorderStroke? = null,
    colors: ButtonColors = ButtonDefaults.buttonColors(containerColor = DoradoBoton, contentColor = Color.White),
    content: @Composable RowScope.() -> Unit
) {
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    Button(
        onClick = onClick,
        enabled = operaciones.isEmpty(),
        modifier = modifier.heightIn(min = Dimensiones.altoBotonMinimo),
        shape = shape,
        border = border,
        colors = colors,
        content = content
    )
}
