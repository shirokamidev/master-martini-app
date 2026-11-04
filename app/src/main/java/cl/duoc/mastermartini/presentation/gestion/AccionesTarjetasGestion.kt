package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.clickable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.RojoEliminar
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

internal class AccionCrearGestion {
    var etiqueta by mutableStateOf<String?>(null)
        private set
    private var crear: (() -> Unit)? = null
    fun registrar(etiquetaNueva: String?, accion: (() -> Unit)?) {
        etiqueta = etiquetaNueva
        crear = accion
    }
    fun ejecutar() { crear?.invoke() }
}
internal val LocalAccionCrearGestion = compositionLocalOf<AccionCrearGestion?> { null }
internal val LocalAbrirFormularioGestion = compositionLocalOf<(() -> Unit)?> { null }

@Composable
internal fun RegistrarCrearGestion(etiqueta: String, visible: Boolean = true, accion: () -> Unit) {
    val estado = LocalAccionCrearGestion.current
    SideEffect { estado?.registrar(if (visible) etiqueta else null, if (visible) accion else null) }
}

@Composable
internal fun FabCrearGestion(accion: AccionCrearGestion, alEjecutar: () -> Unit = {}) {
    val etiqueta = accion.etiqueta ?: return
    FloatingActionButton(
        onClick = { alEjecutar(); accion.ejecutar() },
        modifier = Modifier.size(44.dp),
        containerColor = VerdePino,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.Default.Add, contentDescription = etiqueta, modifier = Modifier.size(22.dp))
    }
}

internal data class EliminacionSolicitada(
    val clave: String,
    val titulo: String,
    val accion: () -> Unit
)

internal class ConfirmacionEliminacionGestion(private val alcance: CoroutineScope) {
    val snackbar = SnackbarHostState()
    var confirmacion by mutableStateOf<EliminacionSolicitada?>(null)
        private set
    fun solicitar(clave: String, titulo: String, eliminar: () -> Unit) {
        confirmacion = EliminacionSolicitada(clave, titulo, eliminar)
    }
    fun cancelar() { confirmacion = null }
    fun confirmar() {
        val solicitud = confirmacion ?: return
        confirmacion = null
        solicitud.accion()
        if (solicitud.clave.startsWith("quitar:") ||
            solicitud.clave.startsWith("cerrar-consulta:") ||
            solicitud.clave.startsWith("aviso:")) {
            alcance.launch {
                mostrarAviso(
                    when {
                        solicitud.clave.startsWith("quitar:") -> "Elemento quitado correctamente"
                        solicitud.clave.startsWith("cerrar-consulta:") -> "Consulta cerrada correctamente"
                        else -> "Eliminado correctamente"
                    }
                )
            }
        }
    }
    suspend fun mostrarAviso(mensaje: String) {
        snackbar.currentSnackbarData?.dismiss()
        snackbar.showSnackbar(mensaje, duration = SnackbarDuration.Short)
    }
}
internal val LocalConfirmacionEliminacionGestion = compositionLocalOf<ConfirmacionEliminacionGestion?> { null }
internal val LocalTarjetaSeleccionadaGestion = compositionLocalOf { false }

internal class AccionEliminarEdicionGestion {
    var disponible by mutableStateOf(false)
        private set
    private var borrar: (() -> Unit)? = null
    fun registrar(accion: (() -> Unit)?) {
        borrar = accion
        disponible = accion != null
    }
    fun ejecutar() { borrar?.invoke() }
}

internal val LocalAccionEliminarEdicionGestion = compositionLocalOf<AccionEliminarEdicionGestion?> { null }

@Composable
internal fun BotonEliminarEdicionGestion(
    clave: String,
    titulo: String,
    etiqueta: String,
    alEliminar: () -> Unit,
    alSalir: () -> Unit
) {
    val estado = LocalAccionEliminarEdicionGestion.current
    val confirmacion = LocalConfirmacionEliminacionGestion.current
    val accionActual by rememberUpdatedState {
        if (confirmacion != null) {
            confirmacion.solicitar(clave, titulo) { alEliminar(); alSalir() }
        } else {
            alEliminar()
            alSalir()
        }
    }
    DisposableEffect(estado, clave) {
        estado?.registrar { accionActual() }
        onDispose { estado?.registrar(null) }
    }
}

