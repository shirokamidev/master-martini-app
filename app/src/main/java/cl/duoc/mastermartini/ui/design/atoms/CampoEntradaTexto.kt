package cl.duoc.mastermartini.ui.design.atoms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.IconoEstadoCampo
import cl.duoc.mastermartini.ui.components.campoCumpleFormato
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun CampoEntradaTexto(
    etiqueta: String,
    valor: String,
    onCambiar: (String) -> Unit,
    maximo: Int,
    error: String? = null,
    lineas: Int = 1,
    valido: Boolean? = null,
    iconoInicio: ImageVector? = null
) {
    val campoValido = valido ?: campoCumpleFormato(valor, etiqueta)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario(etiqueta)
        OutlinedTextField(
            value = valor,
            onValueChange = { onCambiar(cl.duoc.mastermartini.domain.usecase.validation.LimitesEntrada.texto(it, maximo)) },
            modifier = Modifier.fillMaxWidth(),
            label = null,
            placeholder = {
                Text(
                    cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario(etiqueta)
                )
            },
            leadingIcon = if (iconoInicio == null) null else {
                { Icon(iconoInicio, contentDescription = null, tint = if (error != null) ErrorRojo else VerdePino) }
            },
            isError = error != null,
            trailingIcon = if (lineas > 1) null else {
                { IconoEstadoCampo(valor, etiqueta, error = error != null, valido = campoValido) }
            },
            singleLine = lineas == 1,
            minLines = lineas,
            maxLines = if (lineas == 1) 1 else lineas + 3,
            colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                error = error != null,
                valido = campoValido
            ),
            supportingText = if (error == null) null else {
                { Text(error, color = ErrorRojo, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) }
            }
        )
    }
}
