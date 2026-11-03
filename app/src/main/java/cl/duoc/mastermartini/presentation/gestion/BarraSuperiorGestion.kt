package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.R
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun BarraSuperiorGestion(onMenuClick: () -> Unit, onNotificationsClick: () -> Unit, onCerrarSesion: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(CremaTarjeta),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onMenuClick,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 8.dp)
                .size(48.dp)
        ) {
            Icon(Icons.Default.Menu, contentDescription = "Abrir menú de gestión", tint = VerdePino)
        }
        Image(
            painter = painterResource(R.drawable.martini_master),
            contentDescription = "Master Martini Chile",
            modifier = Modifier.width(142.dp).height(52.dp),
            contentScale = ContentScale.Fit
        )
    }
}
