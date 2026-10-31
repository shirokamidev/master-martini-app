package cl.duoc.mastermartini.presentation.catalogo

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
fun ElementoEtapaTermica(
    etapa: String,
    temperatura: String,
    descripcion: String,
    icono: ImageVector,
    iconoColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.heightIn(min = if (LocalDensity.current.fontScale >= 1.15f) 112.dp else 158.dp),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = iconoColor,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = etapa,
                fontSize = EscalaTexto.minimo,
                color = TextoSecundario,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = temperatura,
                fontSize = EscalaTexto.pequeno,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Text(
                text = descripcion,
                fontSize = EscalaTexto.minimo,
                color = TextoSecundario,
                lineHeight = EspaciadoLineasTexto.linea11,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}
