package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun CampoNombreRegistro(
    etiqueta: String,
    valor: String,
    onValorChange: (String) -> Unit,
    error: String? = null
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario(etiqueta)
        OutlinedTextField(
            value = valor,
            onValueChange = onValorChange,
            modifier = Modifier.fillMaxWidth(),
            label = null,
            placeholder = { Text(cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario(etiqueta)) },
            isError = error != null,
            singleLine = true,
            trailingIcon = { IconoEstadoCampo(valor, etiqueta, error != null) },
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = null, tint = if (error != null) ErrorRojo else VerdePino)
            },
            supportingText = if (error != null) {
                { Text(error, color = ErrorRojo, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) }
            } else null,
            colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                error = error != null,
                valido = campoCumpleFormato(valor, etiqueta)
            )
        )
    }
}
