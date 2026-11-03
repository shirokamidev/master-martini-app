package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario
import cl.duoc.mastermartini.ui.theme.VerdePino

@Composable
internal fun SelectorCategoriasGestion(
    etiqueta: String,
    categoria: String,
    obligatorio: Boolean = true,
    onClick: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        EtiquetaFormulario(if (obligatorio) "$etiqueta *" else etiqueta)
        OutlinedButton(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
            border = BorderStroke(1.dp, VerdePino)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = categoria.ifBlank { "Elegir categoría" },
                    color = VerdePino,
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.Default.ChevronRight, contentDescription = "Elegir categoría", tint = VerdePino)
            }
        }
    }
}
