package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino

@Composable
fun PanelPreferenciasNotificaciones(
    novedades: Boolean,
    intereses: Boolean,
    onNovedades: (Boolean) -> Unit,
    onIntereses: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    showTitle: Boolean = true
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (showTitle) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = VerdePino)
                    Text("Mis notificaciones", color = VerdePino, fontWeight = FontWeight.Bold)
                }
                Text("Elige los avisos que deseas recibir en este dispositivo y en tu cuenta.", color = TextoSecundario)
                HorizontalDivider(color = BordeLino)
            }
            NotificationPreferenceItem(
                "Novedades del Atelier",
                "Avisos y comunicados publicados por administración o Marketing.",
                novedades, onNovedades
            )
            HorizontalDivider(color = BordeLino)
            NotificationPreferenceItem(
                "Contenido de mis intereses",
                "Nuevos productos, recetas, cursos y videos en categorías que sigues.",
                intereses, onIntereses
            )
        }
    }
}

@Composable
private fun NotificationPreferenceItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = TextoPrincipal, fontWeight = FontWeight.SemiBold)
            Text(description, color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedTrackColor = VerdePino,
                checkedThumbColor = Color.White,
                uncheckedTrackColor = BordeLino,
                uncheckedThumbColor = Color.White,
                uncheckedBorderColor = VerdePino
            )
        )
    }
}
