package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.ScrollState
import android.content.res.Configuration
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import cl.duoc.mastermartini.ui.components.MensajeFormulario

internal enum class TipoAvisoGestion { ALTA, EDICION, ELIMINACION, SIN_CAMBIOS }

internal class EstadoAvisoGuardadoGestion {
    var revision by mutableIntStateOf(0)
        private set
    var mensaje by mutableStateOf("")
        private set
    var registroEditado by mutableStateOf<String?>(null)
        private set
    var registroCreado by mutableStateOf<String?>(null)
        private set
    var tipo by mutableStateOf(TipoAvisoGestion.ALTA)
        private set
    private var registroPendienteEliminacion: String? = null
    val eliminacionPendiente: Boolean get() = registroPendienteEliminacion != null
    private var registrosAntesAlta: Set<String> = emptySet()

    fun recordarRegistros(claves: List<String>) {
        if (mensaje.isBlank()) registrosAntesAlta = claves.toSet()
    }

    fun buscarNuevoRegistro(claves: List<String>): String? {
        if (tipo != TipoAvisoGestion.ALTA || mensaje.isBlank()) return null
        return claves.firstOrNull { it.isNotBlank() && it !in registrosAntesAlta }
    }

    fun mostrar(mensajeNuevo: String, registro: String?) {
        revision += 1
        mensaje = mensajeNuevo
        registroEditado = registro
        registroCreado = null
        tipo = if (mensajeNuevo == MENSAJE_SIN_CAMBIOS) TipoAvisoGestion.SIN_CAMBIOS else if (registro == null) TipoAvisoGestion.ALTA else TipoAvisoGestion.EDICION
        registroPendienteEliminacion = null
    }

    fun prepararEliminacion(registro: String) {
        registroPendienteEliminacion = registro
    }

    fun confirmarEliminacion(mensajeNuevo: String) {
        val registro = registroPendienteEliminacion ?: return
        mensaje = mensajeNuevo
        registroEditado = registro
        registroCreado = null
        tipo = TipoAvisoGestion.ELIMINACION
        registroPendienteEliminacion = null
    }

    fun asociarAlta(registro: String) {
        if (tipo == TipoAvisoGestion.ALTA && mensaje.isNotBlank()) {
            registroCreado = registro
        }
    }

    fun limpiar() {
        mensaje = ""
        registroEditado = null
        registroCreado = null
        registroPendienteEliminacion = null
        tipo = TipoAvisoGestion.ALTA
    }
}

internal data class ContextoDesplazamientoGestion(val desplazamiento: ScrollState, val origen: Offset)
internal val LocalDesplazamientoGestion = staticCompositionLocalOf<ContextoDesplazamientoGestion?> { null }
internal val LocalEstadoAvisoGuardadoGestion = staticCompositionLocalOf<EstadoAvisoGuardadoGestion?> { null }
internal val LocalAvisosTradicionalesGestion = staticCompositionLocalOf { false }

internal const val MENSAJE_SIN_CAMBIOS = "No se efectuaron cambios porque no modificaste el registro."

internal fun isManagementSaveSuccessful(mensaje: String): Boolean = mensaje == MENSAJE_SIN_CAMBIOS ||
    mensaje.startsWith("Contenido creado correctamente.") || mensaje.startsWith("Contenido actualizado correctamente.") ||
    mensaje.startsWith("Producto creado correctamente.") || mensaje.startsWith("Producto actualizado correctamente.") || mensaje in listOf(
    "Receta publicada en el recetario.",
    "Receta actualizada.",
    "Producto guardado correctamente.",
    "Producto creado correctamente.",
    "Producto actualizado correctamente.",
    "Cuenta creada correctamente.",
    "Cuenta actualizada correctamente.",
    "Punto de venta creado.",
    "Punto de venta actualizado.",
    "Contenido guardado correctamente.",
    "Contenido creado correctamente.",
    "Contenido actualizado correctamente."
)

@Composable
internal fun AvisoEliminacionGestion() {
    if (!LocalAvisosTradicionalesGestion.current) return
    val estado = LocalEstadoAvisoGuardadoGestion.current ?: return
    if (estado.mensaje.isNotBlank() && estado.tipo == TipoAvisoGestion.ELIMINACION) {
        val ubicacion = remember { BringIntoViewRequester() }
        LaunchedEffect(estado.mensaje, estado.registroEditado) {
            ubicacion.bringIntoView()
        }
        BoxWithConstraints(modifier = Modifier.fillMaxWidth().bringIntoViewRequester(ubicacion)) {
            val escala = LocalDensity.current.fontScale
            val dosColumnas = LocalDesplazamientoGestion.current != null &&
                LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE &&
                escala <= 1.20f && maxWidth >= (290f * escala.coerceAtMost(1.15f) * 2 + 12).dp
            if (dosColumnas) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(modifier = Modifier.weight(1f)) {
                        MensajeFormulario(estado.mensaje, correcto = true)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }
            } else {
                MensajeFormulario(estado.mensaje, correcto = true)
            }
        }
    }
}
