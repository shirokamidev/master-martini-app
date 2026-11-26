package cl.duoc.mastermartini.presentation.gestion

import cl.duoc.mastermartini.ui.components.IndicadorOperacion
import androidx.activity.compose.BackHandler
import cl.duoc.mastermartini.ui.components.dismissProfilePhotoEditOnOutsideTouch
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.TextButton
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.RojoEliminar


@Composable
fun GestionScreen(
    seccionInicial: String = "Resumen",
    onCerrarSesion: () -> Unit,
    onNotificationsClick: () -> Unit,
    onVerPaginaPublica: () -> Unit,
    onSeccionCambiada: (String) -> Unit = {},
    onCambiarContrasena: () -> Unit = {},
    onEliminarCuenta: () -> Unit = {}
) {
    val context = LocalContext.current.applicationContext
    val gestionViewModel: GestionViewModel = viewModel(factory = GestionViewModelFactory(context))
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context))
    val cuenta by gestionViewModel.usuarioActual.collectAsState(initial = null)
    val usuarios by gestionViewModel.usuarios.collectAsState(initial = emptyList())
    val productos by gestionViewModel.productos.collectAsState(initial = emptyList())
    val recetas by gestionViewModel.recetas.collectAsState(initial = emptyList())
    val contenidosTecnicos by gestionViewModel.contenidosTecnicos.collectAsState(initial = emptyList())
    val categorias by gestionViewModel.categorias.collectAsState(initial = emptyList())
    val puntosVenta by gestionViewModel.puntosVenta.collectAsState(initial = emptyList())
    val productosEmpresa by gestionViewModel.productosEmpresa.collectAsState(initial = emptyList())
    val mensaje by gestionViewModel.mensaje.collectAsState()
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    val ocupado = operaciones.isNotEmpty()
    val erroresCampos by gestionViewModel.erroresCampos.collectAsState()
    val rol = cuenta?.tipoCuenta ?: ""
    val opciones = if (rol == "ADMIN") {
        listOf(
            "Resumen", "Recetas", "Cursos", "Videos", "Productos", "Usuarios",
            "Empresas", "Puntos de venta", "Productos por empresa", "Novedades", "Consultas", "Mi cuenta"
        )
    } else if (rol == "CHEF_INTERNO") {
        listOf("Resumen", "Recetas", "Cursos", "Videos", "Mi cuenta")
    } else if (rol == "MARKETING") {
        listOf("Resumen", "Recetas", "Cursos", "Videos", "Novedades", "Mi cuenta")
    } else {
        emptyList()
    }
    var seccion by rememberSaveable(seccionInicial) { mutableStateOf(seccionInicial) }
    var menuAbierto by remember { mutableStateOf(false) }
    val desplazamiento = rememberScrollState()
    val photoEditState = remember(cuenta?.id) { cl.duoc.mastermartini.ui.components.ProfilePhotoEditState() }
    val seleccionBorrado = remember { ManagementDeleteSelectionState() }
    val avisoGuardado = remember { EstadoAvisoGuardadoGestion() }
    val accionCrear = remember { AccionCrearGestion() }
    val accionVolver = remember { AccionVolverGestion() }
    val accionEliminarEdicion = remember { AccionEliminarEdicionGestion() }
    val alcanceConfirmacion = rememberCoroutineScope()
    val irAlInicio: () -> Unit = { alcanceConfirmacion.launch { desplazamiento.scrollTo(0) } }
    val confirmacionEliminacion = remember(alcanceConfirmacion) { ConfirmacionEliminacionGestion(alcanceConfirmacion) }
    var origenContenido by remember { mutableStateOf(Offset.Zero) }
    val seccionActual = if (seccion in opciones) seccion else opciones.firstOrNull() ?: "Resumen"
    var refrescando by remember { mutableStateOf(false) }
    var revisionFormulario by remember { mutableIntStateOf(0) }
    var contenidoPreparado by remember(seccionActual, revisionFormulario) { mutableStateOf(false) }
    LaunchedEffect(seccionActual, revisionFormulario) {
        delay(260)
        contenidoPreparado = true
    }
    LaunchedEffect(avisoGuardado.revision) {
        if (avisoGuardado.tipo == TipoAvisoGestion.ALTA && avisoGuardado.mensaje.isNotBlank()) {
            desplazamiento.scrollTo(0)
        }
        val texto = avisoGuardado.mensaje
        if (texto.isNotBlank() && avisoGuardado.tipo != TipoAvisoGestion.ELIMINACION &&
            seccionActual != "Consultas") {
            delay(100)
            confirmacionEliminacion.mostrarAviso(
                mensaje = if (texto == MENSAJE_SIN_CAMBIOS) MENSAJE_SIN_CAMBIOS else texto
                    .replace("Receta publicada en el recetario.", "Receta creada.")
                    .replace("Módulo agregado. Puedes editar su contenido.", "Módulo creado.")
                    .removeSuffix(" correctamente.")
                    .removeSuffix("."),
            )
        }
    }
    LaunchedEffect(refrescando) {
        if (refrescando) {
            cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion.obtener(context).invalidationTracker.refreshAsync()
            gestionViewModel.limpiarMensaje()
            revisionFormulario += 1
            desplazamiento.scrollTo(0)
            delay(400)
            refrescando = false
        }
    }
    LaunchedEffect(mensaje) {
        if (mensaje in listOf("Categoría eliminada.", "Receta eliminada.", "Producto eliminado.", "Usuario eliminado.", "Punto de venta eliminado.", "Producto retirado de la empresa.")) {
            avisoGuardado.confirmarEliminacion(mensaje)
            confirmacionEliminacion.mostrarAviso("Eliminado correctamente")
        } else if (mensaje.contains("no puedes eliminar", ignoreCase = true) ||
            mensaje.contains("no se puede eliminar", ignoreCase = true) ||
            mensaje.startsWith("No se pudo eliminar", ignoreCase = true)) {
            confirmacionEliminacion.mostrarAviso(mensaje)
        }
    }
    LaunchedEffect(seccionActual) {
        seleccionBorrado.clear()
        avisoGuardado.limpiar()
        desplazamiento.scrollTo(0)
    }

    BackHandler(enabled = ocupado || (accionVolver.disponible && !menuAbierto && confirmacionEliminacion.confirmacion == null)) {
        if (!ocupado) accionVolver.ejecutar()
    }
    MenuLateralGestion(
        opciones = opciones,
        seleccionada = seccionActual,
        nombreUsuario = cuenta?.nombre.orEmpty(),
        abierto = menuAbierto,
        onCerrarMenu = { menuAbierto = false },
        onSeleccionar = { nuevaSeccion ->
            accionCrear.registrar(null, null)
            seccion = nuevaSeccion
            onSeccionCambiada(nuevaSeccion)
            menuAbierto = false
            gestionViewModel.limpiarMensaje()
            avisoGuardado.limpiar()
        },
        onExplorar = {
            menuAbierto = false
            onVerPaginaPublica()
        },
        onNotificationsClick = onNotificationsClick,
        onCerrarSesion = onCerrarSesion,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CremaMarfil)
        ) {
            BarraSuperiorGestion(
                onMenuClick = { if (!ocupado) { seleccionBorrado.clear(); menuAbierto = true } },
                onNotificationsClick = onNotificationsClick,
                onCerrarSesion = onCerrarSesion
            )
            Box(
                modifier = Modifier.fillMaxSize()
                    .onGloballyPositioned { origenContenido = it.positionInWindow() }
                    .let { if (seccionActual == "Mi cuenta") it.dismissProfilePhotoEditOnOutsideTouch(photoEditState) else it }
                    .pointerInput(seleccionBorrado) {
                        awaitPointerEventScope {
                            while (true) {
                                val evento = awaitPointerEvent(PointerEventPass.Initial)
                                val cambio = evento.changes.firstOrNull { it.changedToDownIgnoreConsumed() }
                                if (cambio != null && avisoGuardado.mensaje.isNotBlank()) {
                                    avisoGuardado.limpiar()
                                }

                            }
                        }
                    }
            ) {
            val pantallaCargando = refrescando || !contenidoPreparado
            cl.duoc.mastermartini.ui.components.RecargaContenido(
                refrescando = refrescando,
                habilitado = !pantallaCargando && !ocupado,
                onActualizar = { refrescando = true },
                modifier = Modifier.fillMaxSize()
            ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(if (pantallaCargando) 0f else 1f)
                    .imePadding()
                    .verticalScroll(desplazamiento)
                    .pointerInput(ocupado) {
                        if (ocupado) {
                            awaitPointerEventScope {
                                while (true) {
                                    val evento = awaitPointerEvent(PointerEventPass.Initial)
                                    evento.changes.forEach { it.consume() }
                                }
                            }
                        }
                    }
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                val usuario = cuenta
                if (usuario == null || !cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(usuario.tipoCuenta)) {
                    Text("Este panel está reservado para administración.", color = VerdePino)
                } else {
                    val datos = DatosGestion(
                        usuario, usuarios, productos, recetas, contenidosTecnicos, categorias,
                        puntosVenta, productosEmpresa
                    )
                    CompositionLocalProvider(
                        LocalManagementDeleteSelection provides seleccionBorrado,
                        LocalAvisosTradicionalesGestion provides false,
                        LocalAccionCrearGestion provides accionCrear,
                        LocalAbrirFormularioGestion provides irAlInicio,
                        LocalAccionVolverGestion provides accionVolver,
                        LocalAccionEliminarEdicionGestion provides accionEliminarEdicion,
                        LocalConfirmacionEliminacionGestion provides confirmacionEliminacion,
                        LocalErroresGestion provides erroresCampos,
                        LocalLimpiarErrorGestion provides gestionViewModel::limpiarErrorCampo,
                        LocalMensajeGestion provides mensaje,
                        LocalEstadoAvisoGuardadoGestion provides avisoGuardado,
                        LocalDesplazamientoGestion provides if (seccionActual in listOf("Novedades", "Consultas", "Mi cuenta", "Resumen")) null
                            else ContextoDesplazamientoGestion(desplazamiento, origenContenido)
                    ) {
                        androidx.compose.runtime.key(seccionActual, revisionFormulario) {
                        when (seccionActual) {
                            "Resumen" -> ResumenGestion(datos) { nuevaSeccion ->
                                accionCrear.registrar(null, null)
                                seccion = nuevaSeccion
                                onSeccionCambiada(nuevaSeccion)
                            }
                            "Recetas" -> GestionRecetas(datos, gestionViewModel)
                            "Cursos" -> GestionContenidoTecnico(datos, "CURSO")
                            "Videos" -> GestionContenidoTecnico(datos, "VIDEO")
                            "Novedades" -> GestionNovedades(datos, gestionViewModel)
                            "Consultas" -> GestionConsultas()
                            "Productos" -> GestionProductos(datos, gestionViewModel)
                            "Usuarios" -> GestionUsuarios(datos, gestionViewModel, soloEmpresas = false)
                            "Empresas" -> GestionUsuarios(datos, gestionViewModel, soloEmpresas = true)
                            "Puntos de venta" -> GestionPuntosVenta(datos, gestionViewModel)
                            "Productos por empresa" -> GestionProductosEmpresa(datos, gestionViewModel)
                            "Mi cuenta" -> PerfilGestion(
                                datos, contenidoViewModel, onCambiarContrasena, onEliminarCuenta, photoEditState
                            )
                        }
                        }
                    }
                }
            }
            }
            if (pantallaCargando) {
                cl.duoc.mastermartini.ui.components.PantallaCarga(
                    modifier = Modifier.fillMaxSize(),
                    onDismiss = { refrescando = false; contenidoPreparado = true }
                )
            }
            Box(
                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                    .padding(start = 16.dp, end = 20.dp, bottom = 20.dp)
            ) {
                SnackbarHost(
                    hostState = confirmacionEliminacion.snackbar,
                    modifier = Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(end = 52.dp)
                ) { datos ->
                    val errorAviso = datos.visuals.message == MENSAJE_SIN_CAMBIOS ||
                        datos.visuals.message.contains("no puedes eliminar", true) ||
                        datos.visuals.message.contains("no se puede eliminar", true) ||
                        datos.visuals.message.contains("contiene", true) ||
                        datos.visuals.message.contains("cámbialos de categoría", true) ||
                        datos.visuals.message.contains("no tienes permisos", true) ||
                        datos.visuals.message.startsWith("No se pudo", true) ||
                        datos.visuals.message.startsWith("No fue posible", true) ||
                        datos.visuals.message.contains("No se pudieron", true)
                    Surface(
                        modifier = Modifier.fillMaxWidth()
                            .pointerInput(datos) {
                                var desplazamientoHorizontal = 0f
                                detectHorizontalDragGestures(
                                    onDragEnd = {
                                        if (kotlin.math.abs(desplazamientoHorizontal) > 45f) datos.dismiss()
                                        desplazamientoHorizontal = 0f
                                    },
                                    onHorizontalDrag = { _, movimiento ->
                                        desplazamientoHorizontal += movimiento
                                    }
                                )
                            }.border(1.dp,
                            if (errorAviso) RojoEliminar else VerdePino,
                            RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        color = if (errorAviso)
                            Color(0xFFFFE7E7) else Color(0xFFE3F3E9),
                        shadowElevation = 5.dp
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp).padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(if (errorAviso) Icons.Default.ErrorOutline
                                else Icons.Default.CheckCircle, contentDescription = null,
                                tint = if (errorAviso) RojoEliminar else VerdePino)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = datos.visuals.message,
                                modifier = Modifier.weight(1f),
                                maxLines = 6,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                                style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
                                color = if (errorAviso) RojoEliminar else VerdePino,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                if (!pantallaCargando) {
                    Column(modifier = Modifier.align(Alignment.BottomEnd),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        horizontalAlignment = Alignment.End) {
                        if (ocupado) {
                            if (operaciones.any { it == TipoOperacionGestion.ELIMINAR || it == TipoOperacionGestion.AGREGAR }) {
                                val eliminando = operaciones.contains(TipoOperacionGestion.ELIMINAR)
                                androidx.compose.material3.Surface(
                                    modifier = Modifier.size(44.dp),
                                    shape = androidx.compose.foundation.shape.CircleShape,
                                    color = if (eliminando) RojoEliminar else VerdePino
                                ) {
                                    Box(contentAlignment = Alignment.Center) { IndicadorOperacion() }
                                }
                            }
                        } else {
                            FabDeseleccionarGestion(seleccionBorrado)
                            FabBorrarSeleccionGestion(seleccionBorrado, confirmacionEliminacion)
                            FabEditarSeleccionGestion(seleccionBorrado) { irAlInicio() }
                            FabEliminarEdicionGestion(accionEliminarEdicion)
                            if (accionCrear.etiqueta != null) FabCrearGestion(accionCrear) { seleccionBorrado.clear(); irAlInicio() }
                            FabVolverGestion(accionVolver) { seleccionBorrado.clear() }
                        }
                    }
                }
            }
            if (accionVolver.confirmarSalida) {
                AlertDialog(
                    onDismissRequest = accionVolver::seguirEditando,
                    title = { Text("Cambios sin guardar", color = VerdePino, fontWeight = FontWeight.Bold) },
                    text = { Text("Tienes cambios sin guardar. ¿Quieres seguir editando para conservarlos o descartarlos y regresar?") },
                    confirmButton = {
                        Button(onClick = accionVolver::descartar,
                            colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar)) {
                            Text("Descartar cambios", color = Color.White)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = accionVolver::seguirEditando) {
                            Text("Seguir editando", color = VerdePino)
                        }
                    },
                    containerColor = CremaMarfil,
                    shape = RoundedCornerShape(20.dp)
                )
            }
            val eliminacionPendiente = confirmacionEliminacion.confirmacion
            if (eliminacionPendiente != null) {
                androidx.compose.ui.window.Dialog(onDismissRequest = confirmacionEliminacion::cancelar) {
                    Surface(shape = RoundedCornerShape(20.dp), color = CremaMarfil,
                        modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.fillMaxWidth().padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(18.dp)) {
                            Text(when {
                                eliminacionPendiente.clave.startsWith("cerrar-consulta:") -> "¿Cerrar esta consulta?"
                                eliminacionPendiente.clave.startsWith("quitar:") -> "¿Quitar este elemento?"
                                eliminacionPendiente.clave == "seleccion-multiple" -> "¿Eliminar los elementos seleccionados?"
                                eliminacionPendiente.clave.startsWith("aviso:") -> "¿Eliminar esta novedad?"
                                else -> "¿Eliminar este registro?"
                            }, style = androidx.compose.material3.MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold, color = VerdePino)
                            Text(when {
                                eliminacionPendiente.clave == "seleccion-multiple" ->
                                    "¿Seguro que quieres eliminar los elementos seleccionados? Esta acción es permanente y no se podrán recuperar."
                                eliminacionPendiente.clave.startsWith("cerrar-consulta:") ->
                                    "¿Seguro que quieres cerrar esta consulta? No podrás responderla después."
                                eliminacionPendiente.clave.startsWith("quitar:") ->
                                    "¿Seguro que quieres quitar el elemento seleccionado? El cambio se aplicará al guardar."
                                eliminacionPendiente.clave.startsWith("aviso:") ->
                                    "¿Seguro que quieres eliminar la publicación seleccionada? No se podrá recuperar."
                                else ->
                                    "¿Seguro que quieres eliminar el elemento seleccionado? Esta acción es permanente y no se podrá recuperar."
                            }, color = cl.duoc.mastermartini.ui.theme.TextoSecundario,
                                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
                            Button(onClick = confirmacionEliminacion::confirmar,
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar)) {
                                Text(when {
                                    eliminacionPendiente.clave.startsWith("cerrar-consulta:") -> "Cerrar consulta"
                                    eliminacionPendiente.clave.startsWith("quitar:") -> "Quitar elemento"
                                    else -> "Eliminar definitivamente"
                                }, color = Color.White)
                            }
                            TextButton(onClick = confirmacionEliminacion::cancelar,
                                modifier = Modifier.fillMaxWidth()) {
                                Text("Cancelar", color = VerdePino, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            }
        }
    }
}
