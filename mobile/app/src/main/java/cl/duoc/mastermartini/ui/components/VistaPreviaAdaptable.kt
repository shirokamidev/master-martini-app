package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun VistaPreviaAdaptable(columnas: Int) {
    Column(
        modifier = Modifier.background(CremaMarfil).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("MASTER MARTINI", fontWeight = FontWeight.Bold, fontSize = EscalaTexto.tituloTarjeta, color = VerdePino)
        Text("Productos destacados", fontWeight = FontWeight.Bold, fontSize = EscalaTexto.cuerpo, color = VerdePino)
        val nombres = listOf("Chocolates Caravella", "Cremas Decor Up", "Margarinas Máster")
        for (fila in nombres.chunked(columnas)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                for (nombre in fila) {
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(nombre, fontWeight = FontWeight.Bold)
                            BotonPrincipal("Dónde comprar", {})
                        }
                    }
                }
            }
        }
    }
}

@Preview(name = "Teléfono compacto", widthDp = 360, heightDp = 740, showBackground = true)
@Composable
fun VistaPreviaCompacta() { VistaPreviaAdaptable(2) }

@Preview(name = "Tableta mediana", widthDp = 760, heightDp = 880, showBackground = true)
@Composable
fun VistaPreviaMediana() { VistaPreviaAdaptable(3) }

@Preview(name = "Pantalla expandida", widthDp = 1000, heightDp = 800, showBackground = true)
@Composable
fun VistaPreviaExpandida() { VistaPreviaAdaptable(4) }
