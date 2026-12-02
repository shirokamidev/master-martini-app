package cl.duoc.mastermartini.ui.utils

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


@Composable
fun libraryColumnCount(): Int {
    val configuracion = LocalConfiguration.current
    val ancho = with(LocalDensity.current) { LocalWindowInfo.current.containerSize.width.toDp() }
    return if (configuracion.orientation == Configuration.ORIENTATION_LANDSCAPE &&
        ancho >= 480.dp) 2 else 1
}

@Composable
fun responsiveCardImageHeight(normal: Dp, mediana: Dp, grande: Dp): Dp {
    val escala = LocalDensity.current.fontScale
    return when {
        escala >= 1.25f -> grande
        escala > 1.05f -> mediana
        else -> normal
    }
}
