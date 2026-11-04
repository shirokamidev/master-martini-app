package cl.duoc.mastermartini.presentation.gestion

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.presentation.recetas.AyudanteImagenReceta
import cl.duoc.mastermartini.ui.components.OpcionSeleccion
import cl.duoc.mastermartini.ui.components.SelectorLista
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
internal fun GestionRecetas(datos: DatosGestion, viewModel: GestionViewModel) {
    val confirmacionQuitar = LocalConfirmacionEliminacionGestion.current
    val context = LocalContext.current
    val mensaje by viewModel.mensaje.collectAsState()
    var mostrarFormulario by rememberSaveable { mutableStateOf(false) }
    var recetaEditarId by rememberSaveable { mutableStateOf<Int?>(null) }
    val recetaEditar = datos.recetas.firstOrNull { it.id == recetaEditarId }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var mostrarCategorias by rememberSaveable { mutableStateOf(false) }
    var elegirCategoria by rememberSaveable { mutableStateOf(false) }
    var titulo by rememberSaveable { mutableStateOf("") }
    var categoria by rememberSaveable { mutableStateOf("") }
    var ingredientes by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("") }
    val pasosPreparacion = rememberSaveable(
        saver = androidx.compose.runtime.saveable.listSaver<androidx.compose.runtime.snapshots.SnapshotStateList<String>, String>(
            save = { it.toList() },
            restore = { mutableStateListOf<String>().apply { addAll(it) } }
        )
    ) { mutableStateListOf("") }
    var duracion by rememberSaveable { mutableStateOf("30") }
    var dificultad by rememberSaveable { mutableStateOf("Media") }
    var rendimiento by rememberSaveable { mutableStateOf("10") }
    var productoPrincipal by rememberSaveable { mutableStateOf("") }
    var imagen by rememberSaveable { mutableStateOf("") }
    var imagenQuitada by rememberSaveable { mutableStateOf(false) }
    var video by rememberSaveable { mutableStateOf("") }
    var videoQuitado by rememberSaveable { mutableStateOf(false) }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje) {
        if (mostrarFormulario && isManagementSaveSuccessful(mensaje)) {
            avisoGuardado?.mostrar(mensaje, recetaEditar?.id?.let { "receta:" + it })
            busqueda = ""
            mostrarFormulario = false
        }
    }

    var firmaInicial by rememberSaveable { mutableStateOf("") }
    fun firmaActual(): String = listOf(titulo,categoria,ingredientes,descripcion,pasosPreparacion.joinToString("\u0001"),duracion,dificultad,rendimiento,productoPrincipal,imagen,video,imagenQuitada.toString(),videoQuitado.toString()).joinToString("\u0002")

    fun cargarReceta(receta: RecetaEntity) {
        viewModel.limpiarMensaje()
        recetaEditarId = receta.id
        titulo = receta.titulo
        categoria = receta.categoria
        ingredientes = receta.ingredientes
        descripcion = receta.descripcion
        pasosPreparacion.clear()
        pasosPreparacion.addAll(receta.pasoAPaso.lines()
            .map { it.trim().replace(Regex("^\\d+[.)]\\s*"), "") }
            .filter { it.isNotBlank() })
        if (pasosPreparacion.isEmpty()) pasosPreparacion.add("")
        duracion = receta.duracionMinutos.toString()
        dificultad = receta.dificultad
        rendimiento = receta.rendimientoPorciones.toString()
        productoPrincipal = receta.productoEstrella
        imagen = receta.imagenUri
        imagenQuitada = false
        video = receta.videoUri
        videoQuitado = false
        firmaInicial = firmaActual()
        mostrarFormulario = true
    }

    fun nuevaReceta() {
        viewModel.limpiarMensaje()
        recetaEditarId = null
        titulo = ""
        categoria = ""
        ingredientes = ""
        descripcion = ""
        pasosPreparacion.clear()
        pasosPreparacion.add("")
        duracion = "30"
        dificultad = "Media"
        rendimiento = "10"
        productoPrincipal = ""
        imagen = ""
        imagenQuitada = false
        video = ""
        videoQuitado = false
        firmaInicial = firmaActual()
        mostrarFormulario = true
    }

    val elegirImagen = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: SecurityException) {
            }
            imagen = uri.toString()
            imagenQuitada = false
        }
    }
    val elegirVideo = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: SecurityException) {
            }
            video = uri.toString()
            videoQuitado = false
        }
    }


    if (elegirCategoria) {
        SelectorLista(
            titulo = "Categoría de receta",
            opciones = datos.categorias.map { it.nombre },
            onSeleccionar = { categoria = it; elegirCategoria = false },
            oscurecerFondo = true,
            onVolver = { elegirCategoria = false }
        )
    }
    if (mostrarCategorias) {
        GestionCategorias(datos, viewModel, onVolver = { mostrarCategorias = false })
        return
    }

    RegistrarCrearGestion("Crear", visible = !mostrarFormulario) { nuevaReceta() }
    if (mostrarFormulario) {
        TituloGestion(if (recetaEditar == null) "Crear receta" else "Editar receta")
    } else {
        EncabezadoSeccionGestion("Recetas del Atelier", "Organiza tus preparaciones, ingredientes y publicaciones.", datos.recetas.size)
        BotonCategoriasGestion(datos.categorias.size) { mostrarCategorias = true }
    }
    if (mostrarFormulario) {
        BotonVolverGestion("Volver a recetas", { mostrarFormulario = false }, hayCambios = firmaInicial != firmaActual())
        PanelGestion {
            CampoGestion("Título *", titulo) { titulo = it }
            SelectorCategoriasGestion("Categoría", categoria) { elegirCategoria = true }
            if (datos.categorias.isEmpty()) {
                Text("Crea una categoría desde «Ver categorías» antes de publicar.", color = TextoSecundario)
            }
            CampoGestion("Producto principal *", productoPrincipal) { productoPrincipal = it }
            CampoGestion("Duración en minutos *", duracion) { duracion = it.filter { caracter -> caracter.isDigit() }.take(4) }
            Text("Dificultad *", color = TextoPrincipal)
            listOf("Básica", "Media", "Avanzada").forEach { nivel ->
                OpcionSeleccion(selected = dificultad == nivel, onClick = { dificultad = nivel }, label = { Text(nivel) })
            }
            CampoGestion("Rendimiento en porciones *", rendimiento) { rendimiento = it.filter { caracter -> caracter.isDigit() }.take(4) }
            CampoGestion("Descripción *", descripcion, 4) { descripcion = it }
            CampoGestion("Ingredientes *", ingredientes, 4) { ingredientes = it }
            Text("Preparación paso a paso *", color = TextoPrincipal, fontWeight = FontWeight.Bold)
            pasosPreparacion.toList().forEachIndexed { indice, paso ->
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Paso ${indice + 1}", color = VerdePino, fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = paso,
                        onValueChange = { pasosPreparacion[indice] = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        placeholder = { Text("Describe la preparación de este paso") },
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (cl.duoc.mastermartini.ui.components.campoCumpleFormato(paso, "Preparación paso a paso")) VerdePino else cl.duoc.mastermartini.ui.theme.BordeLino
                        )
                    )
                    if (pasosPreparacion.size > 1) {
                        BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:paso:$indice", "el paso ${indice + 1}") { if (indice in pasosPreparacion.indices) pasosPreparacion.removeAt(indice) } }, modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                            Text("Quitar paso", color = androidx.compose.ui.graphics.Color.White)
                        }
                    }
                }
            }
            BotonSecundarioGestion(onClick = { pasosPreparacion.add("") }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = VerdePino, contentColor = androidx.compose.ui.graphics.Color.White)) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Agregar un paso", color = androidx.compose.ui.graphics.Color.White)
            }
            Text("Foto de la receta (Opcional)", color = cl.duoc.mastermartini.ui.theme.TextoPrincipal)
            BotonSecundarioGestion(onClick = { elegirImagen.launch(arrayOf("image/*")) }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)) {
                Text("Elegir foto", color = androidx.compose.ui.graphics.Color.White)
            }
            val imagenVista = if (imagen.isNotBlank()) imagen else if (!imagenQuitada && recetaEditar != null) {
                AyudanteImagenReceta.obtenerImagenReceta(recetaEditar!!)
            } else ""
            if (imagenVista.isNotBlank()) {
                cl.duoc.mastermartini.ui.components.MediaPreviewImage(
                    uri = imagenVista,
                    descripcion = "Foto de la receta",
                    modifier = Modifier.fillMaxWidth().height(156.dp)
                )
                BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:foto", "la foto") { imagen = ""; imagenQuitada = true } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                    Text("Quitar foto", color = androidx.compose.ui.graphics.Color.White)
                }
            }
            Text("Video de la receta (Opcional)", color = cl.duoc.mastermartini.ui.theme.TextoPrincipal)
            BotonSecundarioGestion(onClick = { elegirVideo.launch(arrayOf("video/*")) }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)) {
                Text("Elegir video", color = androidx.compose.ui.graphics.Color.White)
            }
            val videoDisponible = if (video.isNotBlank()) video else if (recetaEditar != null && !videoQuitado) {
                "android.resource://${context.packageName}/${cl.duoc.mastermartini.R.raw.video_ejemplo}"
            } else ""
            if (videoDisponible.isNotBlank()) {
                cl.duoc.mastermartini.ui.components.MediaPreviewVideo(
                    uri = videoDisponible,
                    descripcion = "Video de la receta",
                    modifier = Modifier.fillMaxWidth().height(156.dp)
                )
                BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:video", "el video") { video = ""; videoQuitado = true } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                    Text("Quitar video", color = androidx.compose.ui.graphics.Color.White)
                }
            }
            BotonGestion(if (recetaEditar == null) "Publicar receta" else "Guardar cambios") {
                viewModel.guardarReceta(
                    datos.cuenta, recetaEditar, titulo, categoria, ingredientes,
                    pasosPreparacion.filter { it.isNotBlank() }.joinToString("\n") {
                        it.trim().replace(Regex("\\s*\\n\\s*"), " ")
                    },
                    descripcion, duracion, productoPrincipal, imagen, video, dificultad, rendimiento
                )
            }
            recetaEditar?.let { receta ->
                BotonEliminarEdicionGestion(
                    clave = "receta:${receta.id}", titulo = receta.titulo,
                    etiqueta = "Eliminar receta",
                    alEliminar = { viewModel.eliminarReceta(datos.cuenta, receta) },
                    alSalir = { mostrarFormulario = false }
                )
            }
            BotonCancelarGestion { mostrarFormulario = false }
        }
    } else {
        AvisoEliminacionGestion()
        BusquedaGestion(busqueda, { busqueda = it }, "recetas")
        val filtradas = datos.recetas.filter {
            it.titulo.contains(busqueda, ignoreCase = true) ||
                it.categoria.contains(busqueda, ignoreCase = true) ||
                it.productoEstrella.contains(busqueda, ignoreCase = true)
        }.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.titulo, b.titulo) }
        if (filtradas.isEmpty()) Text("No hay recetas que coincidan con la búsqueda.", color = TextoSecundario)
        CuadriculaTarjetasGestion(filtradas, claveRegistro = { "receta:" + it.id },
            tituloRegistro = { it.titulo },
            onEditar = { if (cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarReceta(datos.cuenta.tipoCuenta, it.autorUsuarioId, datos.cuenta.id)) cargarReceta(it) },
            onEliminar = { viewModel.eliminarReceta(datos.cuenta, it) },
            puedeGestionar = { cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarReceta(datos.cuenta.tipoCuenta, it.autorUsuarioId, datos.cuenta.id) }) { receta ->
            PanelGestion {
                EncabezadoRegistroGestion(
                    title = receta.titulo,
                    recordKey = "receta:${receta.id}",
                    category = receta.categoria,
                    imageUri = AyudanteImagenReceta.obtenerImagenReceta(receta),
                    details = "${receta.duracionMinutos} minutos · ${receta.dificultad}",
                    onEliminar = null
                )
                ManagementRecordDescription(receta.descripcion)
            }
        }
    }
}
