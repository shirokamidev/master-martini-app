package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.RojoEliminar
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoOcre
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
internal fun EncabezadoSeccionGestion(titulo: String, descripcion: String, cantidad: Int, mostrarDeslizamiento: Boolean = true) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("MASTER MARTINI · GESTIÓN", color = DoradoOcre, style = androidx.compose.material3.MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
        Text(titulo, color = VerdePino, style = androidx.compose.material3.MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(descripcion, color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
        if (mostrarDeslizamiento) {
            InstruccionSeleccionGestion("Toca una o varias tarjetas para seleccionarlas. Puedes editar una o borrar las seleccionadas con los botones inferiores.")
        }
        Text("$cantidad registros", color = VerdePino, style = androidx.compose.material3.MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
internal fun BotonCategoriasGestion(cantidad: Int, puedeGestionar: Boolean = true, onClick: () -> Unit) {
    val irArriba = LocalAbrirFormularioGestion.current
    Card(
        onClick = { onClick(); irArriba?.invoke() },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimensiones.radioBoton),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Category, contentDescription = null, tint = VerdePino)
            Column(modifier = Modifier.weight(1f)) {
                Text("Ver categorías", color = VerdePino, fontWeight = FontWeight.Bold)
                Text(if (puedeGestionar) "$cantidad disponibles · Crear, editar o eliminar" else "$cantidad disponibles · Solo consulta", color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = VerdePino)
        }
    }
}

@Composable
internal fun TarjetaCategoriaGestion(
    nombre: String,
    cantidad: Int,
    unidad: String,
    onEditar: () -> Unit,
    onEliminar: () -> Unit,
    claveAviso: String = "",
    mostrarAcciones: Boolean = true
) {
    val aviso = LocalEstadoAvisoGuardadoGestion.current
    val ubicacion = remember(claveAviso) { BringIntoViewRequester() }
    val usarDesplazamientoExterno = LocalDesplazamientoGestion.current != null
    LaunchedEffect(aviso?.mensaje, aviso?.registroCreado, aviso?.registroEditado, claveAviso) {
        if (!usarDesplazamientoExterno && aviso?.mensaje?.isNotBlank() == true &&
            ((aviso.tipo == TipoAvisoGestion.EDICION && aviso.registroEditado == claveAviso) ||
                (aviso.tipo == TipoAvisoGestion.ALTA && aviso.registroCreado == claveAviso))) {
            ubicacion.bringIntoView()
        }
    }
    PanelGestion {
        Row(
            modifier = Modifier.fillMaxWidth().bringIntoViewRequester(ubicacion),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                Icons.Default.Category,
                contentDescription = null,
                tint = VerdePino,
                modifier = Modifier.padding(top = 3.dp).size(24.dp)
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    nombre,
                    color = VerdePino,
                    fontWeight = FontWeight.Bold,
                    style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                    minLines = 1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text("$cantidad ${if (cantidad == 1 && unidad == "recetas") "receta" else unidad}", color = TextoSecundario, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }

        if (mostrarAcciones) Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            androidx.compose.material3.Button(
                onClick = onEditar,
                modifier = Modifier.weight(1f).heightIn(min = Dimensiones.altoBotonMinimo),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = VerdePino),
                shape = RoundedCornerShape(Dimensiones.radioBoton)
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White)
                Text("Editar", color = Color.White, modifier = Modifier.padding(start = 5.dp), maxLines = 1)
            }
            androidx.compose.material3.Button(
                onClick = { aviso?.prepararEliminacion(claveAviso); onEliminar() },
                modifier = Modifier.weight(1f).heightIn(min = Dimensiones.altoBotonMinimo),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = RojoEliminar),
                shape = RoundedCornerShape(Dimensiones.radioBoton)
            ) {
                Icon(Icons.Default.DeleteOutline, contentDescription = null, tint = Color.White)
                Text("Eliminar", color = Color.White, modifier = Modifier.padding(start = 5.dp), maxLines = 1)
            }
        }
    }
}

@Composable
internal fun BotonVolverGestion(texto: String, onClick: () -> Unit, hayCambios: Boolean = false) {
    RegistrarVolverGestion(onClick, hayCambios)
}

@Composable
internal fun BotonCancelarGestion(onClick: () -> Unit) {
    val volver = LocalAccionVolverGestion.current
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    androidx.compose.material3.TextButton(
        enabled = operaciones.isEmpty(),
        onClick = { if (volver?.disponible == true) volver.ejecutar() else onClick() },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Cancelar", color = VerdePino, fontWeight = FontWeight.Bold)
    }
}

@Composable
internal fun InstruccionSeleccionGestion(texto: String) {
    Text(texto, color = TextoSecundario,
        style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
}
