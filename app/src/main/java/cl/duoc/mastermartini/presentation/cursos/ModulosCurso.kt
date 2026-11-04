package cl.duoc.mastermartini.presentation.cursos

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.R
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity
import cl.duoc.mastermartini.presentation.contenido.ContenidoTecnicoViewModel
import cl.duoc.mastermartini.ui.components.RespuestaHapticaLocal
import cl.duoc.mastermartini.ui.components.alinearTextoConCasilla
import cl.duoc.mastermartini.ui.design.atoms.Checkbox
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun ModulosCurso(
    curso: ContenidoTecnicoEntity,
    usuarioId: Int,
    viewModel: ContenidoTecnicoViewModel,
    barraSuperior: @Composable () -> Unit = {},
    contenidoValoracion: @Composable () -> Unit = {},
    esFavorito: Boolean = false,
    onFavorito: (() -> Unit)? = null
) {
    val modulos by remember(curso.id) { viewModel.modulos(curso.id) }
        .collectAsState(initial = emptyList())
    val progreso by remember(usuarioId) { viewModel.progreso(usuarioId) }
        .collectAsState(initial = emptyList())
    val completados = progreso.filter { it.completado }.map { it.moduloId }.toSet()
    val completadosEnCurso = modulos.count { it.id in completados }
    var moduloSeleccionado by rememberSaveable(curso.id) { mutableIntStateOf(-1) }

    Column(
        modifier = Modifier.fillMaxSize().background(CremaMarfil)
            .verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        barraSuperior()
        EncabezadoModulosCurso(curso, completadosEnCurso, modulos.size, contenidoValoracion)
        ListaModulosCurso(
            modulos = modulos,
            completados = completados,
            seleccionado = moduloSeleccionado,
            mostrarDetalle = true,
            permiteProgreso = usuarioId > 0,
            esFavorito = esFavorito,
            onFavorito = onFavorito,
            onCambiarProgreso = { idModulo, activo ->
                viewModel.marcarModulo(usuarioId, idModulo, activo)
            },
            onSeleccionar = { indice ->
                moduloSeleccionado = if (moduloSeleccionado == indice) -1 else indice
            }
        )
    }
}

@Composable
private fun EncabezadoModulosCurso(curso: ContenidoTecnicoEntity, completados: Int, total: Int, contenidoValoracion: @Composable () -> Unit = {}) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("CURSO DEL ATELIER", fontWeight = FontWeight.Bold, color = DoradoCaramelo)
        Text(curso.titulo, fontSize = EscalaTexto.tituloSeccionAmplio, lineHeight = EspaciadoLineasTexto.linea29, fontWeight = FontWeight.Bold, fontFamily = Gotham, color = VerdePino)
        contenidoValoracion()
        Text(curso.descripcion, color = TextoSecundario)
        Text("$completados de $total módulos completados", fontWeight = FontWeight.Medium, color = VerdePino)
        LinearProgressIndicator(
            progress = { if (total == 0) 0f else completados.toFloat() / total },
            modifier = Modifier.fillMaxWidth(), color = VerdePino
        )
    }
}

@Composable
private fun ListaModulosCurso(
    modulos: List<ModuloCursoEntity>,
    completados: Set<Int>,
    seleccionado: Int,
    mostrarDetalle: Boolean,
    permiteProgreso: Boolean = false,
    esFavorito: Boolean = false,
    onFavorito: (() -> Unit)? = null,
    onCambiarProgreso: (Int, Boolean) -> Unit = { _, _ -> },
    onSeleccionar: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        modulos.forEachIndexed { indice, modulo ->
            val activo = seleccionado == indice
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onSeleccionar(indice) }.animateContentSize(),
                border = BorderStroke(if (activo) 2.dp else 1.dp, if (activo) VerdePino else BordeLino),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (modulo.id in completados) Icons.Default.CheckCircle else Icons.Default.PlayCircle,
                        contentDescription = null,
                        tint = if (modulo.id in completados) VerdePino else DoradoCaramelo,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Módulo ${modulo.orden}", color = TextoSecundario)
                        Text(modulo.titulo, fontWeight = FontWeight.Bold, color = TextoPrincipal)
                    }
                }
            }
            AnimatedVisibility(visible = mostrarDetalle && activo) {
                Column(modifier = Modifier.padding(top = 8.dp, bottom = 12.dp)) {
                    DetalleModuloCurso(
                        modulo = modulo,
                        permiteProgreso = permiteProgreso,
                        completado = modulo.id in completados,
                        esFavorito = esFavorito,
                        onFavorito = onFavorito,
                        onCambiarProgreso = { activo -> onCambiarProgreso(modulo.id, activo) }
                    )
                }
            }
        }
    }
}

