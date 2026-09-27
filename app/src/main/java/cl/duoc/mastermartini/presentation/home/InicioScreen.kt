package cl.duoc.mastermartini.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.R
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro

@Composable
fun InicioScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = Dimensiones.margenPantalla, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioAmplio)
    ) {
        item {
            Text(
                text = "¡Hola, Visitante! Descubre lo nuevo para ti",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = Gotham,
                    fontWeight = FontWeight.Bold,
                    color = VerdePinoOscuro
                ),
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
            )
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(Dimensiones.espacioAmplio),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
                ) {
                    Image(
                        painter = painterResource(R.drawable.martini_master),
                        contentDescription = "Master Martini",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxWidth().height(160.dp)
                    )
                    Text(
                        text = "Maestría Italiana en cada preparación",
                        fontSize = EscalaTexto.tituloSeccion,
                        fontWeight = FontWeight.Bold,
                        color = VerdePino
                    )
                    Text(
                        text = "Productos premium para alta pastelería, chocolatería y panadería profesional en Chile.",
                        fontSize = EscalaTexto.secundario,
                        color = TextoSecundario
                    )
                }
            }
        }
    }
}
