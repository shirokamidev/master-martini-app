package cl.duoc.mastermartini.presentation.contenido

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.ui.design.atoms.TituloSeccion
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.design.molecules.LineaTextoIcono
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CheapPineSans
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun DetalleContenidoScreen(contenidoId: Int, onVolver: () -> Unit) {
    val context = LocalContext.current
    val viewModel: ContenidoTecnicoViewModel = viewModel(factory = ContenidoTecnicoViewModelFactory(context.applicationContext))
    val contenido by remember(contenidoId) { viewModel.detalle(contenidoId) }.collectAsState(initial = null)
    var reproduciendo by remember(contenidoId) { mutableStateOf(false) }
    val sesion: cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel = viewModel(
        factory = cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory(context.applicationContext)
    )
    val usuario by sesion.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuario?.id ?: 0
    val valoracionesContenido by sesion.valoracionesContenido.collectAsState(initial = emptyList())
    val videosFavoritos by sesion.idsVideosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val cursosFavoritos by sesion.idsCursosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val actual = contenido ?: return
    val esCurso = actual.tipo == "CURSO"
    val favoritosActuales = if (esCurso) cursosFavoritos else videosFavoritos
    val cambiarFavorito: () -> Unit = {
        if (esCurso) {
            sesion.cambiarFavoritoCurso(usuarioId, actual.id, favoritosActuales.contains(actual.id))
        } else {
            sesion.cambiarFavoritoVideo(usuarioId, actual.id, favoritosActuales.contains(actual.id))
        }
    }
    val compartir: () -> Unit = {
        cl.duoc.mastermartini.ui.utils.CompartirMasterMartini.abrir(
            context,
            "${if (esCurso) "Curso" else "Video"}: ${actual.titulo}",
            cl.duoc.mastermartini.ui.utils.CompartirMasterMartini.contenido(actual)
        )
    }
    if (esCurso) {
        cl.duoc.mastermartini.presentation.cursos.ModulosCurso(
            curso = actual,
            usuarioId = usuarioId,
            viewModel = viewModel,
            barraSuperior = {
                BarraDetalleContenido(
                    titulo = "Curso técnico",
                    onVolver = onVolver,
                    onCompartir = compartir,
                    esFavorito = favoritosActuales.contains(actual.id),
                    onFavorito = cambiarFavorito
                )
            },
            esFavorito = favoritosActuales.contains(actual.id),
            onFavorito = cambiarFavorito,
            contenidoValoracion = {
                cl.duoc.mastermartini.ui.components.ValoracionContenido(
                    tipo = "CURSO",
                    contenidoId = actual.id,
                    usuarioId = usuarioId,
                    valoraciones = valoracionesContenido,
                    onGuardar = { puntuacion ->
                        sesion.guardarValoracionContenido("CURSO", actual.id, usuarioId, puntuacion)
                    },
                    onEliminar = { sesion.quitarValoracionContenido("CURSO", actual.id, usuarioId) }
                )
            }
        )
        return
    }
    val video = if (actual.videoUri.isBlank()) {
        Uri.parse("${cl.duoc.mastermartini.BuildConfig.MARTINI_API_URL.trimEnd('/')}/api/v1/archivos/video-ejemplo")
    } else {
        Uri.parse(actual.videoUri)
    }

    Column(modifier = Modifier.fillMaxSize().background(CremaMarfil)) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(Dimensiones.margenPantalla),
            verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
        ) {
        BarraDetalleContenido(
            titulo = "Video técnico",
            onVolver = onVolver,
            onCompartir = compartir,
            esFavorito = favoritosActuales.contains(actual.id),
            onFavorito = cambiarFavorito
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
            border = BorderStroke(1.dp, BordeLino)
        ) {
            cl.duoc.mastermartini.ui.components.VideoConVistaPrevia(
                uriVideo = video,
                imagenUri = actual.imagenUri,
                modifier = Modifier.fillMaxWidth().height(270.dp),
                esFavorito = favoritosActuales.contains(actual.id),
                onFavorito = cambiarFavorito
            )
        }
        Text(
            text = actual.titulo.uppercase(),
            fontFamily = CheapPineSans,
            color = VerdePino,
            fontSize = EscalaTexto.encabezado,
            lineHeight = EspaciadoLineasTexto.linea34
        )
        Text(actual.categoria.uppercase(), color = DoradoCaramelo, fontWeight = FontWeight.Bold)
        val nivel = when (actual.dificultad.trim().lowercase()) {
            "básica", "basica" -> "básico"
            "intermedia" -> "intermedio"
            "avanzada" -> "avanzado"
            else -> actual.dificultad.lowercase()
        }
        LineaTextoIcono(Icons.Default.Schedule, "${actual.duracionMinutos} minutos, nivel $nivel")
        cl.duoc.mastermartini.ui.components.ValoracionContenido(
            tipo = "VIDEO",
            contenidoId = actual.id,
            usuarioId = usuarioId,
            valoraciones = valoracionesContenido,
            onGuardar = { reaccion ->
                sesion.guardarValoracionContenido("VIDEO", actual.id, usuarioId, reaccion)
            },
            onEliminar = { sesion.quitarValoracionContenido("VIDEO", actual.id, usuarioId) }
        )
        Text(actual.descripcion)
        if (actual.contenidoDetallado.isNotBlank()) {
            TituloSeccion("Contenido de la sesión")
            actual.contenidoDetallado.split("\n\n").filter { it.isNotBlank() }.forEach { parrafo ->
                Text(parrafo.trim())
            }
        }

        }
    }
}

@Composable
private fun BarraDetalleContenido(
    titulo: String,
    onVolver: () -> Unit,
    onCompartir: () -> Unit,
    esFavorito: Boolean,
    onFavorito: () -> Unit
) {
    cl.duoc.mastermartini.ui.components.EncabezadoDetalle(
        titulo = titulo,
        onVolver = onVolver,
        onCompartir = onCompartir,
        esFavorito = esFavorito,
        onFavorito = onFavorito
    )
}
