package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

internal data class RegistroSeleccionadoGestion(
    val clave: String,
    val titulo: String,
    val editar: (() -> Unit)?,
    val borrar: (() -> Unit)?
)

internal class ManagementDeleteSelectionState {
    var registros by mutableStateOf<Map<String, RegistroSeleccionadoGestion>>(emptyMap())
        private set

    val cantidad: Int get() = registros.size
    val haySeleccion: Boolean get() = registros.isNotEmpty()
    val puedeEditar: Boolean get() = registros.size == 1 && registros.values.first().editar != null
    val puedeBorrar: Boolean get() = registros.isNotEmpty() && registros.values.all { it.borrar != null }

    fun estaSeleccionado(clave: String): Boolean = clave in registros

    fun seleccionar(clave: String, titulo: String, onEditar: (() -> Unit)?, onBorrar: (() -> Unit)?) {
        registros = if (clave in registros) registros - clave else
            registros + (clave to RegistroSeleccionadoGestion(clave, titulo, onEditar, onBorrar))
    }

    fun editar() {
        val accion = registros.values.singleOrNull()?.editar
        clear()
        accion?.invoke()
    }

    fun borrar(confirmacion: ConfirmacionEliminacionGestion) {
        val seleccionados = registros.values.toList()
        if (seleccionados.isEmpty() || seleccionados.any { it.borrar == null }) return
        val cantidad = seleccionados.size
        val titulo = if (cantidad == 1) seleccionados.first().titulo else "$cantidad elementos seleccionados"
        val clave = if (cantidad == 1) seleccionados.first().clave else "seleccion-multiple"
        val accion: () -> Unit = {
            seleccionados.forEach { it.borrar?.invoke() }
            clear()
        }
        confirmacion.solicitar(clave, titulo, accion)
    }

    fun clear() { registros = emptyMap() }
}

internal val LocalManagementDeleteSelection = compositionLocalOf<ManagementDeleteSelectionState?> { null }
