package cl.duoc.mastermartini.ui.components

import android.graphics.Bitmap
import android.util.Log
import cl.duoc.mastermartini.data.remote.ArchivoRemoto
import android.os.Build
import androidx.compose.ui.res.painterResource
import cl.duoc.mastermartini.R
import android.media.MediaMetadataRetriever
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


@Composable
fun VideoThumbnail(
    uriVideo: Uri,
    imagenUri: String,
    modifier: Modifier = Modifier,
    onPortadaLista: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val esVideoEjemplo = uriVideo.path == "/api/v1/archivos/video-ejemplo"
    if (esVideoEjemplo && imagenUri.isBlank()) {
        LaunchedEffect(uriVideo) { onPortadaLista?.invoke() }
        Image(
            painter = painterResource(R.drawable.video_ejemplo_portada),
            contentDescription = "Portada del video de Master Martini",
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
        return
    }
    val miniatura by produceState<Pair<Boolean, Bitmap?>>(false to null, uriVideo.toString(), imagenUri) {
        if (imagenUri.isBlank()) {
            val fotograma = withContext(Dispatchers.IO) {
                val extractor = MediaMetadataRetriever()
                try {
                    val direccion = ArchivoRemoto.publica(uriVideo.toString())
                    if (direccion.startsWith("http://") || direccion.startsWith("https://")) {
                        extractor.setDataSource(direccion, emptyMap())
                    } else {
                        extractor.setDataSource(context, Uri.parse(direccion))
                    }
                    val duracionMs = extractor.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L
                    val segundo = (duracionMs / 3).coerceIn(1_000L, 60_000L)
                    val tiempoMicrosegundos = segundo * 1000L
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
                        extractor.getScaledFrameAtTime(
                            tiempoMicrosegundos, MediaMetadataRetriever.OPTION_CLOSEST_SYNC, 640, 360
                        ) ?: extractor.getScaledFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST_SYNC, 640, 360)
                    } else {
                        val original = extractor.getFrameAtTime(tiempoMicrosegundos, MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
                            ?: extractor.getFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
                        original?.let { bitmap ->
                            val resultado = Bitmap.createScaledBitmap(bitmap, 640, 360, true)
                            if (resultado !== bitmap) bitmap.recycle()
                            resultado
                        }
                    }
                } catch (error: Exception) {
                    Log.w("MasterMartiniVideo", "No se pudo obtener la portada: ${error.javaClass.simpleName}")
                    null
                } finally {
                    extractor.release()
                }
            }
            value = true to fotograma
        } else {
            value = true to null
        }
    }
    when {
        imagenUri.isNotBlank() -> ImagenEnCarga(
            model = imagenUri,
            contentDescription = "Portada del video",
            contentScale = ContentScale.Crop,
            modifier = modifier,
            onCargaFinalizada = onPortadaLista
        )
        miniatura.second != null -> {
            LaunchedEffect(uriVideo, miniatura.first) { onPortadaLista?.invoke() }
            Image(
                bitmap = miniatura.second!!.asImageBitmap(),
                contentDescription = "Fotograma previo del video",
                contentScale = ContentScale.Crop,
                modifier = modifier
            )
        }
        else -> Box(
            modifier = modifier.background(cl.duoc.mastermartini.ui.theme.CremaCampo),
            contentAlignment = Alignment.Center
        ) {
            if (!miniatura.first) {
                CircularProgressIndicator(color = VerdePino, modifier = Modifier.size(34.dp))
            } else {
                LaunchedEffect(uriVideo) { onPortadaLista?.invoke() }
                Icon(Icons.Outlined.VideoLibrary, contentDescription = "Video disponible",
                    tint = VerdePino, modifier = Modifier.size(40.dp))
            }
        }
    }
}

@Composable
fun VideoConVistaPrevia(
    uriVideo: Uri,
    imagenUri: String = "",
    modifier: Modifier = Modifier,
    esFavorito: Boolean = false,
    onFavorito: (() -> Unit)? = null
) {
    var iniciado by rememberSaveable(uriVideo.toString()) { mutableStateOf(false) }
    var portadaLista by androidx.compose.runtime.remember(uriVideo, imagenUri) { mutableStateOf(false) }
    if (iniciado) {
        ReproductorVideo(
            uriVideo = uriVideo,
            modifier = modifier,
            esFavoritoAlReproducir = esFavorito,
            onFavoritoAlReproducir = onFavorito,
            onOtroVideoIniciado = { iniciado = false }
        )
    } else {
        Box(
            modifier = modifier.clickable(enabled = portadaLista) { iniciado = true },
            contentAlignment = Alignment.Center
        ) {
            VideoThumbnail(uriVideo, imagenUri, Modifier.fillMaxSize(), onPortadaLista = { portadaLista = true })
            if (portadaLista) {
                BotonReproducirVideo(onClick = { iniciado = true })
            }
        }
    }
}
