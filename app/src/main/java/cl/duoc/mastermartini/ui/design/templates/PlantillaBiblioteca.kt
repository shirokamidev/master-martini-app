package cl.duoc.mastermartini.ui.design.templates

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.EncabezadoColeccion
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaMarfil

@Composable
fun PlantillaBiblioteca(titulo: String, bajada: String, esCurso: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize().background(CremaMarfil)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimensiones.margenPantalla, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
    ) {
        EncabezadoColeccion(
            subtitulo = if (esCurso) "FORMACIÓN PROFESIONAL" else "RECURSOS AUDIOVISUALES",
            titulo = titulo,
            descripcion = bajada
        )
    }
}
