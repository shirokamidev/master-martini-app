package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity
import cl.duoc.mastermartini.domain.model.ResumenValoracionContenido
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.TextButton
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun ValoracionContenido(
    tipo: String,
    contenidoId: Int,
    usuarioId: Int,
    valoraciones: List<ValoracionContenidoEntity>,
    onGuardar: (Int) -> Unit,
    onEliminar: () -> Unit
) {
    val solicitarSesion = LocalRatingAuthGate.current
    val registro = valoraciones.firstOrNull { it.tipo == tipo && it.contenidoId == contenidoId && it.usuarioId == usuarioId }
    if (tipo == "VIDEO") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = {
                        if (usuarioId <= 0) solicitarSesion()
                        else if (registro?.puntuacion == 1) onEliminar() else onGuardar(1)
                    }) {
                        Icon(
                            Icons.Default.ThumbUp,
                            contentDescription = "Me gusta",
                            tint = if (registro?.puntuacion == 1) VerdePino else TextoSecundario
                        )
                    }
                    Text(ResumenValoracionContenido.reacciones(contenidoId, valoraciones, 1).toString(), color = VerdePino)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = {
                        if (usuarioId <= 0) solicitarSesion()
                        else if (registro?.puntuacion == -1) onEliminar() else onGuardar(-1)
                    }) {
                        Icon(
                            Icons.Default.ThumbDown,
                            contentDescription = "No me gusta",
                            tint = if (registro?.puntuacion == -1) VerdePino else TextoSecundario
                        )
                    }
                    Text(ResumenValoracionContenido.reacciones(contenidoId, valoraciones, -1).toString(), color = VerdePino)
                }
            }
            if (usuarioId <= 0) {
                TextButton(onClick = { solicitarSesion() }) {
                    Text("Inicia sesión", color = VerdePino, fontWeight = FontWeight.Bold)
                }
            }
        }
        return
    }

    val promedio = ResumenValoracionContenido.promedio(tipo, contenidoId, valoraciones)
    val cantidad = ResumenValoracionContenido.cantidad(tipo, contenidoId, valoraciones)
    var dialogoVisible by remember(contenidoId) { mutableStateOf(false) }
    FilaResumenValoracion(
        promedio = promedio,
        cantidad = cantidad,
        habilitado = true,
        onValorar = {
            if (usuarioId <= 0) solicitarSesion()
            else if (registro != null) onEliminar() else dialogoVisible = true
        },
        textoAccion = if (usuarioId == 0) "Inicia sesión" else if (registro != null) "Quitar" else "Valorar"
    )
    if (dialogoVisible) {
        var puntuacion by remember(dialogoVisible) { mutableIntStateOf(registro?.puntuacion ?: 0) }
        AlertDialog(
            properties = cl.duoc.mastermartini.ui.components.propiedadesDialogoAdaptable(),
            modifier = cl.duoc.mastermartini.ui.components.anchoDialogoAdaptable(),
            onDismissRequest = { dialogoVisible = false },
            containerColor = androidx.compose.ui.graphics.Color.White,
            title = { Text(if (tipo == "CURSO") "Valorar curso" else "Valorar receta", color = VerdePino) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Selecciona de 1 a 5 estrellas", color = TextoSecundario)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        (1..5).forEach { estrella ->
                            IconButton(onClick = { puntuacion = estrella }, modifier = Modifier.size(44.dp)) {
                                Icon(
                                    if (estrella <= puntuacion) Icons.Default.Star else Icons.Default.StarBorder,
                                    contentDescription = "$estrella estrellas",
                                    tint = DoradoCaramelo
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (puntuacion in 1..5) {
                        onGuardar(puntuacion)
                        dialogoVisible = false
                    }
                }, enabled = puntuacion in 1..5) {
                    Text("Guardar valoración", color = VerdePino)
                }
            },
            dismissButton = {
                TextButton(onClick = { dialogoVisible = false }) { Text("Cancelar", color = VerdePino) }
            }
        )
    }
}

@Composable
fun FilaResumenValoracion(
    promedio: Float,
    cantidad: Int,
    onValorar: () -> Unit,
    textoAccion: String = "Valorar",
    habilitado: Boolean = true
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.Top) {
            Icon(
                Icons.Default.Star,
                contentDescription = "Valoración media",
                tint = DoradoCaramelo,
                modifier = Modifier.size(20.dp).alinearPrimeraLinea(19.sp, 20.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = if (cantidad > 0) "${mostrarValoracion(promedio)}/5 · $cantidad valoraciones"
                    else "Todavía sin valoraciones",
                color = TextoSecundario,
                fontSize = EscalaTexto.detalle
            )
        }
        TextButton(onClick = onValorar, enabled = habilitado) {
            Text(textoAccion, color = VerdePino, fontWeight = FontWeight.Bold)
        }
    }
}
