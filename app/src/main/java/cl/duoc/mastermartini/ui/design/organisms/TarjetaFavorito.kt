package cl.duoc.mastermartini.ui.design.organisms

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.BotonFavorito
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun TarjetaFavorito(
    titulo: String,
    etiqueta: String,
    descripcion: String,
    imagen: String?,
    accion: String,
    onAbrir: () -> Unit,
    onQuitar: () -> Unit,
    icono: ImageVector = Icons.Default.Place,
    modifier: Modifier = Modifier
) {
    val escalaFuente = LocalDensity.current.fontScale
    val tamanoImagen = (96f * escalaFuente.coerceAtMost(1.8f)).dp
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onAbrir),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        TarjetaConPie(
            contenido = {
                Column(modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, top = 12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(tamanoImagen).clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioFiltro))
                                .background(CremaCampo),
                            contentAlignment = Alignment.Center
                        ) {
                            if (imagen.isNullOrBlank()) {
                                Icon(icono, contentDescription = null,
                                    tint = VerdePino, modifier = Modifier.size(30.dp))
                            } else {
                                ImagenEnCarga(
                                    model = imagen,
                                    contentDescription = titulo,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Text(
                                text = etiqueta.uppercase(),
                                color = DoradoCaramelo,
                                fontSize = EscalaTexto.minimo,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = titulo,
                                color = TextoPrincipal,
                                fontSize = EscalaTexto.secundario,
                                lineHeight = EspaciadoLineasTexto.linea20,
                                fontWeight = FontWeight.Bold,
                                minLines = 2,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        BotonFavorito(esFavorito = true, onClick = onQuitar)
                    }
                    Text(
                        text = descripcion,
                        modifier = Modifier.padding(top = 12.dp, bottom = 10.dp),
                        color = TextoSecundario,
                        fontSize = EscalaTexto.detalle,
                        lineHeight = EspaciadoLineasTexto.linea20,
                        minLines = 2,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            },
            pie = {
                Text(
                    text = accion,
                    fontSize = EscalaTexto.detalle,
                    fontWeight = FontWeight.Bold,
                    color = VerdePino,
                    modifier = Modifier.fillMaxWidth().clickable(onClick = onAbrir).padding(start = 12.dp, end = 12.dp, bottom = 12.dp, top = 4.dp)
                )
                }
        )
    }
}
