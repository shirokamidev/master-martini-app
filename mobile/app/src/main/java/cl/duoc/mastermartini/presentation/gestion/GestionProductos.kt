package cl.duoc.mastermartini.presentation.gestion

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.ui.components.SelectorLista
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.utils.UtilidadesImagenProducto


@Composable
internal fun GestionProductos(datos: DatosGestion, viewModel: GestionViewModel) {
    val confirmacionQuitar = LocalConfirmacionEliminacionGestion.current
    val context = LocalContext.current
    val mensaje by viewModel.mensaje.collectAsState()
    var formulario by rememberSaveable { mutableStateOf(false) }
    var seleccionadoId by rememberSaveable { mutableStateOf<Int?>(null) }
    val seleccionado = datos.productos.firstOrNull { it.id == seleccionadoId }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var mostrarCategorias by rememberSaveable { mutableStateOf(false) }
    var nombre by rememberSaveable { mutableStateOf("") }
    var linea by rememberSaveable { mutableStateOf("") }
    val categoriasViewModel: CategoriasProductoViewModel = viewModel(
        factory = CategoriasProductoViewModelFactory(context.applicationContext)
    )
    val categoriasProducto by categoriasViewModel.categorias.collectAsState(initial = emptyList())
    var selectorCategoriasAbierto by rememberSaveable { mutableStateOf(false) }
    var sku by rememberSaveable { mutableStateOf("") }
    var codigo by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("") }
    var formato by rememberSaveable { mutableStateOf("") }
    var temperatura by rememberSaveable { mutableStateOf("") }
    var fluidez by rememberSaveable { mutableStateOf("0") }
    var valoracionBase by rememberSaveable { mutableStateOf("4.5") }
    var votosBase by rememberSaveable { mutableStateOf("8") }
    var imagen by rememberSaveable { mutableStateOf("") }
    var imagenQuitada by rememberSaveable { mutableStateOf(false) }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje) {
        if (formulario && (isManagementSaveSuccessful(mensaje) || mensaje == "Producto eliminado.")) {
            if (mensaje != "Producto eliminado.") avisoGuardado?.mostrar(mensaje, seleccionado?.id?.let { "producto:" + it })
            busqueda = ""
            formulario = false
        }
    }

    var firmaInicial by rememberSaveable { mutableStateOf("") }
    fun firmaActual(): String = listOf(nombre,linea,sku,codigo,descripcion,formato,temperatura,fluidez,valoracionBase,votosBase,imagen,imagenQuitada.toString()).joinToString("\u0002")

    fun iniciar(producto: ProductoEntity?) {
        viewModel.limpiarMensaje()
        seleccionadoId = producto?.id
        nombre = producto?.nombre ?: ""
        linea = producto?.linea ?: ""
        sku = producto?.sku ?: ""
        codigo = producto?.codigoBarras ?: ""
        descripcion = producto?.descripcion ?: ""
        formato = producto?.formato ?: ""
        temperatura = producto?.puntoFusion ?: ""
        fluidez = producto?.fluidez?.toString() ?: "0"
        valoracionBase = producto?.valoracionBase?.toString() ?: "4.5"
        votosBase = producto?.votosBase?.toString() ?: "8"
        imagen = producto?.imagenUri ?: ""
        imagenQuitada = false
        firmaInicial = firmaActual()
        formulario = true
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

    if (selectorCategoriasAbierto) {
        SelectorLista(
            titulo = "Seleccionar categoría de producto",
            opciones = categoriasProducto.map { it.nombre },
            onSeleccionar = { categoria ->
                linea = categoria
                selectorCategoriasAbierto = false
            },
            oscurecerFondo = true,
            onVolver = { selectorCategoriasAbierto = false }
        )
    }

    if (mostrarCategorias) {
        GestionCategoriasProductos(datos, onVolver = { mostrarCategorias = false })
        return
    }

    RegistrarCrearGestion("Crear", visible = !formulario && !mostrarCategorias) { iniciar(null) }
    if (formulario) {
        TituloGestion(if (seleccionado == null) "Crear producto" else "Editar producto")
    } else {
        EncabezadoSeccionGestion("Productos", "Administra el catálogo Master Martini y sus categorías.", datos.productos.size)
        BotonCategoriasGestion(categoriasProducto.size) { mostrarCategorias = true }
    }
    if (formulario) {
        BotonVolverGestion("Volver a productos", { formulario = false }, hayCambios = firmaInicial != firmaActual())
        PanelGestion {
            CampoGestion("Nombre *", nombre) { nombre = it }
            SelectorCategoriasGestion("Categoría", linea) { selectorCategoriasAbierto = true }
            if (categoriasProducto.isEmpty()) {
                Text("Crea primero una categoría usando «Ver categorías» en Productos.")
            }
            CampoGestion("SKU *", sku) { sku = it }
            CampoGestion("Código de barras *", codigo) { codigo = it }
            CampoGestion("Descripción *", descripcion, 4) { descripcion = it }
            CampoGestion("Formato de presentación *", formato) { formato = it }
            CampoGestion("Temperatura de trabajo *", temperatura) { temperatura = it }
            CampoGestion("Fluidez (0 a 5) *", fluidez) { fluidez = it }
            CampoGestion("Valoración inicial (1 a 5) *", valoracionBase) { valoracionBase = it }
            CampoGestion("Cantidad de valoraciones iniciales *", votosBase) { votosBase = it }
            Text("Imagen del producto (Opcional)", color = cl.duoc.mastermartini.ui.theme.TextoPrincipal)
            BotonSecundarioGestion(onClick = { elegirImagen.launch(arrayOf("image/*")) }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)) {
                Text("Elegir imagen", color = androidx.compose.ui.graphics.Color.White)
            }
            val imagenVista = if (imagen.isNotBlank()) imagen else if (seleccionado != null && !imagenQuitada) {
                UtilidadesImagenProducto.obtenerUrl(seleccionado!!)
            } else ""
            if (imagenVista.isNotBlank()) {
                cl.duoc.mastermartini.ui.components.MediaPreviewImage(
                    uri = imagenVista,
                    descripcion = "Imagen del producto",
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                )
                BotonSecundarioGestion(onClick = { confirmacionQuitar?.solicitar("quitar:imagen", "la imagen") { imagen = ""; imagenQuitada = true } }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton), colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.RojoEliminar)) {
                    Text("Quitar imagen", color = androidx.compose.ui.graphics.Color.White)
                }
            }
            BotonGestion(if (seleccionado == null) "Agregar producto" else "Guardar producto") {
                viewModel.guardarProducto(
                    datos.cuenta, seleccionado, nombre, linea, sku, codigo,
                    descripcion, formato, temperatura, fluidez, valoracionBase, votosBase, imagen
                )
            }
            seleccionado?.let { producto ->
                BotonEliminarEdicionGestion(
                    clave = "producto:${producto.id}", titulo = producto.nombre,
                    etiqueta = "Eliminar producto",
                    alEliminar = { viewModel.eliminarProducto(datos.cuenta, producto.id) }
                )
            }
            BotonCancelarGestion { formulario = false }
        }
    } else {
        AvisoEliminacionGestion()
        BusquedaGestion(busqueda, { busqueda = it }, "productos")
        val filtrados = datos.productos.filter {
            it.nombre.contains(busqueda, true) || it.sku.contains(busqueda, true) || it.linea.contains(busqueda, true)
        }.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
        CuadriculaTarjetasGestion(filtrados, claveRegistro = { "producto:" + it.id },
            tituloRegistro = { it.nombre }, onEditar = { iniciar(it) },
            onEliminar = { viewModel.eliminarProducto(datos.cuenta, it.id) }) { producto ->
            PanelGestion() {
                EncabezadoRegistroGestion(
                    title = producto.nombre,
                    recordKey = "producto:${producto.id}",
                    category = producto.linea,
                    imageUri = UtilidadesImagenProducto.obtenerUrl(producto),
                    details = producto.sku,
                    onEliminar = null
                )
                ManagementRecordDescription(producto.descripcion)

            }
        }
    }
}
