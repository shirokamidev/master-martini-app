package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cl.duoc.mastermartini.ui.design.atoms.FilterChip
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones


@Composable
fun OpcionSeleccion(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = label,
        modifier = modifier.heightIn(min = Dimensiones.altoFiltroMinimo),
        colors = cl.duoc.mastermartini.ui.design.foundations.coloresFiltro()
    )
}
