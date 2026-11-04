package cl.duoc.mastermartini.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun TarjetaBannerClaseMagistral(
    onVerRecetasClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaCampo),
        border = BorderStroke(1.5.dp, DoradoCaramelo),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.School,
                    contentDescription = "Masterclass",
                    tint = DoradoCaramelo,
                    modifier = Modifier.size(20.dp).alinearPrimeraLinea(17.sp, 20.dp)
                )
                Text(
                    text = "ATELIER MASTER MARTINI - FORMACIÓN CONTINUA",
                    fontSize = EscalaTexto.pequeno,
                    lineHeight = EspaciadoLineasTexto.linea17,
                    fontWeight = FontWeight.Bold,
                    color = DoradoCaramelo,
                    letterSpacing = EscalaEspaciadoLetras.valor1
                )
            }

            Text(
                text = "Atelier Master Martini: Formación Continua y Técnicas de Pastelería",
                fontSize = EscalaTexto.cuerpo,
                fontWeight = FontWeight.Bold,
                fontFamily = Gotham,
                color = TextoPrincipal,
                lineHeight = EspaciadoLineasTexto.linea22
            )

            Text(
                text = "Domina las técnicas de chocolatería, batido de cremas UHT y laminado de masas con nuestros Chefs Asesores.",
                fontSize = EscalaTexto.detalle,
                color = TextoSecundario,
                lineHeight = EspaciadoLineasTexto.linea17
            )

            Button(
                onClick = onVerRecetasClick,
                shape = RoundedCornerShape(Dimensiones.radioBoton),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdePino,
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 9.dp), modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo)
            ) {
                Text(
                    text = "Explorar recetas y cursos",
                    fontSize = EscalaTexto.detalle,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
