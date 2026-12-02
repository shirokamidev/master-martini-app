package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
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
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoTecnicoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoTecnicoViewModelFactory
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
internal fun GestionContenidoTecnico(datos: DatosGestion, tipo: String) {
    val context = LocalContext.current.applicationContext
    val viewModel: ContenidoTecnicoViewModel = viewModel(factory = ContenidoTecnicoViewModelFactory(context))
    LaunchedEffect(Unit) { viewModel.limpiarMensaje() }
    val todos by viewModel.contenidos.collectAsState(initial = emptyList())
    val categoriasViewModel: CategoriasContenidoViewModel = viewModel(factory = CategoriasContenidoViewModelFactory(context))
    val categoriasRegistradas by categoriasViewModel.categorias.collectAsState(initial = emptyList())
    val mensaje by viewModel.mensaje.collectAsState()
    val errores by viewModel.errores.collectAsState()
    var editandoId by rememberSaveable(tipo) { mutableStateOf<Int?>(null) }
    val editando = todos.firstOrNull { it.id == editandoId }
    var formularioAbierto by rememberSaveable { mutableStateOf(false) }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var mostrarCategorias by rememberSaveable(tipo) { mutableStateOf(false) }
    var modulosCursoId by rememberSaveable { mutableStateOf<Int?>(null) }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    val avisosInferiores = LocalConfirmacionEliminacionGestion.current
    LaunchedEffect(mensaje) {
        if (mensaje == "Contenido eliminado.") {
            avisosInferiores?.mostrarAviso("Eliminado correctamente")
        } else if (mensaje.contains("no puedes eliminar", true) ||
            mensaje.contains("no tienes permisos", true) ||
            (!formularioAbierto && mensajeFormularioGestion(false, mensaje).isNotBlank())) {
            avisosInferiores?.mostrarAviso(mensaje)
        }
        if (formularioAbierto && (isManagementSaveSuccessful(mensaje) || mensaje == "Contenido eliminado.")) {
            if (mensaje != "Contenido eliminado.") avisoGuardado?.mostrar(mensaje, editando?.id?.let { "contenido:" + it })
            busqueda = ""
            formularioAbierto = false
        }
    }

    if (mostrarCategorias) {
        GestionCategoriasContenido(datos, tipo, onVolver = { mostrarCategorias = false })
        return
    }

    RegistrarCrearGestion("Crear", visible = !formularioAbierto && !mostrarCategorias && modulosCursoId == null) {
        editandoId = null
        formularioAbierto = true
        viewModel.limpiarMensaje()
    }
    if (formularioAbierto || modulosCursoId != null) {
        TituloGestion(if (modulosCursoId != null) "Administrar módulos del curso" else if (tipo == "CURSO" && editando == null) "Crear curso" else if (tipo == "CURSO") "Editar curso" else if (editando == null) "Crear video" else "Editar video")
    } else {
        val cantidad = todos.count { it.tipo == tipo }
        EncabezadoSeccionGestion(
            if (tipo == "CURSO") "Cursos técnicos" else "Videos técnicos",
            if (tipo == "CURSO") "Organiza cursos profesionales y sus módulos." else "Publica y administra videos de técnicas profesionales.",
            cantidad
        )
        val cantidadCategorias = (
            todos.filter { it.tipo == tipo }.map { it.categoria } + categoriasRegistradas.filter { it.tipo == tipo || it.tipo.isBlank() }.map { it.nombre }
        ).distinct().size
        BotonCategoriasGestion(cantidadCategorias, puedeGestionar = datos.cuenta.tipoCuenta in listOf("ADMIN", "MARKETING")) {
            mostrarCategorias = true
        }
    }
    if (tipo == "CURSO" && modulosCursoId != null) {
        GestionModulos(modulosCursoId ?: 0, datos.cuenta, viewModel) { modulosCursoId = null }
    } else if (formularioAbierto && editandoId != null && editando == null) {
        Text("Cargando contenido...", color = TextoSecundario)
    } else if (formularioAbierto) {
        FormularioContenidoTecnico(
            tipo = tipo,
            original = editando,
            errores = errores,
            mensaje = mensaje,
            categoriasDisponibles = (
                todos.filter { it.tipo == tipo }.map { it.categoria.trim() } + categoriasRegistradas.filter { it.tipo == tipo || it.tipo.isBlank() }.map { it.nombre }
            ).filter { it.isNotBlank() }.distinct().sorted(),
            onVolver = { formularioAbierto = false; viewModel.limpiarMensaje() },
            onCampoCambiado = viewModel::limpiarErrorCampo,
            onGuardar = { titulo, categoria, descripcion, minutos, nivel, imagen, video, detalle, cantidad ->
                viewModel.guardar(
                    datos.cuenta, editando, tipo, titulo, categoria, descripcion,
                    minutos, nivel, imagen, video, detalle, cantidad
                )
            },
            onEliminar = editando?.let { contenido ->
                { viewModel.eliminar(datos.cuenta, contenido) }
            }
        )
    } else {
        AvisoEliminacionGestion()
        BusquedaGestion(busqueda, { busqueda = it }, if (tipo == "CURSO") "cursos" else "videos")
        val filtrados = todos.filter {
            it.tipo == tipo && (it.titulo.contains(busqueda, true) || it.categoria.contains(busqueda, true))
        }.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.titulo, b.titulo) }
        if (filtrados.isEmpty()) Text("No hay contenidos publicados con estos filtros.", color = TextoSecundario)
        CuadriculaTarjetasGestion(filtrados, claveRegistro = { "contenido:" + it.id },
            tituloRegistro = { it.titulo },
            onEditar = { if (cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(datos.cuenta.tipoCuenta, it.autorUsuarioId, datos.cuenta.id)) {
                editandoId = it.id; formularioAbierto = true; viewModel.limpiarMensaje()
            } },
            onEliminar = { viewModel.eliminar(datos.cuenta, it) },
            puedeGestionar = { cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(datos.cuenta.tipoCuenta, it.autorUsuarioId, datos.cuenta.id) }) { contenido ->
            val puedeEditarContenido = cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                datos.cuenta.tipoCuenta, contenido.autorUsuarioId, datos.cuenta.id
            )
            PanelGestion {
                EncabezadoRegistroGestion(
                    title = contenido.titulo,
                    recordKey = "contenido:${contenido.id}",
                    category = contenido.categoria,
                    imageUri = contenido.imagenUri,
                    details = "${contenido.duracionMinutos} minutos · ${contenido.dificultad}",
                    placeholderIcon = if (tipo == "CURSO") androidx.compose.material.icons.Icons.Default.School
                        else androidx.compose.material.icons.Icons.Default.PlayCircle,
                    onEliminar = null
                )
                ManagementRecordDescription(contenido.descripcion)
                val puedeEditar = cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                    datos.cuenta.tipoCuenta, contenido.autorUsuarioId, datos.cuenta.id
                )
                if (tipo == "CURSO" && puedeEditar) {
                    val modulosCurso by remember(contenido.id) { viewModel.modulos(contenido.id) }
                        .collectAsState(initial = emptyList())
                    BotonSecundarioGestion(
                        onClick = { modulosCursoId = contenido.id },
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo)
                    ) { Text("Administrar módulos (${modulosCurso.size})") }
                }


            }
        }
    }
}
