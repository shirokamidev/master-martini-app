package cl.duoc.mastermartini.presentation.scanner

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.DoradoReceta


@Composable
fun SuperposicionEscanerLaser(
    laserProgress: Float,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {

        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 3.dp.toPx()
            val cornerLength = 26.dp.toPx()
            val colorDorado = DoradoReceta

            drawLine(colorDorado, Offset(0f, 0f), Offset(cornerLength, 0f), strokeWidth)
            drawLine(colorDorado, Offset(0f, 0f), Offset(0f, cornerLength), strokeWidth)

            drawLine(colorDorado, Offset(size.width, 0f), Offset(size.width - cornerLength, 0f), strokeWidth)
            drawLine(colorDorado, Offset(size.width, 0f), Offset(size.width, cornerLength), strokeWidth)

            drawLine(colorDorado, Offset(0f, size.height), Offset(cornerLength, size.height), strokeWidth)
            drawLine(colorDorado, Offset(0f, size.height), Offset(0f, size.height - cornerLength), strokeWidth)

            drawLine(colorDorado, Offset(size.width, size.height), Offset(size.width - cornerLength, size.height), strokeWidth)
            drawLine(colorDorado, Offset(size.width, size.height), Offset(size.width, size.height - cornerLength), strokeWidth)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .height(2.dp)
                .align(Alignment.TopCenter)
                .offset(y = (laserProgress * 186).dp)
                .background(DoradoCaramelo)
        )
    }
}
