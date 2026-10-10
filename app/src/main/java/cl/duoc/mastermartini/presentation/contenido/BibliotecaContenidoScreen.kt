package cl.duoc.mastermartini.presentation.contenido

import androidx.compose.runtime.Composable
import cl.duoc.mastermartini.ui.design.templates.PlantillaBiblioteca

@Composable
fun BibliotecaContenidoScreen(tipo: String) {
    val esCurso = tipo == "CURSO"
    PlantillaBiblioteca(
        titulo = if (esCurso) "Cursos del Atelier" else "Biblioteca de videos técnicos",
        bajada = if (esCurso) "Aprende técnicas de pastelería, chocolatería y panadería a tu ritmo."
            else "Técnicas e ideas prácticas para mejorar cada preparación.",
        esCurso = esCurso
    )
}
