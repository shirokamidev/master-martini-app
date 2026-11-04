package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun AccesoFavoritosPerfil(
    titulo: String,
    descripcion: String,
    icono: ImageVector,
    onClick: () -> Unit,
    colorIcono: Color = DoradoCaramelo
) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .background(CremaCampo, RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier.size(36.dp).background(colorIcono.copy(alpha = 0.14f),
                RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioCompacto)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icono, contentDescription = null, tint = colorIcono, modifier = Modifier.size(20.dp))
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = titulo,
                fontSize = EscalaTexto.secundario,
                fontWeight = FontWeight.Bold,
                color = TextoPrincipal,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = descripcion,
                fontSize = EscalaTexto.pequeno,
                color = TextoSecundario,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(
            text = "Ver",
            fontSize = EscalaTexto.detalle,
            fontWeight = FontWeight.Bold,
            color = VerdePino,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(start = 4.dp, top = 6.dp)
        )
    }
}
