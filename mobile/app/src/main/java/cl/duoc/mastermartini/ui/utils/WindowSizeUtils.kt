package cl.duoc.mastermartini.ui.utils

import androidx.activity.compose.LocalActivity
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable


@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun getWindowWidthSizeClass(): WindowWidthSizeClass {
    val actividad = LocalActivity.current
    if (actividad == null) return WindowWidthSizeClass.Compact
    return calculateWindowSizeClass(actividad).widthSizeClass
}

fun columnsForWindowSize(tamano: WindowWidthSizeClass): Int {
    return when (tamano) {
        WindowWidthSizeClass.Expanded -> 4
        WindowWidthSizeClass.Medium -> 3
        else -> 2
    }
}
