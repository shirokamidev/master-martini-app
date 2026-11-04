package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp


@Composable
fun Modifier.alinearPrimeraLinea(altoLinea: TextUnit, tamanoIcono: Dp): Modifier {
    val altoEnDp = with(LocalDensity.current) { altoLinea.toDp() }
    return this.offset(y = (altoEnDp - tamanoIcono) / 2)
}

@Composable
fun Modifier.alinearTextoConCasilla(altoLinea: TextUnit, altoCasilla: Dp): Modifier {
    val altoLineaDp = with(LocalDensity.current) { altoLinea.toDp() }
    val espacioSuperior = ((altoCasilla - altoLineaDp) / 2).coerceAtLeast(0.dp)
    return this.padding(top = espacioSuperior)
}
