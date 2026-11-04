package cl.duoc.mastermartini.presentation.home

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.R
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.presentation.recetas.AyudanteImagenReceta
import cl.duoc.mastermartini.ui.components.BotonFavorito
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.ReproductorVideo
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro


@Composable
fun TarjetaRecetaDestacada(
    receta: RecetaEntity?,
    onVerRecetaClick: (Int) -> Unit,
    esFavorita: Boolean = false,
    onCambiarFavorito: () -> Unit = {}
) {
    val recetaId = receta?.id ?: 1
    val imagenUrl = if (receta != null) {
        AyudanteImagenReceta.obtenerImagenReceta(receta)
    } else {
        AyudanteImagenReceta.URL_CROISSANT
    }
    val tituloReceta = receta?.titulo ?: "Croissant Hojaldre Francés"
    val descripcionReceta = if (receta == null || receta.titulo.contains("Croissant", ignoreCase = true)) {
        "Aprende el laminado perfecto con Margarina Máster y tiempos de fermentación profesional."
    } else {
        cl.duoc.mastermartini.presentation.recetas.DescripcionReceta.obtener(receta)
    }
    val contexto = LocalContext.current
    var reproduciendoEnTarjeta by rememberSaveable(recetaId) { mutableStateOf(false) }
    var portadaLista by remember(imagenUrl) { mutableStateOf(false) }
    val rutaVideo = receta?.videoUri.orEmpty()
    val videoReceta = if (rutaVideo.isBlank()) {
        Uri.parse("android.resource://${contexto.packageName}/${R.raw.video_ejemplo}")
    } else {
        Uri.parse(rutaVideo)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onVerRecetaClick(recetaId) },
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioTarjeta),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(208.dp)
            ) {
                if (reproduciendoEnTarjeta) {
                    ReproductorVideo(
                        videoReceta,
                        modifier = Modifier.fillMaxSize(),
                        controlesCentrados = false,
                        esFavoritoAlReproducir = esFavorita,
                        onFavoritoAlReproducir = onCambiarFavorito
                    )
                } else {
                    ImagenEnCarga(
                        model = imagenUrl,
                        contentDescription = tituloReceta,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        onCargaFinalizada = { portadaLista = true }
                    )
                    Box(
                        modifier = Modifier.fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.2f))
                    )
                }

                if (!reproduciendoEnTarjeta) Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                        .background(VerdePinoOscuro.copy(alpha = 0.9f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "RECETA DESTACADA DEL ATELIER",
                        fontSize = EscalaTexto.minimo,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = EscalaEspaciadoLetras.valor0_8
                    )
                }

                if (!reproduciendoEnTarjeta) {
                    BotonFavorito(
                        esFavorito = esFavorita,
                        onClick = onCambiarFavorito,
                        modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp)
                    )
                }

                if (!reproduciendoEnTarjeta && portadaLista) {
                    cl.duoc.mastermartini.ui.components.BotonReproducirVideo(
                        onClick = { reproduciendoEnTarjeta = true },
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = tituloReceta,
                    fontSize = EscalaTexto.cuerpo,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Gotham,
                    color = TextoPrincipal,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = descripcionReceta,
                    fontSize = EscalaTexto.detalle,
                    color = TextoSecundario,
                    lineHeight = EspaciadoLineasTexto.linea17,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = { onVerRecetaClick(recetaId) },
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                    shape = RoundedCornerShape(Dimensiones.radioBoton),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdePino,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 9.dp)
                ) {
                    Text(
                        text = "VER RECETA PASO A PASO",
                        fontSize = EscalaTexto.pequeno,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = EscalaEspaciadoLetras.valor0_6
                    )
                }
            }
        }
    }
}
