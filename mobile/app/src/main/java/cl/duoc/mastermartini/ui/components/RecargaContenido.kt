package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.VerdePino


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecargaContenido(
    refrescando: Boolean,
    habilitado: Boolean,
    onActualizar: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val estado = rememberPullToRefreshState()
    val progreso = estado.distanceFraction.coerceIn(0f, 1f)
    val desplazamiento = if (refrescando) 0.dp else (progreso * 68f).dp

    Box(
        modifier = modifier.background(CremaMarfil).pullToRefresh(
            isRefreshing = refrescando,
            state = estado,
            enabled = habilitado && !refrescando,
            onRefresh = onActualizar
        )
    ) {
        Box(modifier = Modifier.fillMaxSize().offset(y = desplazamiento).background(CremaMarfil)) {
            content()
        }
        if (!refrescando && progreso > 0f) {
            Surface(
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp),
                shape = CircleShape,
                color = CremaTarjeta
            ) {
                CircularProgressIndicator(
                    progress = { progreso },
                    modifier = Modifier.padding(10.dp).size(28.dp),
                    color = VerdePino,
                    strokeWidth = 3.dp
                )
            }
        }
    }
}
