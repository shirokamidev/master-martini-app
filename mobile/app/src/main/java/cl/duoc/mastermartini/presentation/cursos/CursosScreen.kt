package cl.duoc.mastermartini.presentation.cursos

import androidx.compose.runtime.Composable
import cl.duoc.mastermartini.presentation.contenido.BibliotecaContenidoScreen


@Composable
fun CursosScreen(onAbrir: (Int) -> Unit) {
    BibliotecaContenidoScreen(tipo = "CURSO", onAbrir = onAbrir)
}
