package cl.duoc.mastermartini.ui.components

import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloseFullscreen
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector
import androidx.media3.datasource.HttpDataSource
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.delay

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
fun ReproductorVideo(
    uriVideo: Uri,
    modifier: Modifier = Modifier,
    controlesCentrados: Boolean = false,
    esFavoritoAlReproducir: Boolean = false,
    onFavoritoAlReproducir: (() -> Unit)? = null,
    onOtroVideoIniciado: (() -> Unit)? = null
) {
    val contexto = LocalContext.current
    val reproductor = remember(contexto, uriVideo) {
        val renderizadores = DefaultRenderersFactory(contexto)
            .setEnableDecoderFallback(true)
        if (Build.HARDWARE.contains("ranchu") || Build.HARDWARE.contains("goldfish") || Build.FINGERPRINT.startsWith("generic")) {
            renderizadores.setMediaCodecSelector { tipo, seguro, tunel ->
                val decodificadores = MediaCodecSelector.DEFAULT.getDecoderInfos(tipo, seguro, tunel)
                if (tipo.startsWith("video/")) {
                    decodificadores.sortedBy { decodificador ->
                        when {
                            decodificador.name.startsWith("c2.android.") || decodificador.name.startsWith("OMX.google.") -> 0
                            decodificador.softwareOnly && !decodificador.name.contains("goldfish") -> 1
                            else -> 2
                        }
                    }
                } else {
                    decodificadores
                }
            }
        }
        ExoPlayer.Builder(contexto, renderizadores).build().apply {
            setMediaItem(MediaItem.fromUri(Uri.parse(cl.duoc.mastermartini.data.remote.ArchivoRemoto.publica(uriVideo.toString()))))
            playWhenReady = false
        }
    }
    val identificador = remember(reproductor) { System.identityHashCode(reproductor) }
    val vistas = remember(reproductor) { arrayOfNulls<PlayerView>(1) }
    var pantallaCompleta by rememberSaveable(uriVideo.toString()) { mutableStateOf(false) }
    var controlesVisibles by remember { mutableStateOf(true) }
    var posicionActual by remember(reproductor) { mutableIntStateOf(0) }
    var duracion by remember(reproductor) { mutableIntStateOf(0) }
    var desplazandoBarra by remember { mutableStateOf(false) }
    var preparando by remember(reproductor) { mutableStateOf(true) }
    var mensajeError by remember(reproductor) { mutableStateOf<String?>(null) }
    var reproduciendo by remember(reproductor) { mutableStateOf(false) }

    DisposableEffect(reproductor) {
        val observador = object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                preparando = playbackState == Player.STATE_IDLE || playbackState == Player.STATE_BUFFERING
                if (playbackState == Player.STATE_ENDED) {
                    reproduciendo = false
                    controlesVisibles = true
                }
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                reproduciendo = isPlaying
            }

            override fun onPlayerError(errorReproduccion: PlaybackException) {
                val causaHttp = errorReproduccion.cause as? HttpDataSource.InvalidResponseCodeException
                val estadoHttp = causaHttp?.responseCode
                Log.e("MasterMartiniVideo", "${errorReproduccion.errorCodeName}; HTTP ${estadoHttp ?: "sin estado"}; causa ${errorReproduccion.cause?.javaClass?.simpleName}")
                mensajeError = mensajeErrorVideo(errorReproduccion.errorCode, estadoHttp)
                preparando = false
                reproduciendo = false
            }
        }
        reproductor.addListener(observador)
        reproductor.prepare()
        onDispose {
            reproductor.removeListener(observador)
            reproductor.release()
            if (CoordinadorReproduccionVideo.identificador == identificador) CoordinadorReproduccionVideo.identificador = 0
        }
    }


    LaunchedEffect(CoordinadorReproduccionVideo.identificador) {
        if (CoordinadorReproduccionVideo.identificador != identificador && CoordinadorReproduccionVideo.identificador != 0) {
            reproductor.pause()
            reproductor.seekTo(0)
            onOtroVideoIniciado?.invoke()
        }
    }

    LaunchedEffect(reproductor) {
        CoordinadorReproduccionVideo.identificador = identificador
        reproductor.play()
        while (true) {
            if (!desplazandoBarra) posicionActual = reproductor.currentPosition.toInt().coerceAtLeast(0)
            val duracionReproductor = maxOf(reproductor.duration, reproductor.contentDuration)
            if (duracionReproductor > 0) duracion = duracionReproductor.toInt()
            delay(250)
        }
    }

    LaunchedEffect(controlesVisibles, reproduciendo, desplazandoBarra, preparando) {
        if (controlesVisibles && reproduciendo && !desplazandoBarra && !preparando) {
            delay(3200)
            controlesVisibles = false
        }
    }

    val abrirOCerrarPantallaCompleta: () -> Unit = { pantallaCompleta = !pantallaCompleta }

    val contenidoVideo: @Composable (Modifier) -> Unit = { modificador ->
        Box(modifier = modificador.background(Color.Black), contentAlignment = Alignment.Center) {
            AndroidView(
                factory = { androidContext ->
                    PlayerView(androidContext).apply {
                        useController = false
                        resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
                        PlayerView.switchTargetView(reproductor, vistas[0], this)
                        vistas[0] = this
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
            if (preparando && mensajeError == null) {
                CircularProgressIndicator(modifier = Modifier.size(36.dp), color = VerdePino)
            }
            Box(modifier = Modifier.fillMaxSize().clickable { controlesVisibles = !controlesVisibles })
            if (controlesVisibles && controlesCentrados && !reproduciendo && !preparando && mensajeError == null) {
                IconButton(onClick = {
                    CoordinadorReproduccionVideo.identificador = identificador
                    reproductor.play()
                }, modifier = Modifier.align(Alignment.Center).size(56.dp)) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Reproducir video", tint = Color.White)
                }
            }
            if (controlesVisibles && !preparando && mensajeError == null) {
                Column(
                    modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.75f))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(formatoTiempoVideo(posicionActual), color = Color.White, fontSize = EscalaTexto.pequeno)
                        Slider(
                            value = posicionActual.toFloat().coerceIn(0f, duracion.coerceAtLeast(1).toFloat()),
                            onValueChange = {
                                desplazandoBarra = true
                                posicionActual = it.toInt()
                            },
                            onValueChangeFinished = {
                                if (duracion > 0) {
                                    reproductor.seekTo(posicionActual.toLong().coerceIn(0L, duracion.toLong()))
                                }
                                desplazandoBarra = false
                            },
                            valueRange = 0f..duracion.coerceAtLeast(1).toFloat(),
                            enabled = duracion > 0,
                            modifier = Modifier.weight(1f),
                            colors = SliderDefaults.colors(
                                thumbColor = Color.White,
                                activeTrackColor = Color.White,
                                inactiveTrackColor = Color.White.copy(alpha = 0.42f)
                            )
                        )
                        Text(if (duracion > 0) formatoTiempoVideo(duracion) else "--:--",
                            color = Color.White, fontSize = EscalaTexto.pequeno)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { reproductor.seekTo((reproductor.currentPosition - 10000).coerceAtLeast(0)) }) {
                            Icon(Icons.Default.FastRewind, "Retroceder diez segundos", tint = Color.White)
                        }
                        IconButton(onClick = {
                            if (reproductor.isPlaying) reproductor.pause() else {
                                CoordinadorReproduccionVideo.identificador = identificador
                                reproductor.play()
                            }
                        }) {
                            Icon(if (reproduciendo) Icons.Default.Pause else Icons.Default.PlayArrow,
                                if (reproduciendo) "Pausar" else "Reproducir", tint = Color.White)
                        }
                        IconButton(onClick = { reproductor.seekTo((reproductor.currentPosition + 10000).coerceAtMost(duracion.toLong())) }) {
                            Icon(Icons.Default.FastForward, "Avanzar diez segundos", tint = Color.White)
                        }
                    }
                }
            }
            if (mensajeError != null) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(mensajeError.orEmpty(), color = Color.White)
                    cl.duoc.mastermartini.ui.design.atoms.BotonAccion("Reintentar", onClick = {
                        mensajeError = null
                        preparando = true
                        reproductor.prepare()
                        CoordinadorReproduccionVideo.identificador = identificador
                        reproductor.play()
                    })
                }
            }
            if (onFavoritoAlReproducir != null) {
                BotonFavorito(
                    esFavorito = esFavoritoAlReproducir,
                    onClick = onFavoritoAlReproducir,
                    modifier = Modifier.align(Alignment.TopStart).padding(12.dp)
                )
            }
            IconButton(
                onClick = abrirOCerrarPantallaCompleta,
                modifier = Modifier.align(Alignment.TopEnd).padding(12.dp)
            ) {
                Icon(if (pantallaCompleta) Icons.Default.CloseFullscreen else Icons.Default.Fullscreen,
                    if (pantallaCompleta) "Salir de pantalla completa" else "Pantalla completa", tint = Color.White)
            }
        }
    }

    if (pantallaCompleta) {
        Dialog(
            onDismissRequest = abrirOCerrarPantallaCompleta,
            properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
        ) {
            contenidoVideo(Modifier.fillMaxSize().navigationBarsPadding().statusBarsPadding())
        }
    } else {
        contenidoVideo(modifier)
    }
}

private fun formatoTiempoVideo(milisegundos: Int): String {
    val segundosTotales = (milisegundos / 1000).coerceAtLeast(0)
    val minutos = segundosTotales / 60
    val segundos = segundosTotales % 60
    return "$minutos:${segundos.toString().padStart(2, '0')}"
}