@Composable
internal fun FabEliminarEdicionGestion(accion: AccionEliminarEdicionGestion) {
    if (!accion.disponible) return
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    FloatingActionButton(
        onClick = { if (operaciones.isEmpty()) accion.ejecutar() },
        modifier = Modifier.size(44.dp),
        containerColor = RojoEliminar,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        if (TipoOperacionGestion.ELIMINAR in operaciones) {
            cl.duoc.mastermartini.ui.components.IndicadorOperacion()
        } else {
            Icon(Icons.Default.DeleteOutline, contentDescription = "Eliminar registro", modifier = Modifier.size(22.dp))
        }
    }
}

internal class AccionVolverGestion {
    var confirmarSalida by mutableStateOf(false)
        private set
    var hayCambios by mutableStateOf(false)
    var disponible by mutableStateOf(false)
        private set
    private var volver: (() -> Unit)? = null
    fun registrar(accion: (() -> Unit)?) {
        volver = accion
        disponible = accion != null
    }
    fun ejecutar() {
        if (hayCambios) confirmarSalida = true else volver?.invoke()
    }
    fun descartar() {
        confirmarSalida = false
        volver?.invoke()
    }
    fun seguirEditando() { confirmarSalida = false }
}
internal val LocalAccionVolverGestion = compositionLocalOf<AccionVolverGestion?> { null }

@Composable
internal fun RegistrarVolverGestion(onVolver: () -> Unit, hayCambios: Boolean = false) {
    val accion = LocalAccionVolverGestion.current
    val accionActual by rememberUpdatedState(onVolver)
    SideEffect { accion?.hayCambios = hayCambios }
    DisposableEffect(accion) {
        accion?.registrar { accionActual() }
        onDispose { accion?.registrar(null) }
    }
}

@Composable
internal fun FabVolverGestion(accion: AccionVolverGestion, alEjecutar: () -> Unit = {}) {
    if (!accion.disponible) return
    val irAlInicio = LocalAbrirFormularioGestion.current
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    FloatingActionButton(
        onClick = { if (operaciones.isEmpty()) { alEjecutar(); accion.ejecutar(); irAlInicio?.invoke() } },
        modifier = Modifier.size(44.dp),
        containerColor = DoradoCaramelo,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Volver", modifier = Modifier.size(22.dp))
    }
}

@Composable
internal fun TarjetaSeleccionableGestion(
    clave: String,
    titulo: String,
    onEditar: (() -> Unit)?,
    onEliminar: (() -> Unit)?,
    contenido: @Composable () -> Unit
) {
    val seleccion = LocalManagementDeleteSelection.current
    val activa = seleccion?.estaSeleccionado(clave) == true
    Box(
        modifier = Modifier.fillMaxWidth()
            .clickable(enabled = onEditar != null || onEliminar != null) {
                seleccion?.seleccionar(clave, titulo, onEditar, onEliminar)
            }
    ) {
        CompositionLocalProvider(
            LocalTarjetaSeleccionadaGestion provides activa
        ) { contenido() }
    }
}

@Composable
internal fun FabEditarSeleccionGestion(seleccion: ManagementDeleteSelectionState, alEditar: () -> Unit = {}) {
    if (!seleccion.puedeEditar) return
    FloatingActionButton(
        onClick = { seleccion.editar(); alEditar() },
        modifier = Modifier.size(44.dp),
        containerColor = VerdePino,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.Default.Edit, contentDescription = "Editar registro seleccionado", modifier = Modifier.size(22.dp))
    }
}

@Composable
internal fun FabBorrarSeleccionGestion(seleccion: ManagementDeleteSelectionState, confirmacion: ConfirmacionEliminacionGestion) {
    if (!seleccion.puedeBorrar) return
    FloatingActionButton(
        onClick = { seleccion.borrar(confirmacion) },
        modifier = Modifier.size(44.dp),
        containerColor = RojoEliminar,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.Default.DeleteOutline, contentDescription = if (seleccion.cantidad > 1) "Eliminar ${seleccion.cantidad} registros seleccionados" else "Eliminar registro seleccionado", modifier = Modifier.size(22.dp))
    }
}

@Composable
internal fun FabDeseleccionarGestion(seleccion: ManagementDeleteSelectionState) {
    if (!seleccion.haySeleccion) return
    FloatingActionButton(
        onClick = seleccion::clear,
        modifier = Modifier.size(44.dp),
        containerColor = DoradoCaramelo,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.Default.Close, contentDescription = "Deseleccionar tarjetas", modifier = Modifier.size(22.dp))
    }
}
