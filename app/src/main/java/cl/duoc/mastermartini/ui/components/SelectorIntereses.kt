package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.FilterChip
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.TextoPrincipal


@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun SelectorIntereses(
    titulo: String,
    opciones: List<String>,
    seleccionados: Set<String>,
    onSeleccionar: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(titulo, color = TextoPrincipal, fontWeight = FontWeight.SemiBold)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            opciones.forEach { opcion ->
                FilterChip(
                    selected = opcion in seleccionados,
                    onClick = { onSeleccionar(opcion) },
                    modifier = Modifier.heightIn(min = Dimensiones.altoFiltroMinimo),
                    colors = cl.duoc.mastermartini.ui.design.foundations.coloresFiltro(),
                    label = { Text(opcion, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
            }
        }
    }
}
