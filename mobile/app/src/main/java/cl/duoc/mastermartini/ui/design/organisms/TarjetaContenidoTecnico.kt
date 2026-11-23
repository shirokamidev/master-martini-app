package cl.duoc.mastermartini.ui.design.organisms

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.ui.components.BotonFavorito
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.VideoThumbnail
import cl.duoc.mastermartini.ui.components.ReproductorVideo
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.design.molecules.LineaTextoIcono
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
fun TarjetaContenidoTecnico(
    contenido: ContenidoTecnicoEntity,
    onAbrir: () -> Unit,
    esFavorito: Boolean = false,
    onFavorito: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var reproducirEnTarjeta by rememberSaveable(contenido.id) { mutableStateOf(false) }
    var portadaLista by remember(contenido.id, contenido.imagenUri, contenido.videoUri) { mutableStateOf(false) }
    val contexto = LocalContext.current
    var lineasTitulo by remember(contenido.id) { mutableIntStateOf(1) }
    val lineasDescripcion = if (lineasTitulo > 1) 1 else 2
    val alturaImagen = cl.duoc.mastermartini.ui.utils.responsiveCardImageHeight(160.dp, 170.dp, 185.dp)
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onAbrir),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        shape = RoundedCornerShape(Dimensiones.radioTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        TarjetaConPie(
            contenido = {
                Column(verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)) {
                    Box(modifier = Modifier.fillMaxWidth().height(alturaImagen)) {
                        if (contenido.tipo == "VIDEO" && reproducirEnTarjeta) {
                            val uriVideo = if (contenido.videoUri.isBlank()) {
                                Uri.parse("${cl.duoc.mastermartini.BuildConfig.MARTINI_API_URL.trimEnd('/')}/api/v1/archivos/video-ejemplo")
                            } else {
                                Uri.parse(contenido.videoUri)
                            }
                            ReproductorVideo(
                                uriVideo,
                                modifier = Modifier.fillMaxWidth().height(alturaImagen),
                                esFavoritoAlReproducir = esFavorito,
                                onFavoritoAlReproducir = onFavorito,
                                onOtroVideoIniciado = { reproducirEnTarjeta = false }
                            )
                        } else {
                            if (contenido.tipo == "VIDEO") {
                                val uri = if (contenido.videoUri.isBlank()) {
                                    Uri.parse("${cl.duoc.mastermartini.BuildConfig.MARTINI_API_URL.trimEnd('/')}/api/v1/archivos/video-ejemplo")
                                } else {
                                    Uri.parse(contenido.videoUri)
                                }
                                VideoThumbnail(
                                    uri, contenido.imagenUri,
                                    modifier = Modifier.fillMaxWidth().height(alturaImagen),
                                    onPortadaLista = { portadaLista = true }
                                )
                            } else {
                                ImagenEnCarga(
                                    model = contenido.imagenUri,
                                    contentDescription = "Imagen de ${contenido.titulo}",
                                    modifier = Modifier.fillMaxWidth().height(alturaImagen),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                        if (contenido.tipo == "VIDEO" && !reproducirEnTarjeta && portadaLista) {
                            cl.duoc.mastermartini.ui.components.BotonReproducirVideo(
                                onClick = { reproducirEnTarjeta = true },
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                        if (onFavorito != null && !(contenido.tipo == "VIDEO" && reproducirEnTarjeta)) {
                            BotonFavorito(
                                esFavorito = esFavorito,
                                onClick = onFavorito,
                                modifier = Modifier.align(Alignment.BottomEnd).padding(10.dp)
                            )
                        }
                    }
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(contenido.categoria.uppercase(), color = DoradoCaramelo,
                                fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f),
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Text(contenido.titulo, color = TextoPrincipal, fontWeight = FontWeight.Bold,
                            lineHeight = EspaciadoLineasTexto.linea22, maxLines = 2, overflow = TextOverflow.Ellipsis,
                            onTextLayout = { resultado -> lineasTitulo = resultado.lineCount })
                        Text(contenido.descripcion, minLines = lineasDescripcion,
                            maxLines = lineasDescripcion, lineHeight = EspaciadoLineasTexto.linea22,
                            overflow = TextOverflow.Ellipsis, color = TextoSecundario)
                    }
                }
            },
            pie = {
                Column(modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 14.dp, bottom = 14.dp)) {
                    LineaTextoIcono(Icons.Default.AccessTime, "${contenido.duracionMinutos} minutos · ${contenido.dificultad}")
            }
                }
        )
    }
}
