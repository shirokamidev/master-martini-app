package cl.duoc.mastermartini.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties


@Composable
fun anchoDialogoAdaptable(modificadorVertical: Modifier = Modifier): Modifier {
    val configuracion = LocalConfiguration.current
    val alturaMaxima = configuracion.screenHeightDp.dp * 0.86f
    return if (configuracion.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        Modifier.fillMaxWidth(0.74f).widthIn(max = 720.dp).heightIn(max = alturaMaxima)
    } else {
        modificadorVertical.heightIn(max = alturaMaxima)
    }
}

@Composable
fun propiedadesDialogoAdaptable(): DialogProperties {
    return DialogProperties(
        usePlatformDefaultWidth = LocalConfiguration.current.orientation != Configuration.ORIENTATION_LANDSCAPE
    )
}
