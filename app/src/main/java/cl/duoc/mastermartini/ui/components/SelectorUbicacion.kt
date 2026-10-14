package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.domain.model.UbicacionesLocales
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun SelectorUbicacion(
    region: String,
    comuna: String,
    onRegionChange: (String) -> Unit,
    onComunaChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorRegion: String? = null,
    errorComuna: String? = null,
    mostrarIconos: Boolean = true
) {
    var seleccionActual by remember { mutableStateOf("") }
    var avisoRegion by remember { mutableStateOf(false) }
    val comunas = UbicacionesLocales.comunasSugeridas(region)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Región de residencia *")
            OpcionUbicacion(
                texto = region.ifBlank { "Elegir región" },
                icono = if (mostrarIconos) Icons.Default.LocationOn else null,
                error = errorRegion,
                valido = region in UbicacionesLocales.regiones,
                onClick = { seleccionActual = "Región" }
            )
            if (errorRegion != null) TextoErrorCampo(errorRegion)
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Comuna de residencia *")
            OpcionUbicacion(
                texto = comuna.ifBlank { "Elegir comuna" },
                icono = if (mostrarIconos) Icons.Default.Place else null,
                error = errorComuna,
                valido = comuna.isNotBlank() && comuna in comunas,
                onClick = {
                    if (region !in UbicacionesLocales.regiones) avisoRegion = true
                    else seleccionActual = "Comuna"
                }
            )
            if (errorComuna != null) TextoErrorCampo(errorComuna)
        }
    }

    if (avisoRegion) {
        AlertDialog(
            containerColor = cl.duoc.mastermartini.ui.theme.CremaMarfil,
            titleContentColor = cl.duoc.mastermartini.ui.theme.VerdePino,
            textContentColor = cl.duoc.mastermartini.ui.theme.TextoPrincipal,
            tonalElevation = 0.dp,
            onDismissRequest = { avisoRegion = false },
            title = { Text("Selecciona una región") },
            text = { Text("Primero debes elegir tu región de residencia. Después podrás seleccionar la comuna correspondiente.") },
            confirmButton = {
                TextButton(onClick = { avisoRegion = false; seleccionActual = "Región" }) {
                    Text("Elegir región")
                }
            },
            dismissButton = {
                TextButton(onClick = { avisoRegion = false }) { Text("Cerrar") }
            }
        )
    }
    if (seleccionActual == "Región") {
        SelectorLista("Región", UbicacionesLocales.regiones, onSeleccionar = {
            onRegionChange(it)
            if (it != region) onComunaChange("")
            seleccionActual = ""
        }, onVolver = { seleccionActual = "" })
    }
    if (seleccionActual == "Comuna") {
        SelectorLista("Comuna", comunas, onSeleccionar = {
            onComunaChange(it)
            seleccionActual = ""
        }, onVolver = { seleccionActual = "" })
    }
}

@Composable
private fun OpcionUbicacion(
    texto: String,
    error: String?,
    valido: Boolean,
    icono: androidx.compose.ui.graphics.vector.ImageVector?,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
        shape = RoundedCornerShape(Dimensiones.radioBoton),
        border = BorderStroke(1.dp, if (error != null) ErrorRojo else if (valido) VerdePino else BordeLino)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (icono != null) {
                Icon(icono, contentDescription = null, tint = if (error != null) ErrorRojo else VerdePino, modifier = Modifier.alinearPrimeraLinea(24.sp, 24.dp))
            }
            Text(
                text = texto,
                color = TextoPrincipal,
                lineHeight = EspaciadoLineasTexto.linea24,
                modifier = Modifier.weight(1f).padding(start = if (icono == null) 0.dp else 12.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                fontWeight = if (error != null) FontWeight.Bold else FontWeight.Normal
            )
            if (error != null) {
                Icon(Icons.Default.ErrorOutline, contentDescription = "Error en selección", tint = ErrorRojo, modifier = Modifier.alinearPrimeraLinea(24.sp, 24.dp))
            } else if (valido) {
                Icon(Icons.Default.CheckCircleOutline, contentDescription = "Selección válida", tint = VerdePino, modifier = Modifier.alinearPrimeraLinea(24.sp, 24.dp))
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = if (error != null) ErrorRojo else VerdePino, modifier = Modifier.alinearPrimeraLinea(24.sp, 24.dp))
        }
    }
}
