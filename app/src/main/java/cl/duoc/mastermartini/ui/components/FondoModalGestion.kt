package cl.duoc.mastermartini.ui.components

import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.window.DialogWindowProvider

@Composable
fun FondoModalGestion() {
    val vista = LocalView.current
    DisposableEffect(vista) {
        val ventana = (vista.parent as? DialogWindowProvider)?.window
        val opacidadOriginal = ventana?.attributes?.dimAmount
        ventana?.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
        ventana?.setDimAmount(0.62f)
        onDispose {
            if (opacidadOriginal != null) ventana?.setDimAmount(opacidadOriginal)
        }
    }
}
