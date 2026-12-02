package cl.duoc.mastermartini.ui.design.organisms

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.unit.Constraints


@Composable
fun TarjetaConPie(
    contenido: @Composable () -> Unit,
    pie: @Composable () -> Unit
) {
    Layout(
        content = {
            Box(modifier = Modifier.layoutId("contenido").fillMaxWidth()) {
                contenido()
            }
            Box(modifier = Modifier.layoutId("pie").fillMaxWidth()) {
                pie()
            }
        },
        modifier = Modifier.fillMaxWidth()
    ) { elementos, restricciones ->
        val restriccionesContenido = restricciones.copy(
            minHeight = 0,
            maxHeight = Constraints.Infinity
        )
        val cuerpoMedido = elementos[0].measure(restriccionesContenido)
        val pieMedido = elementos[1].measure(restriccionesContenido)
        val altura = (cuerpoMedido.height + pieMedido.height)
            .coerceAtLeast(restricciones.minHeight)
            .coerceAtMost(restricciones.maxHeight)
        val ancho = maxOf(cuerpoMedido.width, pieMedido.width)
            .coerceAtLeast(restricciones.minWidth)
            .coerceAtMost(restricciones.maxWidth)

        layout(ancho, altura) {
            cuerpoMedido.placeRelative(0, 0)
            pieMedido.placeRelative(0, altura - pieMedido.height)
        }
    }
}
