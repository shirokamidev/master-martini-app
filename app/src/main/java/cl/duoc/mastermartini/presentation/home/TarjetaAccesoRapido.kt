package cl.duoc.mastermartini.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario

@Composable
fun TarjetaAccesoRapido(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    iconoColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().heightIn(min = 152.dp).padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(38.dp).background(iconoColor.copy(alpha = 0.12f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icono, contentDescription = null, tint = iconoColor, modifier = Modifier.size(25.dp))
            }
            Text(
                if (titulo == "Dónde comprar") "UBICACIONES" else "ESCÁNER",
                fontSize = EscalaTexto.minimo,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = iconoColor,
                maxLines = 1,
                modifier = Modifier.background(iconoColor.copy(alpha = 0.12f), RoundedCornerShape(9.dp)).padding(horizontal = 10.dp, vertical = 5.dp)
            )
            Text(
                titulo,
                fontSize = EscalaTexto.etiqueta,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = TextoPrincipal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = EscalaTexto.etiqueta * 1.2f
            )
            Text(
                subtitulo,
                fontSize = EscalaTexto.pequeno,
                textAlign = TextAlign.Center,
                color = TextoSecundario,
                lineHeight = EscalaTexto.pequeno * 1.25f
            )
        }
    }
}
