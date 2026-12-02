package cl.duoc.mastermartini.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import cl.duoc.mastermartini.ui.design.atoms.FilterChip
import cl.duoc.mastermartini.ui.design.foundations.coloresFiltro


@Composable
fun OpcionFiltro(texto: String, seleccionado: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = seleccionado,
        onClick = onClick,
        label = {
            Text(texto, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
        },
        modifier = Modifier,
        colors = coloresFiltro()
    )
}
