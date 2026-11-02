package cl.duoc.mastermartini.presentation.perfil

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.ui.components.OpcionSeleccion
import cl.duoc.mastermartini.ui.design.atoms.BotonAccion
import cl.duoc.mastermartini.ui.design.atoms.TituloSeccion
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InteresesPerfil(usuario: UsuarioEntity, viewModel: ContenidoViewModel) {
    val areas = cl.duoc.mastermartini.ui.components.recordarInteresesDisponibles()
    val tamanos = listOf("Emprendimiento", "Pequeño", "Mediano", "Grande")
    var tamano by remember(usuario.id) { mutableStateOf(usuario.tamanoNegocio) }
    var intereses by remember(usuario.id, usuario.interesesContenido) {
        mutableStateOf(usuario.interesesContenido.split(",").map { it.trim() }.filter { it.isNotBlank() }.toSet())
    }
    var guardado by remember(usuario.id) { mutableStateOf(false) }
    var procesando by remember(usuario.id) { mutableStateOf(false) }
    var errorOperacion by remember(usuario.id) { mutableStateOf("") }
    var sinCambios by remember(usuario.id) { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimensiones.radioTarjeta),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(Dimensiones.margenPantalla),
            verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
        ) {
            TituloSeccion("Tus intereses gastronómicos")
            Text("Sigue categorías para recibir avisos de nuevos productos, recetas, cursos, videos y actualizaciones de sus módulos.", color = TextoSecundario)
            Text("Tamaño aproximado del negocio")
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                tamanos.forEach { opcion ->
                    OpcionSeleccion(selected = tamano == opcion, onClick = { tamano = opcion; guardado = false; sinCambios = false }, label = { Text(opcion) })
                }
            }
            Text("Categorías que deseas seguir")
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                areas.forEach { opcion ->
                    OpcionSeleccion(
                        selected = opcion in intereses,
                        onClick = {
                            intereses = if (opcion in intereses) intereses - opcion else intereses + opcion
                            guardado = false
                            sinCambios = false
                        },
                        label = { Text(opcion) }
                    )
                }
            }
            if (guardado) cl.duoc.mastermartini.ui.components.MensajeFormulario("Preferencias guardadas correctamente.", correcto = true)
            if (sinCambios) cl.duoc.mastermartini.ui.components.MensajeFormulario("No se efectuaron cambios porque no modificaste tus preferencias.", correcto = false)
            if (errorOperacion.isNotBlank()) cl.duoc.mastermartini.ui.components.MensajeFormulario(errorOperacion, correcto = false)
            BotonAccion("Guardar mis intereses", procesando = procesando, onClick = {
                errorOperacion = ""
                guardado = false
                val anteriores = usuario.interesesContenido.split(",").map { it.trim() }.filter { it.isNotBlank() }.toSet()
                if (usuario.tamanoNegocio == tamano && anteriores == intereses) {
                    sinCambios = true
                } else {
                    sinCambios = false
                    procesando = true
                    viewModel.guardarIntereses(usuario.id, tamano, intereses.sorted().joinToString(", "), onError = {
                        errorOperacion = it
                        procesando = false
                    }) {
                        guardado = true
                        procesando = false
                    }
                }
            })
        }
    }
}
