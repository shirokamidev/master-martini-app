package cl.duoc.mastermartini.presentation.gestion

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
internal fun <T> CuadriculaTarjetasGestion(
    registros: List<T>,
    claveRegistro: (T) -> String = { "" },
    tituloRegistro: (T) -> String = { "Registro" },
    onEditar: ((T) -> Unit)? = null,
    onEliminar: ((T) -> Unit)? = null,
    puedeGestionar: (T) -> Boolean = { true },
    contenido: @Composable (T) -> Unit
) {
    val configuracion = LocalConfiguration.current
    val densidad = LocalDensity.current
    val escala = densidad.fontScale
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val dosColumnas = configuracion.orientation == Configuration.ORIENTATION_LANDSCAPE &&
            escala <= 1.05f && maxWidth >= 652.dp
        val claves = registros.mapIndexed { indice, registro ->
            claveRegistro(registro).ifBlank { "registro:$indice" }
        }
        val identificador = claves.joinToString("|")
        val alturasNaturales = remember(identificador, dosColumnas, escala) { mutableStateMapOf<String, Int>() }
        @Composable fun tarjeta(registro: T, indice: Int, alturaFila: androidx.compose.ui.unit.Dp? = null) {
            val clave = claves[indice]
            key(clave) {
                CompositionLocalProvider(
                    LocalTarjetaFilaGestion provides alturaFila,
                    LocalRegistrarAlturaTarjetaGestion provides { altura: Int ->
                        if (dosColumnas && alturasNaturales[clave] != altura) alturasNaturales[clave] = altura
                    }
                ) {
                    TarjetaSeleccionableGestion(
                        clave = clave,
                        titulo = tituloRegistro(registro),
                        onEditar = if (puedeGestionar(registro)) onEditar?.let { editar -> { editar(registro) } } else null,
                        onEliminar = if (puedeGestionar(registro)) onEliminar?.let { eliminar -> { eliminar(registro) } } else null
                    ) { contenido(registro) }
                }
            }
        }
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (dosColumnas) {
                registros.chunked(2).forEachIndexed { fila, elementos ->
                    val primero = fila * 2
                    val alturasFila = elementos.indices.mapNotNull { desplazamiento ->
                        alturasNaturales[claves[primero + desplazamiento]]
                    }
                    val alturaFila = if (elementos.size == 2) {
                        alturasFila.maxOrNull()?.let { with(densidad) { it.toDp() } }
                    } else null
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f)) {
                            tarjeta(elementos[0], primero, alturaFila)
                        }
                        androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f)) {
                            if (elementos.size > 1) tarjeta(elementos[1], primero + 1, alturaFila)
                        }
                    }
                }
            } else {
                registros.forEachIndexed { indice, registro -> tarjeta(registro, indice) }
            }
        }
    }
}
