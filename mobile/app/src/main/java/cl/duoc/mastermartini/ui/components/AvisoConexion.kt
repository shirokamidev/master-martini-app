package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.BotonAccion

@Composable
fun AvisoConexion(
    mensaje: String,
    procesando: Boolean,
    onReintentar: () -> Unit,
    modifier: Modifier = Modifier,
    informacionPrevia: Boolean = false
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(if (informacionPrevia) "Información sin actualizar." else "No se pudo obtener la información actualizada.")
        Text(mensaje)
        BotonAccion("Reintentar", onReintentar, procesando = procesando)
    }
}
