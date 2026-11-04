package cl.duoc.mastermartini.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro


@Composable
fun HeroBannerMasterMartini(
    onExplorarCatalogoClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioAmpliado),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            ImagenEnCarga(
                model = "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&w=1600&q=85",
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier.matchParentSize().background(
                    Brush.verticalGradient(listOf(VerdePinoOscuro.copy(alpha = 0.62f), VerdePino.copy(alpha = 0.55f)))
                )
            )
            Column(
                modifier = Modifier.fillMaxWidth().padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Text(
                    text = "ECCELLENZA PASTICCERA ITALIANA",
                    fontSize = EscalaTexto.minimo,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    letterSpacing = EscalaEspaciadoLetras.valor1_3,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Maestría Italiana en cada preparación",
                    fontSize = EscalaTexto.tituloSeccion,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Gotham,
                    color = Color.White,
                    lineHeight = EspaciadoLineasTexto.linea28
                )

                Text(
                    text = "Productos premium para alta pastelería, chocolatería y panadería profesional en Chile.",
                    fontSize = EscalaTexto.secundario,
                    color = VerdePinoContenedor,
                    lineHeight = EspaciadoLineasTexto.linea18
                )

                Spacer(modifier = Modifier.height(6.dp))

                Button(
                    onClick = onExplorarCatalogoClick,
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                    shape = RoundedCornerShape(Dimensiones.radioBoton),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CremaTarjeta,
                        contentColor = VerdePino
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 11.dp)
                ) {
                    Text(
                        text = "EXPLORAR CATÁLOGO",
                        fontSize = EscalaTexto.detalle,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = EscalaEspaciadoLetras.valor0_8,
                        color = VerdePino
                    )
                }
            }
        }
    }
}
