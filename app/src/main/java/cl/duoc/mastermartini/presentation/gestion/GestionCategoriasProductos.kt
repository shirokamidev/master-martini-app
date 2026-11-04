package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity
import cl.duoc.mastermartini.ui.components.MensajeFormulario
import cl.duoc.mastermartini.ui.components.esMensajeCorrecto


@Composable
internal fun GestionCategoriasProductos(datos: DatosGestion, onVolver: () -> Unit) {
    val context = LocalContext.current.applicationContext
    val viewModel: CategoriasProductoViewModel = viewModel(factory = CategoriasProductoViewModelFactory(context))
    val categorias by viewModel.categorias.collectAsState(initial = emptyList())
    val mensaje by viewModel.mensaje.collectAsState()
    var formularioAbierto by rememberSaveable { mutableStateOf(false) }
    var idSeleccionada by rememberSaveable { mutableStateOf<Int?>(null) }
    var seleccionada by remember { mutableStateOf<CategoriaProductoEntity?>(null) }
    var nombre by rememberSaveable { mutableStateOf("") }
    var busqueda by rememberSaveable { mutableStateOf("") }
    val ordenadas = categorias.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
    LaunchedEffect(seleccionada?.id) {
        if (seleccionada != null) idSeleccionada = seleccionada?.id
    }
    LaunchedEffect(formularioAbierto, categorias) {
        if (formularioAbierto && seleccionada == null && idSeleccionada != null) {
            seleccionada = categorias.firstOrNull { it.id == idSeleccionada }
        }
    }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    val avisosInferiores = LocalConfirmacionEliminacionGestion.current
    LaunchedEffect(mensaje) {
        if (formularioAbierto && mensaje in listOf("Categoría creada correctamente.", "Categoría actualizada correctamente.", MENSAJE_SIN_CAMBIOS)) {
            avisoGuardado?.mostrar(mensaje, seleccionada?.id?.let { "categoria-producto:" + it })
            busqueda = ""
            formularioAbierto = false
            seleccionada = null
            idSeleccionada = null
        } else if (mensaje == "Categoría eliminada.") {
            avisoGuardado?.confirmarEliminacion(mensaje)
            avisosInferiores?.mostrarAviso("Eliminado correctamente")
        } else if (!formularioAbierto && mensaje.contains("eliminar", true) &&
            (mensaje.contains("contiene", true) || mensaje.contains("no se puede", true))) {
            avisosInferiores?.mostrarAviso(mensaje)
        }
    }
    RegistrarCrearGestion("Crear", visible = !formularioAbierto) {
        seleccionada = null; idSeleccionada = null; nombre = ""; formularioAbierto = true; viewModel.limpiarMensaje()
    }
    if (formularioAbierto) {
        BotonVolverGestion("Volver a categorías", onClick = {
            formularioAbierto = false
            seleccionada = null
            idSeleccionada = null
            viewModel.limpiarMensaje()
        }, hayCambios = nombre != seleccionada?.nombre.orEmpty())
    } else {
        BotonVolverGestion("Volver a productos", onVolver)
    }
    EncabezadoSeccionGestion("Categorías de productos", "Cada categoría agrupa productos del catálogo.", categorias.size, mostrarDeslizamiento = !formularioAbierto)
    if (formularioAbierto) {
        PanelGestion {
            TituloGestion(if (seleccionada == null) "Crear categoría" else "Editar categoría")
            val esError = mensaje.isNotBlank() && mensaje != MENSAJE_SIN_CAMBIOS && !esMensajeCorrecto(mensaje)
            CampoGestion("Nombre de la categoría *", nombre, errorExplicito = if (esError) mensaje else null) {
                nombre = it.take(70)
                viewModel.limpiarMensaje()
            }
            if (esError) MensajeFormulario(cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES, correcto = false)
            BotonGestion(if (seleccionada == null) "Crear categoría" else "Guardar categoría", mostrarMensaje = false) {
                viewModel.guardar(seleccionada, nombre)
            }
            seleccionada?.let { categoria ->
                BotonEliminarEdicionGestion(
                    clave = "categoria-producto:${categoria.id}", titulo = categoria.nombre,
                    etiqueta = "Eliminar categoría",
                    alEliminar = { viewModel.eliminar(categoria) },
                    alSalir = { formularioAbierto = false }
                )
            }
            BotonCancelarGestion { formularioAbierto = false; seleccionada = null; idSeleccionada = null; viewModel.limpiarMensaje() }
        }
    } else {
        AvisoEliminacionGestion()
        BusquedaGestion(busqueda, { busqueda = it }, "categorías de productos")
        CuadriculaTarjetasGestion(ordenadas.filter { it.nombre.contains(busqueda, true) },
            claveRegistro = { "categoria-producto:" + it.id }, tituloRegistro = { it.nombre },
            onEditar = { categoria: CategoriaProductoEntity -> seleccionada = categoria; nombre = categoria.nombre; formularioAbierto = true; viewModel.limpiarMensaje() },
            onEliminar = { categoria: CategoriaProductoEntity -> viewModel.eliminar(categoria) }) { categoria ->
            TarjetaCategoriaGestion(
                nombre = categoria.nombre,
                cantidad = datos.productos.count { it.linea.equals(categoria.nombre, true) },
                unidad = "productos",
                onEditar = {
                    viewModel.limpiarMensaje()
                    seleccionada = categoria
                    nombre = categoria.nombre
                    formularioAbierto = true
                },
                onEliminar = { viewModel.eliminar(categoria) },
                    claveAviso = "categoria-producto:" + categoria.id, mostrarAcciones = false
            )
        }
    }
}
