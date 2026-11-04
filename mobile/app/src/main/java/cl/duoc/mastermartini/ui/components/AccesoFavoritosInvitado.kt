package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino

val LocalFavoriteAuthGate = compositionLocalOf<() -> Boolean> { { false } }
val LocalRatingAuthGate = compositionLocalOf<() -> Boolean> { { false } }

@Composable
fun GuestFavoritesMessage(onLogin: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = VerdePino)
            Text("Guarda tus favoritos", color = VerdePino, fontWeight = FontWeight.Bold)
            Text(
                "Inicia sesión para guardar y consultar productos, recetas, cursos, videos y puntos de venta.",
                color = TextoSecundario
            )
            Button(
                onClick = onLogin,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = VerdePino)
            ) { Text("Iniciar sesión", color = Color.White) }
        }
    }
}

enum class GuestAccessReason { FAVORITOS, VALORACIONES, NOTIFICACIONES }

@Composable
fun GuestLoginRequiredDialog(onLogin: () -> Unit, onDismiss: () -> Unit, reason: GuestAccessReason = GuestAccessReason.FAVORITOS) {
    Dialog(onDismissRequest = onDismiss, properties = propiedadesDialogoAdaptable()) {
        Surface(
            modifier = anchoDialogoAdaptable(Modifier.fillMaxWidth()),
            color = CremaMarfil,
            shape = RoundedCornerShape(22.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(
                        when (reason) {
                            GuestAccessReason.NOTIFICACIONES -> Icons.Default.NotificationsNone
                            GuestAccessReason.VALORACIONES -> Icons.Default.Star
                            GuestAccessReason.FAVORITOS -> Icons.Default.FavoriteBorder
                        },
                        contentDescription = null,
                        tint = VerdePino,
                        modifier = Modifier.alinearPrimeraLinea(24.sp, 24.dp)
                    )
                    Text(
                        when (reason) {
                            GuestAccessReason.NOTIFICACIONES -> "Inicia sesión para ver tus notificaciones"
                            GuestAccessReason.VALORACIONES -> "Inicia sesión para valorar contenido"
                            GuestAccessReason.FAVORITOS -> "Inicia sesión para guardar favoritos"
                        },
                        color = VerdePino,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    when (reason) {
                        GuestAccessReason.NOTIFICACIONES -> "Inicia sesión para revisar los avisos del Atelier, las novedades de las categorías que sigues y las respuestas a tus consultas."
                        GuestAccessReason.VALORACIONES -> "Para valorar recetas, cursos y productos con estrellas, o indicar si te gusta un video, inicia sesión. Puedes seguir explorando sin una cuenta."
                        GuestAccessReason.FAVORITOS -> "Para guardar tus productos, recetas, cursos, videos y puntos de venta favoritos, inicia sesión. Puedes seguir explorando sin una cuenta."
                    },
                    color = TextoPrincipal
                )
                Button(
                    onClick = onLogin,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = VerdePino)
                ) { Text("Iniciar sesión", color = Color.White) }
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    border = BorderStroke(1.dp, BordeLino)
                ) { Text("Continuar explorando", color = VerdePino) }
            }
        }
    }
}
