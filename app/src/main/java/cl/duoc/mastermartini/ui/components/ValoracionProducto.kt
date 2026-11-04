package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.TextButton
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import java.util.Locale


fun mostrarValoracion(valoracion: Float): String = String.format(Locale.forLanguageTag("es-CL"), "%.1f", valoracion)

@Composable
fun ResumenVisualValoracion(valoracion: Float, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Star, contentDescription = null, tint = DoradoCaramelo, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(3.dp))
        Text("${mostrarValoracion(valoracion)}/5", fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DialogoValoracionProducto(
    valoracionActual: Float,
    cantidadValoraciones: Int,
    onGuardar: (Int) -> Unit,
    onCerrar: () -> Unit
) {
    var seleccion by remember { mutableIntStateOf(0) }
    AlertDialog(
            properties = cl.duoc.mastermartini.ui.components.propiedadesDialogoAdaptable(),
            modifier = cl.duoc.mastermartini.ui.components.anchoDialogoAdaptable(),
        onDismissRequest = onCerrar,
        containerColor = androidx.compose.ui.graphics.Color.White,
        titleContentColor = VerdePino,
        textContentColor = TextoSecundario,
        title = { Text("Valorar producto", color = VerdePino) },
        text = {
            androidx.compose.foundation.layout.Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Promedio ${mostrarValoracion(valoracionActual)}/5 · $cantidadValoraciones valoraciones", color = TextoSecundario)
                Text("Selecciona de 1 a 5 estrellas")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    (1..5).forEach { estrella ->
                        IconButton(onClick = { seleccion = estrella }, modifier = Modifier.size(44.dp)) {
                            Icon(
                                imageVector = if (estrella <= seleccion) Icons.Default.Star else Icons.Default.StarBorder,
                                contentDescription = "$estrella estrellas",
                                tint = DoradoCaramelo
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onGuardar(seleccion) },
                enabled = seleccion in 1..5,
                colors = ButtonDefaults.textButtonColors(contentColor = VerdePino)
            ) {
                Text("Guardar valoración")
            }
        },
        dismissButton = { TextButton(onClick = onCerrar) { Text("Cancelar") } }
    )
}