@Composable
private fun DetalleModuloCurso(
    modulo: ModuloCursoEntity,
    permiteProgreso: Boolean,
    completado: Boolean,
    esFavorito: Boolean,
    onFavorito: (() -> Unit)?,
    onCambiarProgreso: (Boolean) -> Unit
) {
    val context = LocalContext.current
    val haptica = LocalHapticFeedback.current
    val vibracion = RespuestaHapticaLocal.current
    fun cambiarProgreso(nuevoEstado: Boolean) {
        if (vibracion) haptica.performHapticFeedback(HapticFeedbackType.LongPress)
        onCambiarProgreso(nuevoEstado)
    }
    val uri = if (modulo.videoUri.isNotBlank()) Uri.parse(modulo.videoUri)
        else Uri.parse("android.resource://${context.packageName}/${R.raw.video_ejemplo}")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Módulo ${modulo.orden}", color = DoradoCaramelo, fontWeight = FontWeight.Bold)
        Text(modulo.titulo, fontSize = EscalaTexto.tituloSeccion, color = VerdePino, fontWeight = FontWeight.Bold)
        Text(modulo.descripcion, color = TextoPrincipal)
        val imagenModulo = modulo.imagenUri.ifBlank {
            cl.duoc.mastermartini.data.local.room.ImagenesModulosIniciales.obtener(
                modulo.cursoId, modulo.orden
            )
        }
        Crossfade(targetState = modulo.id, label = "Video del módulo") {
            cl.duoc.mastermartini.ui.components.VideoConVistaPrevia(
                uri,
                imagenUri = imagenModulo,
                modifier = Modifier.fillMaxWidth().height(260.dp),
                esFavorito = esFavorito,
                onFavorito = onFavorito
            )
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, BordeLino),
            colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().clickable(enabled = permiteProgreso) {
                    cambiarProgreso(!completado)
                }.padding(12.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Checkbox(checked = completado, onCheckedChange = {
                    if (permiteProgreso) cambiarProgreso(it)
                }, enabled = permiteProgreso)
                Column(modifier = Modifier.weight(1f).alinearTextoConCasilla(24.sp, 48.dp)) {
                    Text("Marcar módulo como completado", color = TextoPrincipal, lineHeight = EspaciadoLineasTexto.linea24)
                    Text(
                        if (permiteProgreso) "El avance queda guardado en tu cuenta."
                        else "Inicia sesión para guardar tu progreso.",
                        color = TextoSecundario
                    )
                }
            }
        }
        AnimatedVisibility(visible = completado) {
            cl.duoc.mastermartini.ui.components.MensajeFormulario("¡Módulo completado! Puedes seguir con el siguiente.", correcto = true)
        }
    }
}

@Preview(name = "Curso en celular", showBackground = true, widthDp = 360, heightDp = 680)
@Composable
private fun VistaPreviaCursoCelular() {
    Column(modifier = Modifier.padding(16.dp)) {
        EncabezadoModulosCurso(
            ContenidoTecnicoEntity(tipo = "CURSO", titulo = "Fundamentos de chocolatería",
                categoria = "Chocolatería", descripcion = "Aprende paso a paso las técnicas esenciales.",
                duracionMinutos = 60, dificultad = "Básica"),
            completados = 2,
            total = 6
        )
    }
}

@Preview(name = "Curso en tableta", showBackground = true, widthDp = 880, heightDp = 460)
@Composable
private fun VistaPreviaCursoTableta() {
    Row(modifier = Modifier.padding(16.dp)) {
        Column(modifier = Modifier.weight(1f)) {
            EncabezadoModulosCurso(
                ContenidoTecnicoEntity(tipo = "CURSO", titulo = "Bollería y masas laminadas",
                    categoria = "Bollería", descripcion = "Técnicas para mejorar la producción.",
                    duracionMinutos = 90, dificultad = "Media"),
                completados = 3,
                total = 6
            )
        }
    }
}
