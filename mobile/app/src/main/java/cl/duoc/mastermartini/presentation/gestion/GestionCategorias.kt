package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.components.MensajeFormulario
import cl.duoc.mastermartini.ui.components.esMensajeCorrecto


@Composable
internal fun GestionCategorias(datos: DatosGestion, viewModel: GestionViewModel, onVolver: () -> Unit = {}) {
    var busqueda by rememberSaveable { mutableStateOf("") }
    var mostrarFormulario by rememberSaveable { mutableStateOf(false) }
    var idCategoriaEditar by rememberSaveable { mutableStateOf<Int?>(null) }
    var categoriaEditar by remember { mutableStateOf<CategoriaRecetaEntity?>(null) }
    var nombre by rememberSaveable { mutableStateOf("") }
    val mensaje by viewModel.mensaje.collectAsState()
    val ordenadas = datos.categorias.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
    val puedeEditar = datos.cuenta.tipoCuenta == "ADMIN"
    LaunchedEffect(categoriaEditar?.id) {
        if (categoriaEditar != null) idCategoriaEditar = categoriaEditar?.id
    }
    LaunchedEffect(mostrarFormulario, datos.categorias) {
        if (mostrarFormulario && categoriaEditar == null && idCategoriaEditar != null) {
            categoriaEditar = datos.categorias.firstOrNull { it.id == idCategoriaEditar }
        }
    }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje) {
        if (mostrarFormulario && ((mensaje == "Categoría actualizada." || mensaje.startsWith("Categoría creada.") || mensaje == MENSAJE_SIN_CAMBIOS || mensaje == "Categoría eliminada."))) {
            if (mensaje != "Categoría eliminada.") avisoGuardado?.mostrar(mensaje, categoriaEditar?.id?.let { "categoria-receta:" + it })
            busqueda = ""
            mostrarFormulario = false
            categoriaEditar = null
            idCategoriaEditar = null
        }
    }
    RegistrarCrearGestion("Crear", visible = !mostrarFormulario && puedeEditar) {
        viewModel.limpiarMensaje()
        categoriaEditar = null
        idCategoriaEditar = null
        nombre = ""
        mostrarFormulario = true
    }
    if (mostrarFormulario) {
        BotonVolverGestion("Volver a categorías", onClick = {
            mostrarFormulario = false
            categoriaEditar = null
            idCategoriaEditar = null
            viewModel.limpiarMensaje()
        }, hayCambios = nombre != categoriaEditar?.nombre.orEmpty())
    } else {
        BotonVolverGestion("Volver a recetas", onVolver)
    }
    EncabezadoSeccionGestion("Categorías de recetas", "Ordena el recetario por especialidad.", datos.categorias.size, mostrarDeslizamiento = puedeEditar && !mostrarFormulario)
    if (mostrarFormulario) {
        PanelGestion {
            TituloGestion(if (categoriaEditar == null) "Crear categoría" else "Editar categoría")
            val esError = mensaje.isNotBlank() && mensaje != MENSAJE_SIN_CAMBIOS && !esMensajeCorrecto(mensaje)
            CampoGestion("Nombre de la categoría *", nombre,
                errorExplicito = if (esError && (mensaje.contains("debe tener", true) || mensaje.contains("ya existe", true))) mensaje else null
            ) {
                nombre = it.take(50)
                viewModel.limpiarMensaje()
            }
            if (esError) {
                MensajeFormulario(mensaje, correcto = false)
            }
            BotonGestion(if (categoriaEditar == null) "Crear categoría" else "Guardar categoría", mostrarMensaje = false) {
                val categoria = categoriaEditar
                if (categoria == null) {
                    viewModel.crearCategoria(datos.cuenta, nombre)
                } else {
                    viewModel.actualizarCategoria(datos.cuenta, categoria, nombre)
                }
            }
            categoriaEditar?.let { categoria ->
                BotonEliminarEdicionGestion(
                    clave = "categoria-receta:${categoria.id}", titulo = categoria.nombre,
                    etiqueta = "Eliminar categoría",
                    alEliminar = { viewModel.eliminarCategoria(datos.cuenta, categoria, datos.recetas) }
                )
            }
            BotonCancelarGestion { mostrarFormulario = false; categoriaEditar = null; idCategoriaEditar = null; viewModel.limpiarMensaje() }
        }
    } else {
        if (puedeEditar) {
            AvisoEliminacionGestion()
        }
        BusquedaGestion(busqueda, { busqueda = it }, "categorías")
        CuadriculaTarjetasGestion(ordenadas.filter { it.nombre.contains(busqueda, ignoreCase = true) },
            claveRegistro = { "categoria-receta:" + it.id }, tituloRegistro = { it.nombre },
            onEditar = if (puedeEditar) ({ categoria: CategoriaRecetaEntity ->
                viewModel.limpiarMensaje(); categoriaEditar = categoria; nombre = categoria.nombre; mostrarFormulario = true
            }) else null,
            onEliminar = if (puedeEditar) ({ categoria: CategoriaRecetaEntity ->
                viewModel.eliminarCategoria(datos.cuenta, categoria, datos.recetas)
            }) else null) { categoria ->
            if (puedeEditar) {
                TarjetaCategoriaGestion(
                    nombre = categoria.nombre,
                    cantidad = datos.recetas.count { it.categoria.equals(categoria.nombre, true) },
                    unidad = "recetas",
                    onEditar = {
                        viewModel.limpiarMensaje()
                        categoriaEditar = categoria
                        nombre = categoria.nombre
                        mostrarFormulario = true
                    },
                    onEliminar = { viewModel.eliminarCategoria(datos.cuenta, categoria, datos.recetas) },
                    claveAviso = "categoria-receta:" + categoria.id, mostrarAcciones = false
                )
            } else {
                PanelGestion {
                    Text(categoria.nombre, color = TextoPrincipal, fontWeight = FontWeight.Bold)
                    Text("${datos.recetas.count { it.categoria.equals(categoria.nombre, true) }} recetas", color = TextoSecundario)
                }
            }
        }
    }
}
