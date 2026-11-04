package cl.duoc.mastermartini.ui.design.foundations

import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.SelectableChipColors
import androidx.compose.runtime.Composable
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor


@Composable
fun coloresFiltro(): SelectableChipColors {
    return FilterChipDefaults.filterChipColors(
        containerColor = CremaCampo,
        labelColor = TextoPrincipal,
        selectedContainerColor = VerdePinoContenedor,
        selectedLabelColor = VerdePino
    )
}
