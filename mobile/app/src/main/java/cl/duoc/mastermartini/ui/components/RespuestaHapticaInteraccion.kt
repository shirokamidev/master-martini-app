package cl.duoc.mastermartini.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback


@Composable
fun recordarVibracionInteraccion(): () -> Unit {
    val haptica = LocalHapticFeedback.current
    val habilitada = RespuestaHapticaLocal.current
    return remember(haptica, habilitada) {
        {
            if (habilitada) haptica.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }
}
