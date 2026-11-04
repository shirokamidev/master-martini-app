package cl.duoc.mastermartini.presentation.videos

import androidx.compose.runtime.Composable
import cl.duoc.mastermartini.presentation.contenido.BibliotecaContenidoScreen


@Composable
fun VideosScreen(onAbrir: (Int) -> Unit) {
    BibliotecaContenidoScreen(tipo = "VIDEO", onAbrir = onAbrir)
}
