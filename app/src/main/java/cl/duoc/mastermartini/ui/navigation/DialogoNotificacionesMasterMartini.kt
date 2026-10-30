package cl.duoc.mastermartini.ui.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.window.Dialog
import cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.RojoEliminar
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro


@Composable
fun DialogoNotificacionesMasterMartini(
    novedades: List<NotificacionEntity>,
    onEliminar: (Int) -> Unit,
    onAbrir: (NotificacionEntity) -> Unit,
    onEliminarTodas: () -> Unit,
    onDismiss: () -> Unit
) {
    val alturaDisponible = LocalConfiguration.current.screenHeightDp.dp
    val colorEliminar = RojoEliminar
    var expandidas by remember { mutableStateOf(setOf<Int>()) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = cl.duoc.mastermartini.ui.components.propiedadesDialogoAdaptable()
    ) {
        Surface(
            modifier = cl.duoc.mastermartini.ui.components.anchoDialogoAdaptable(
                Modifier.fillMaxWidth()
            ).heightIn(max = alturaDisponible * 0.88f),
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioAmpliado),
            color = CremaMarfil
        ) {
            Column(
                modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        Icons.Default.Notifications,
                        contentDescription = null,
                        tint = VerdePino,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Centro de Novedades",
                            color = TextoPrincipal,
                            style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Master Martini Chile - Canal Oficial",
                            color = DoradoCaramelo,
                            style = androidx.compose.material3.MaterialTheme.typography.bodySmall
                        )
                    }
                }

                HorizontalDivider(color = BordeLino)


                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (novedades.isEmpty()) {
                        Text(
                            "No hay avisos en las categorías que tienes activadas.",
                            color = TextoSecundario
                        )
                    } else {
                        novedades.forEach { aviso ->
                            val expandida = aviso.id in expandidas
                            var tituloTruncado by remember(aviso.id, aviso.titulo) { mutableStateOf(false) }
                            var descripcionTruncada by remember(aviso.id, aviso.descripcion) { mutableStateOf(false) }
                            Card(
                                onClick = { onAbrir(aviso) },
                                modifier = Modifier.widthIn(max = 560.dp).fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioContenido),
                                border = BorderStroke(1.dp, BordeLino)
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            Icons.Default.Notifications,
                                            contentDescription = null,
                                            tint = VerdePino,
                                            modifier = Modifier.size(24.dp).alinearPrimeraLinea(EspaciadoLineasTexto.linea20, 24.dp)
                                        )
                                        Text(
                                            aviso.titulo,
                                            color = VerdePinoOscuro,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = EscalaTexto.etiqueta,
                                            lineHeight = EspaciadoLineasTexto.linea20,
                                            minLines = if (expandida) 1 else 2,
                                            maxLines = if (expandida) Int.MAX_VALUE else 2,
                                            overflow = TextOverflow.Ellipsis,
                                            onTextLayout = { resultado ->
                                                if (!expandida) tituloTruncado = resultado.hasVisualOverflow
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                        IconButton(
                                            onClick = { onEliminar(aviso.id) },
                                            modifier = Modifier.size(36.dp)
                                        ) {
                                            Icon(Icons.Default.DeleteOutline,
                                                contentDescription = "Eliminar: ${aviso.titulo}", tint = colorEliminar)
                                        }
                                    }
                                    Text(
                                        aviso.descripcion,
                                        color = TextoPrincipal,
                                        fontSize = EscalaTexto.detalle,
                                        lineHeight = EspaciadoLineasTexto.linea17,
                                        minLines = if (expandida) 1 else 2,
                                        maxLines = if (expandida) Int.MAX_VALUE else 2,
                                        overflow = TextOverflow.Ellipsis,
                                        onTextLayout = { resultado ->
                                            if (!expandida) descripcionTruncada = resultado.hasVisualOverflow
                                        }
                                    )
                                    Row(modifier = Modifier.fillMaxWidth().heightIn(min = 24.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically) {
                                        if (expandida || tituloTruncado || descripcionTruncada) {
                                            Text(if (expandida) "Ver menos" else "Ver más", color = VerdePino,
                                                fontWeight = FontWeight.SemiBold, fontSize = EscalaTexto.detalle,
                                                modifier = Modifier.clickable {
                                                    expandidas = if (expandida) expandidas - aviso.id else expandidas + aviso.id
                                                }.padding(vertical = 4.dp))
                                        }
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(tiempoRelativoNotificacion(aviso.fecha), color = TextoSecundario,
                                            fontSize = EscalaTexto.pequeno, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            }
                        }
                    }
                }

                if (novedades.isNotEmpty()) {
                    Button(
                        onClick = onEliminarTodas,
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                        colors = ButtonDefaults.buttonColors(containerColor = colorEliminar),
                        shape = RoundedCornerShape(Dimensiones.radioBoton)
                    ) {
                        Text("Eliminar todas", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                    colors = ButtonDefaults.buttonColors(containerColor = VerdePino),
                    shape = RoundedCornerShape(Dimensiones.radioBoton)
                ) {
                    Text("Entendido", color = Color.White)
                }
            }
        }
    }
}
