package cl.duoc.mastermartini.presentation.gestion

import android.content.Intent
import cl.duoc.mastermartini.R
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.ui.components.OpcionSeleccion
import cl.duoc.mastermartini.ui.components.SelectorLista
import cl.duoc.mastermartini.ui.design.atoms.CampoEntradaTexto
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones


@Composable
internal fun FormularioContenidoTecnico(
    tipo: String,
    original: ContenidoTecnicoEntity?,
    errores: Map<String, String>,
    mensaje: String = "",
    categoriasDisponibles: List<String> = emptyList(),
    onVolver: () -> Unit,
    onCampoCambiado: (String) -> Unit,
    onGuardar: (String, String, String, String, String, String, String, String, String) -> Unit,
    onEliminar: (() -> Unit)? = null
) {
    val confirmacionQuitar = LocalConfirmacionEliminacionGestion.current
    val context = LocalContext.current
    var titulo by rememberSaveable(original) { mutableStateOf(original?.titulo ?: "") }
    var categoria by rememberSaveable(original) { mutableStateOf(original?.categoria ?: "") }
    var selectorCategoria by rememberSaveable { mutableStateOf(false) }
    var descripcion by rememberSaveable(original) { mutableStateOf(original?.descripcion ?: "") }
    var minutos by rememberSaveable(original) { mutableStateOf(original?.duracionMinutos?.toString() ?: "30") }
    var nivel by rememberSaveable(original) { mutableStateOf(original?.dificultad ?: "Básica") }
    var imagen by rememberSaveable(original) { mutableStateOf(original?.imagenUri ?: "") }
    var video by rememberSaveable(original) { mutableStateOf(original?.videoUri ?: "") }
    var videoQuitado by rememberSaveable(original) { mutableStateOf(false) }
    var contenidoDetallado by rememberSaveable(original) { mutableStateOf(original?.contenidoDetallado ?: "") }
    var cantidadModulos by rememberSaveable(original) { mutableStateOf("6") }
    val imagenGaleria = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: SecurityException) {
            }
            imagen = uri.toString()
        }
    }
    val videoGaleria = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: SecurityException) {
            }
            video = uri.toString()
            videoQuitado = false
        }
    }
    if (selectorCategoria) {
        SelectorLista(
            titulo = "Categoría del contenido",
            opciones = categoriasDisponibles,
            onSeleccionar = { categoria = it; onCampoCambiado("categoria"); selectorCategoria = false },
            oscurecerFondo = true,
            onVolver = { selectorCategoria = false }
        )
    }
    val hayCambios = titulo != original?.titulo.orEmpty() ||
        categoria != original?.categoria.orEmpty() ||
        descripcion != original?.descripcion.orEmpty() ||
        minutos != (original?.duracionMinutos?.toString() ?: "30") ||
        nivel != (original?.dificultad ?: "Básica") ||
        imagen != original?.imagenUri.orEmpty() || video != original?.videoUri.orEmpty() ||
        contenidoDetallado != original?.contenidoDetallado.orEmpty() ||
        (original == null && cantidadModulos != "6")
    BotonVolverGestion("Volver al listado", onVolver, hayCambios = hayCambios)
    PanelGestion {
        CampoEntradaTexto("Título *", titulo, { titulo = it; onCampoCambiado("titulo") }, 100, errores["titulo"], valido = titulo.trim().length in 5..100)
        SelectorCategoriasGestion("Categoría", categoria) { selectorCategoria = true }
        if (categoriasDisponibles.isEmpty()) Text("Crea una categoría desde «Ver categorías» antes de publicar.")
        if (errores["categoria"] != null) Text(errores["categoria"] ?: "", color = cl.duoc.mastermartini.ui.theme.ErrorRojo)
        CampoEntradaTexto("Descripción *", descripcion, { descripcion = it; onCampoCambiado("descripcion") }, 1000, errores["descripcion"], 4, valido = descripcion.trim().length in 20..1000)
        if (tipo == "VIDEO") {
            Text("Contenido de la sesión")
            CampoEntradaTexto(
                "Técnicas, materiales, pasos y recomendaciones (Opcional)",
                contenidoDetallado,
                { contenidoDetallado = it; onCampoCambiado("contenidoDetallado") },
                2500,
                errores["contenidoDetallado"],
                7
            )
        }
        if (tipo == "CURSO" && original == null) {
            CampoEntradaTexto("Cantidad inicial de módulos (1 a 12) *", cantidadModulos, { valor ->
                cantidadModulos = valor.filter { it.isDigit() }.take(2)
                onCampoCambiado("cantidadModulos")
            }, 2, errores["cantidadModulos"])
            Text("Después podrás agregar, editar o eliminar módulos individualmente.")
        }
        CampoEntradaTexto("Duración en minutos *", minutos, { valor ->
            minutos = valor.filter { it.isDigit() }.take(3)
            onCampoCambiado("minutos")
        }, 3, errores["minutos"], valido = minutos.toIntOrNull()?.let { it in 1..480 } == true)
        Text("Nivel de dificultad *")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("Básica", "Media", "Avanzada")) { opcion ->
                OpcionSeleccion(selected = nivel == opcion, onClick = { nivel = opcion }, label = { Text(opcion) })
            }
        }
        Text("Imagen del contenido (Opcional)")
        BotonSecundarioGestion(
            onClick = { imagenGaleria.launch(arrayOf("image/*")) },
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
        ) { Text("Elegir imagen", color = androidx.compose.ui.graphics.Color.White) }
        if (imagen.isNotBlank()) {
            cl.duoc.mastermartini.ui.components.MediaPreviewImage(
                uri = imagen,
                descripcion = "Imagen del contenido",
                modifier = Modifier.fillMaxWidth().height(156.dp)
            )
            BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:imagen-tecnica", "la imagen") { imagen = "" } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                Text("Quitar imagen", color = androidx.compose.ui.graphics.Color.White)
            }
        }
        Text("Video del contenido (Opcional)")
        BotonSecundarioGestion(
            onClick = { videoGaleria.launch(arrayOf("video/*")) },
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
        ) { Text("Elegir video", color = androidx.compose.ui.graphics.Color.White) }
        val vistaVideo = if (video.isNotBlank()) video else if (original != null && tipo == "VIDEO" && !videoQuitado) {
            "android.resource://${context.packageName}/${R.raw.video_ejemplo}"
        } else ""
        if (vistaVideo.isNotBlank()) {
            cl.duoc.mastermartini.ui.components.MediaPreviewVideo(
                uri = vistaVideo,
                descripcion = "Video del contenido",
                modifier = Modifier.fillMaxWidth().height(156.dp)
            )
            BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:video-tecnico", "el video") { video = ""; videoQuitado = true } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                Text("Quitar video", color = androidx.compose.ui.graphics.Color.White)
            }
        }
        val aviso = mensajeFormularioGestion(errores.isNotEmpty(), mensaje)
        if (aviso.isNotBlank()) {
            cl.duoc.mastermartini.ui.components.MensajeFormulario(aviso, correcto = false)
        }
        BotonGestion(if (original == null) "Publicar contenido" else "Guardar cambios", mostrarMensaje = false) {
            onGuardar(titulo, categoria, descripcion, minutos, nivel, imagen, video, contenidoDetallado, cantidadModulos)
        }
        if (original != null && onEliminar != null) {
            BotonEliminarEdicionGestion(
                clave = "contenido:${original.id}", titulo = original.titulo,
                etiqueta = if (tipo == "CURSO") "Eliminar curso" else "Eliminar video",
                alEliminar = onEliminar, alSalir = onVolver
            )
        }
        BotonCancelarGestion(onVolver)
    }
}
