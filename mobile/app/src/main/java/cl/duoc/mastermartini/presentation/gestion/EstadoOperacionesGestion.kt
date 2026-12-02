package cl.duoc.mastermartini.presentation.gestion

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal enum class TipoOperacionGestion {
    GUARDAR,
    ELIMINAR,
    AGREGAR,
    RESPONDER,
    CERRAR
}

internal object EstadoOperacionesGestion {
    private val _operaciones = MutableStateFlow<List<TipoOperacionGestion>>(emptyList())
    val operaciones = _operaciones.asStateFlow()
    private val turno = Mutex()

    fun ejecutar(
        alcance: CoroutineScope,
        tipo: TipoOperacionGestion,
        alError: (Exception) -> Unit,
        accion: suspend CoroutineScope.() -> Unit
    ): Job {
        return alcance.launch(start = CoroutineStart.UNDISPATCHED) {
            _operaciones.update { it + tipo }
            try {
                turno.withLock {
                    accion()
                }
            } catch (cancelacion: CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                alError(error)
            } finally {
                _operaciones.update { it - tipo }
            }
        }
    }
}

internal fun CoroutineScope.lanzarOperacionGestion(
    tipo: TipoOperacionGestion,
    alError: (Exception) -> Unit,
    accion: suspend CoroutineScope.() -> Unit
): Job {
    return EstadoOperacionesGestion.ejecutar(this, tipo, alError, accion)
}

internal fun mensajeFormularioGestion(hayErroresCampos: Boolean, mensaje: String): String {
    if (hayErroresCampos) {
        return cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
    }
    if (mensaje.isNotBlank() && mensaje != MENSAJE_SIN_CAMBIOS &&
        mensaje != cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES &&
        mensaje != "Revisa los campos señalados." &&
        !cl.duoc.mastermartini.ui.components.esMensajeCorrecto(mensaje)) {
        return mensaje
    }
    return ""
}

internal fun mensajeErrorEliminacion(error: Throwable, recurso: String): String {
    val detalle = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "Inténtalo nuevamente.")
    return "No se pudo eliminar $recurso. $detalle"
}
