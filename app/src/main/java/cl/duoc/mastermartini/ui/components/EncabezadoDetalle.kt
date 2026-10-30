package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun EncabezadoDetalle(
    titulo: String,
    onVolver: () -> Unit,
    onCompartir: () -> Unit,
    esFavorito: Boolean,
    onFavorito: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gate = LocalFavoriteAuthGate.current
    Row(
        modifier = modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = 2.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        IconButton(onClick = onVolver, modifier = Modifier.size(48.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = VerdePino)
        }
        Text(
            text = titulo,
            color = VerdePino,
            fontFamily = Gotham,
            fontSize = EscalaTexto.cuerpoAmplio,
            fontWeight = FontWeight.Bold,
            lineHeight = EspaciadoLineasTexto.linea22,
            maxLines = 2,
            modifier = Modifier.weight(1f).padding(top = 12.dp)
        )
        IconButton(onClick = onCompartir, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Default.Share, contentDescription = "Compartir", tint = VerdePino)
        }
        IconButton(onClick = { if (!gate()) onFavorito() }, modifier = Modifier.size(48.dp)) {
            Icon(
                if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = if (esFavorito) "Quitar de favoritos" else "Guardar en favoritos",
                tint = if (esFavorito) DoradoCaramelo else TextoPrincipal
            )
        }
    }
}
