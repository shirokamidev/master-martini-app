package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun SelectorLista(
    titulo: String,
    opciones: List<String>,
    onSeleccionar: (String) -> Unit,
    onVolver: () -> Unit,
    oscurecerFondo: Boolean = false
) {
    var busqueda by rememberSaveable(titulo) { mutableStateOf("") }
    val opcionesVisibles = remember(busqueda, opciones) {
        opciones.filter { it.contains(busqueda.trim(), ignoreCase = true) }
    }

    val alturaLista = LocalConfiguration.current.screenHeightDp.dp * 0.80f
    Dialog(
        onDismissRequest = onVolver,
        properties = propiedadesDialogoAdaptable()
    ) {
        if (oscurecerFondo) FondoModalGestion()
        Surface(
            modifier = anchoDialogoAdaptable(Modifier.fillMaxWidth().padding(horizontal = 12.dp)),
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioAmpliado),
            color = CremaMarfil
        ) {
            Column(modifier = Modifier.fillMaxWidth().heightIn(max = alturaLista).padding(vertical = 12.dp)) {
                Text(
                    titulo,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 12.dp),
                    color = VerdePino,
                    fontSize = EscalaTexto.tituloTarjeta,
                    lineHeight = EspaciadoLineasTexto.linea28,
                    fontWeight = FontWeight.Bold
                )
                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it.take(100) },
                    placeholder = { Text("Buscar ${titulo.lowercase()}") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = VerdePino) },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                    singleLine = true,
                    shape = RoundedCornerShape(Dimensiones.radioTarjeta)
                )
                Column(
                    modifier = Modifier.fillMaxWidth().weight(1f, fill = false)
                        .verticalScroll(rememberScrollState())
                ) {
                    if (opcionesVisibles.isEmpty()) {
                        Text("No hay resultados para esa búsqueda.",
                            modifier = Modifier.padding(20.dp), color = TextoSecundario)
                    }
                    opcionesVisibles.forEach { opcion ->
                        Text(
                            text = opcion,
                            modifier = Modifier.fillMaxWidth()
                                .clickable { onSeleccionar(opcion) }
                                .padding(horizontal = 24.dp, vertical = 17.dp),
                            color = TextoPrincipal
                        )
                        HorizontalDivider(color = BordeLino)
                    }
                }
                Button(
                    onClick = onVolver,
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo).padding(horizontal = 16.dp, vertical = 8.dp), shape = RoundedCornerShape(Dimensiones.radioBoton)
                ) { Text("Cerrar") }
            }
        }
    }
}
