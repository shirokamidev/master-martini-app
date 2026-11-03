package cl.duoc.mastermartini.presentation.gestion

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.presentation.contenido.ContenidoTecnicoViewModel
import cl.duoc.mastermartini.ui.design.atoms.CampoEntradaTexto
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones


@Composable
internal fun GestionModulos(
    cursoId: Int,
    usuario: UsuarioEntity,
    viewModel: ContenidoTecnicoViewModel,
    onVolver: () -> Unit
) {
    val confirmacionQuitar = LocalConfirmacionEliminacionGestion.current
    val context = LocalContext.current
    val mensaje by viewModel.mensaje.collectAsState()
    val modulos by remember(cursoId) { viewModel.modulos(cursoId) }.collectAsState(initial = emptyList())
    var seleccionadoId by rememberSaveable(cursoId) { mutableStateOf<Int?>(null) }
    var seleccionado by remember(cursoId) { mutableStateOf<ModuloCursoEntity?>(null) }
    LaunchedEffect(seleccionado?.id) { if (seleccionado != null) seleccionadoId = seleccionado?.id }
    LaunchedEffect(modulos, seleccionadoId) {
        if (seleccionado == null && seleccionadoId != null) {
            seleccionado = modulos.firstOrNull { it.id == seleccionadoId }
        }
    }
    var titulo by rememberSaveable(seleccionadoId) { mutableStateOf(seleccionado?.titulo.orEmpty()) }
    var descripcion by rememberSaveable(seleccionadoId) { mutableStateOf(seleccionado?.descripcion.orEmpty()) }
    var video by rememberSaveable(seleccionadoId) { mutableStateOf(seleccionado?.videoUri.orEmpty()) }
    var videoQuitado by rememberSaveable(seleccionado) { mutableStateOf(false) }
    var imagen by rememberSaveable(seleccionadoId) { mutableStateOf(seleccionado?.imagenUri.orEmpty()) }
    var intentoGuardar by rememberSaveable(seleccionado) { mutableStateOf(false) }
    var cantidadAntesAgregar by rememberSaveable(cursoId) { mutableStateOf(-1) }
    val aviso = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje, modulos.size) {
        if (seleccionado != null && (mensaje == "Módulo actualizado." || mensaje == MENSAJE_SIN_CAMBIOS)) {
            aviso?.mostrar(mensaje, "modulo:${seleccionado?.id}")
            seleccionado = null
            seleccionadoId = null
        } else if (mensaje == "Módulo agregado. Puedes editar su contenido." &&
            cantidadAntesAgregar >= 0 && modulos.size > cantidadAntesAgregar) {
            if (aviso?.mensaje != mensaje) aviso?.mostrar(mensaje, null)
            modulos.maxByOrNull { it.orden }?.let { aviso?.asociarAlta("modulo:${it.id}") }
            cantidadAntesAgregar = -1
        } else if (mensaje == "Módulo eliminado." || mensaje == "Último módulo eliminado.") {
            aviso?.confirmarEliminacion(mensaje)
            confirmacionQuitar?.mostrarAviso("Eliminado correctamente")
        } else if (mensaje.contains("no puedes eliminar", true) || mensaje.contains("no se puede eliminar", true)) {
            confirmacionQuitar?.mostrarAviso(mensaje)
        }
    }
    val galeriaImagen = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            catch (_: SecurityException) {}
            imagen = uri.toString()
        }
    }
    val galeriaVideo = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            catch (_: SecurityException) {}
            video = uri.toString()
            videoQuitado = false
        }
    }
    RegistrarCrearGestion("Crear", visible = seleccionado == null && modulos.size < 12) {
        cantidadAntesAgregar = modulos.size
        viewModel.agregarModulo(usuario, cursoId, modulos.size + 1)
    }
    TituloGestion(if (seleccionado == null) "Módulos del curso" else "Editar módulo")
    if (seleccionado != null) Text("Actualiza el contenido del módulo y guarda los cambios cuando termines.",
        color = cl.duoc.mastermartini.ui.theme.TextoSecundario,
        style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
    BotonVolverGestion(if (seleccionado == null) "Volver a los cursos" else "Volver a módulos",
        if (seleccionado == null) onVolver else ({ seleccionado = null; seleccionadoId = null }),
        hayCambios = seleccionado != null && (
            titulo != seleccionado?.titulo.orEmpty() || descripcion != seleccionado?.descripcion.orEmpty() ||
            imagen != seleccionado?.imagenUri.orEmpty() || video != seleccionado?.videoUri.orEmpty()))
    if (seleccionado == null) {
        Text("Este curso tiene ${modulos.size} módulos.",
            style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
        InstruccionSeleccionGestion("Toca uno o varios módulos para seleccionarlos. Puedes editar uno o borrar los seleccionados con los botones inferiores.")
        CuadriculaTarjetasGestion(modulos.sortedBy { it.orden },
            claveRegistro = { "modulo:${it.id}" }, tituloRegistro = { it.titulo },
            onEditar = { modulo: ModuloCursoEntity -> viewModel.limpiarMensaje(); seleccionado = modulo; seleccionadoId = modulo.id },
            onEliminar = if (modulos.size > 1) ({ modulo: ModuloCursoEntity -> viewModel.eliminarModulo(usuario, modulo) }) else null) { modulo ->
            PanelGestion {
                Text("Módulo ${modulo.orden}: ${modulo.titulo}", fontWeight = FontWeight.Bold)
                Text(modulo.descripcion)

            }
        }
        AvisoEliminacionGestion()
    } else {
        val actual = seleccionado ?: return
        PanelGestion {
            val tituloValido = titulo.trim().length in 5..80
            val descripcionValida = descripcion.trim().length in 10..1000
            CampoEntradaTexto(
                "Título del módulo *", titulo, { titulo = it }, 80,
                if (intentoGuardar && !tituloValido) "El título debe tener entre 5 y 80 caracteres." else null,
                valido = tituloValido
            )
            CampoEntradaTexto(
                "Descripción del módulo *", descripcion, { descripcion = it }, 1000,
                if (intentoGuardar && !descripcionValida) "La descripción debe tener entre 10 y 1000 caracteres." else null,
                lineas = 5,
                valido = descripcionValida
            )
            Text("Imagen del módulo (Opcional)")
            BotonSecundarioGestion(onClick = { galeriaImagen.launch(arrayOf("image/*")) }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)) {
                Text("Elegir imagen", color = androidx.compose.ui.graphics.Color.White)
            }
            if (imagen.isNotBlank()) {
                cl.duoc.mastermartini.ui.components.MediaPreviewImage(
                    uri = imagen,
                    descripcion = "Imagen del módulo",
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                )
                BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:imagen-modulo", "la imagen del módulo") { imagen = "" } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                    Text("Quitar imagen del módulo", color = androidx.compose.ui.graphics.Color.White)
                }
            }
            Text("Video del módulo (Opcional)")
            BotonSecundarioGestion(onClick = { galeriaVideo.launch(arrayOf("video/*")) }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)) {
                Text("Elegir video", color = androidx.compose.ui.graphics.Color.White)
            }
            val videoDisponible = if (video.isNotBlank()) video else if (seleccionado != null && !videoQuitado) {
                "android.resource://${context.packageName}/${cl.duoc.mastermartini.R.raw.video_ejemplo}"
            } else ""
            if (videoDisponible.isNotBlank()) {
                cl.duoc.mastermartini.ui.components.MediaPreviewVideo(
                    uri = videoDisponible,
                    descripcion = "Video del módulo",
                    modifier = Modifier.fillMaxWidth().height(160.dp)
                )
                BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:video-modulo", "el video del módulo") { video = ""; videoQuitado = true } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                    Text("Quitar video del módulo", color = androidx.compose.ui.graphics.Color.White)
                }
            }
            if (intentoGuardar && (!tituloValido || !descripcionValida)) {
                cl.duoc.mastermartini.ui.components.MensajeFormulario(
                    cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES, correcto = false
                )
            } else if (mensaje.isNotBlank() && mensaje != MENSAJE_SIN_CAMBIOS && !cl.duoc.mastermartini.ui.components.esMensajeCorrecto(mensaje)) {
                cl.duoc.mastermartini.ui.components.MensajeFormulario(
                    cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES,
                    correcto = false
                )
            }
            BotonGestion("Guardar módulo", mostrarMensaje = false) {
                intentoGuardar = true
                if (tituloValido && descripcionValida) {
                    viewModel.guardarModulo(usuario, actual, titulo, descripcion, video, imagen)
                }
            }
            if (modulos.size > 1) {
                BotonEliminarEdicionGestion(
                    clave = "modulo:${actual.id}", titulo = actual.titulo,
                    etiqueta = "Eliminar módulo",
                    alEliminar = { viewModel.eliminarModulo(usuario, actual) },
                    alSalir = { seleccionado = null; seleccionadoId = null }
                )
            }
            BotonCancelarGestion { seleccionado = null; seleccionadoId = null }
        }
    }
}
