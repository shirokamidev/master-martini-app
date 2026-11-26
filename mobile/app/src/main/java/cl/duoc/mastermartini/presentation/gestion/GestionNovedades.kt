package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.key
import androidx.compose.ui.platform.LocalContext
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow
import cl.duoc.mastermartini.ui.components.OpcionSeleccion
import cl.duoc.mastermartini.ui.components.SelectorLista
import cl.duoc.mastermartini.ui.components.recordarInteresesDisponibles
import cl.duoc.mastermartini.ui.design.atoms.CampoEntradaTexto


@Composable
internal fun GestionNovedades(datos: DatosGestion, viewModel: GestionViewModel) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var interes by remember { mutableStateOf("Todos") }
    var destino by remember { mutableStateOf("home") }
    var seleccionarInteres by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    val confirmacion = LocalConfirmacionEliminacionGestion.current
    var tituloPublicado by remember { mutableStateOf("") }
    val mensaje by viewModel.mensaje.collectAsState()
    LaunchedEffect(mensaje) {
        if (tituloPublicado.isNotBlank() && mensaje.startsWith("Novedad publicada para")) {
            avisoGuardado?.mostrar("Novedad publicada correctamente.", null)
            titulo = ""
            descripcion = ""
        }
    }
    val errores by viewModel.erroresCampos.collectAsState()
    val interesesDisponibles = recordarInteresesDisponibles()
    val contexto = LocalContext.current.applicationContext
    val notificacionesDao = remember(contexto) { BaseDatosAplicacion.obtener(contexto).notificacionDao() }
    val avisos by remember(notificacionesDao) { notificacionesDao.observarComunicados() }
        .collectAsState(initial = emptyList())
    val nuevaPublicacion = avisos.firstOrNull { it.titulo == tituloPublicado }
    SideEffect {
        if (nuevaPublicacion != null && avisoGuardado?.tipo == TipoAvisoGestion.ALTA &&
            avisoGuardado.mensaje.isNotBlank()) {
            avisoGuardado.asociarAlta("aviso:${nuevaPublicacion.id}")
        }
    }
    if (seleccionarInteres) {
        SelectorLista(
            titulo = "Tema de interés",
            opciones = (listOf("Todos") + interesesDisponibles).distinct(),
            onSeleccionar = { interes = it; seleccionarInteres = false },
            onVolver = { seleccionarInteres = false }
        )
    }
    TituloGestion("Comunicar novedades")
    Text("Comparte comunicados del Atelier con las personas que siguen tus novedades.",
        color = cl.duoc.mastermartini.ui.theme.TextoSecundario,
        style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
    PanelGestion {
        SelectorCategoriasGestion("Tema de interés (opcional)", interes, obligatorio = false) {
            seleccionarInteres = true
        }
        Text("Al tocar la notificación, abrir")
        val destinos = listOf(
            "Inicio" to "home", "Productos" to "catalogo", "Recetas" to "recetas",
            "Cursos" to "cursos", "Videos" to "videos", "Puntos de venta" to "donde_comprar"
        )
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            destinos.forEach { (nombre, ruta) ->
                OpcionSeleccion(selected = destino == ruta, onClick = { destino = ruta }, label = { Text(nombre) })
            }
        }
        CampoEntradaTexto(
            "Título de la novedad *", titulo,
            { titulo = it; viewModel.limpiarErrorCampo("titulo") }, 70, errores["titulo"]
        )
        CampoEntradaTexto(
            "Mensaje para los usuarios *", descripcion,
            { descripcion = it; viewModel.limpiarErrorCampo("descripcion") },
            300, errores["descripcion"], lineas = 3
        )
        AvisoEliminacionGestion()
        BotonGestion("Publicar novedad") {
            if (titulo.trim().length in 5..70 && descripcion.trim().length in 10..300) {
                tituloPublicado = titulo.trim()
            }
            viewModel.publicarNovedad(datos.cuenta, titulo, descripcion, datos.usuarios, interes, destino)

        }
    }
    TituloGestion("Novedades publicadas")
    Text("Revisa los comunicados publicados y selecciona los que deseas administrar.",
        color = cl.duoc.mastermartini.ui.theme.TextoSecundario,
        style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
    InstruccionSeleccionGestion("Toca una o varias publicaciones para seleccionarlas y eliminarlas desde los botones inferiores.")
    if (avisos.isEmpty()) {
        Text("Aún no hay novedades publicadas.")
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            avisos.forEach { aviso ->
                key(aviso.id) {
                    var expandida by remember(aviso.id) { mutableStateOf(false) }
                    var truncada by remember(aviso.id, aviso.descripcion) { mutableStateOf(false) }
                    var tituloTruncado by remember(aviso.id, aviso.titulo) { mutableStateOf(false) }
                    TarjetaSeleccionableGestion(
                        clave = "aviso:${aviso.id}",
                        titulo = aviso.titulo,
                        onEditar = null,
                        onEliminar = {
                            scope.lanzarOperacionGestion(
                                TipoOperacionGestion.ELIMINAR,
                                alError = { error -> android.widget.Toast.makeText(contexto, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo ocultar la publicación."), android.widget.Toast.LENGTH_LONG).show() }
                            ) {
                                try {
                                    cl.duoc.mastermartini.data.repository.ComunicacionesRemotas(BaseDatosAplicacion.obtener(contexto), context = contexto).ocultarPublicacion(aviso.titulo, aviso.descripcion)
                                    scope.launch { confirmacion?.mostrarAviso("Eliminado correctamente") }
                                } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                    throw cancelacion
                                } catch (error: Exception) {
                                    android.widget.Toast.makeText(contexto, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo ocultar la publicación."), android.widget.Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    ) {
                        PanelGestion {
                            EncabezadoRegistroGestion(
                                title = aviso.titulo,
                                recordKey = "aviso:${aviso.id}",
                                category = "Comunicado de Marketing",
                                expandedTitle = expandida,
                                reserveTwoTitleLines = false,
                                onTitleOverflow = { tituloTruncado = it },
                                onEliminar = null
                            )
                            Text(
                                text = aviso.descripcion.trimEnd(),
                                color = cl.duoc.mastermartini.ui.theme.TextoPrincipal,
                                fontSize = EscalaTexto.detalle,
                                lineHeight = cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto.linea20,
                                maxLines = if (expandida) Int.MAX_VALUE else 2,
                                overflow = TextOverflow.Ellipsis,
                                onTextLayout = { resultado ->
                                    if (!expandida) truncada = resultado.hasVisualOverflow
                                }
                            )
                            if (expandida || truncada || tituloTruncado) {
                                Text(
                                    text = if (expandida) "Ver menos" else "Ver más",
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = EscalaTexto.pequeno,
                                    color = VerdePino,
                                    modifier = Modifier.clickable { expandida = !expandida }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

}
