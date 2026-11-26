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
import cl.duoc.mastermartini.data.local.room.entity.CategoriaContenidoEntity
import cl.duoc.mastermartini.ui.components.MensajeFormulario
import cl.duoc.mastermartini.ui.components.esMensajeCorrecto


@Composable
internal fun GestionCategoriasContenido(datos: DatosGestion, tipo: String, onVolver: () -> Unit) {
    val contexto = LocalContext.current.applicationContext
    val modelo: CategoriasContenidoViewModel = viewModel(factory = CategoriasContenidoViewModelFactory(contexto))
    val guardadas by modelo.categorias.collectAsState(initial = emptyList())
    val mensaje by modelo.mensaje.collectAsState()
    val contenidos = datos.contenidosTecnicos.filter { it.tipo == tipo }
    val encontradas = contenidos.map { it.categoria.trim() }
        .filter { it.isNotBlank() }.distinct()
    val categorias = guardadas.filter { it.tipo == tipo || it.tipo.isBlank() }
        .sortedByDescending { it.tipo == tipo }
        .distinctBy { it.nombre.lowercase() }
        .toMutableList()
    fun cantidadRelacionada(categoria: CategoriaContenidoEntity): Int {
        return datos.contenidosTecnicos.count {
            it.categoria.equals(categoria.nombre, true) && (categoria.tipo.isBlank() || it.tipo == categoria.tipo)
        }
    }
    encontradas.forEach { nombre ->
        if (categorias.none { it.nombre.equals(nombre, true) }) {
            categorias.add(CategoriaContenidoEntity(tipo = tipo, nombre = nombre))
        }
    }
    val ordenadas = categorias.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
    var busqueda by rememberSaveable(tipo) { mutableStateOf("") }
    var idEditando by rememberSaveable { mutableStateOf<Int?>(null) }
    var editando by remember(tipo) { mutableStateOf<CategoriaContenidoEntity?>(null) }
    var formulario by rememberSaveable(tipo) { mutableStateOf(false) }
    var nombre by rememberSaveable(tipo) { mutableStateOf("") }
    LaunchedEffect(editando?.id) {
        if (editando != null) idEditando = editando?.id
    }
    LaunchedEffect(formulario, categorias) {
        if (formulario && editando == null && idEditando != null) {
            editando = categorias.firstOrNull { it.id == idEditando }
        }
    }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    val avisosInferiores = LocalConfirmacionEliminacionGestion.current
    LaunchedEffect(mensaje) {
        if (formulario && mensaje in listOf("Categoría creada correctamente.", "Categoría actualizada correctamente.", MENSAJE_SIN_CAMBIOS)) {
            avisoGuardado?.mostrar(mensaje, editando?.id?.let { "categoria-contenido:${tipo}:" + it })
            busqueda = ""
            formulario = false
            editando = null
            idEditando = null
        } else if (mensaje == "Categoría eliminada.") {
            formulario = false
            editando = null
            idEditando = null
            avisoGuardado?.confirmarEliminacion(mensaje)
            avisosInferiores?.mostrarAviso("Eliminado correctamente")
        } else if (!formulario && mensajeFormularioGestion(false, mensaje).isNotBlank()) {
            avisosInferiores?.mostrarAviso(mensaje)
        }
    }
    val nombreTipo = if (tipo == "CURSO") "cursos" else "videos"
    val puedeGestionar = datos.cuenta.tipoCuenta in listOf("ADMIN", "MARKETING")

    RegistrarCrearGestion("Crear", visible = !formulario && puedeGestionar) {
        nombre = ""; editando = null; idEditando = null; modelo.limpiarMensaje(); formulario = true
    }
    if (formulario && puedeGestionar) {
        BotonVolverGestion("Volver a categorías", onClick = {
            formulario = false
            editando = null
            idEditando = null
            modelo.limpiarMensaje()
        }, hayCambios = nombre != editando?.nombre.orEmpty())
    } else {
        BotonVolverGestion(if (tipo == "CURSO") "Volver a cursos" else "Volver a videos", onVolver)
    }
    EncabezadoSeccionGestion("Categorías de $nombreTipo", "Agrupa y encuentra contenidos técnicos por especialidad.", ordenadas.size, mostrarDeslizamiento = puedeGestionar && !formulario)
    if (formulario && puedeGestionar) {
        PanelGestion {
            TituloGestion(if (editando == null) "Crear categoría" else "Editar categoría")
            val esError = mensaje.isNotBlank() && mensaje != MENSAJE_SIN_CAMBIOS && !esMensajeCorrecto(mensaje)
            CampoGestion("Nombre de la categoría *", nombre,
                errorExplicito = if (esError && (mensaje.contains("debe tener", true) || mensaje.contains("ya existe", true))) mensaje else null
            ) {
                nombre = it.take(70)
                modelo.limpiarMensaje()
            }
            if (esError) MensajeFormulario(mensaje, correcto = false)
            BotonGestion(if (editando == null) "Crear categoría" else "Guardar categoría", mostrarMensaje = false) {
                modelo.guardar(tipo, editando, nombre)
            }
            editando?.let { categoria ->
                BotonEliminarEdicionGestion(
                    clave = "categoria-contenido:${tipo}:${categoria.id}", titulo = categoria.nombre,
                    etiqueta = "Eliminar categoría",
                    alEliminar = { modelo.eliminar(categoria, cantidadRelacionada(categoria)) }
                )
            }
            BotonCancelarGestion { formulario = false; editando = null; idEditando = null; modelo.limpiarMensaje() }
        }
    } else {
        if (puedeGestionar) {
            AvisoEliminacionGestion()
        }
        BusquedaGestion(busqueda, { busqueda = it }, "categorías de $nombreTipo")
        CuadriculaTarjetasGestion(ordenadas.filter { it.nombre.contains(busqueda, ignoreCase = true) },
            claveRegistro = { "categoria-contenido:${tipo}:" + it.id }, tituloRegistro = { it.nombre },
            onEditar = if (puedeGestionar) ({ categoria: CategoriaContenidoEntity ->
                editando = categoria; nombre = categoria.nombre; formulario = true; modelo.limpiarMensaje()
            }) else null,
            onEliminar = if (puedeGestionar) ({ categoria: CategoriaContenidoEntity ->
                modelo.eliminar(categoria, cantidadRelacionada(categoria))
            }) else null) { categoria ->
            val cantidad = cantidadRelacionada(categoria)
            if (puedeGestionar) {
                TarjetaCategoriaGestion(
                    nombre = categoria.nombre,
                    cantidad = cantidad,
                    unidad = nombreTipo,
                    onEditar = {
                        editando = categoria
                        nombre = categoria.nombre
                        formulario = true
                        modelo.limpiarMensaje()
                    },
                    onEliminar = { modelo.eliminar(categoria, cantidad) },
                    claveAviso = "categoria-contenido:${tipo}:" + categoria.id, mostrarAcciones = false
                )
            } else {
                PanelGestion {
                    androidx.compose.material3.Text(categoria.nombre)
                    androidx.compose.material3.Text("$cantidad $nombreTipo")
                }
            }
        }
    }
}
