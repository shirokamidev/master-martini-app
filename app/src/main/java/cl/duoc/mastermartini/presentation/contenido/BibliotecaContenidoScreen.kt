package cl.duoc.mastermartini.presentation.contenido

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.ui.design.templates.PlantillaBiblioteca


@Composable
fun BibliotecaContenidoScreen(tipo: String, onAbrir: (Int) -> Unit = {}) {
    val context = LocalContext.current.applicationContext
    val viewModel: ContenidoTecnicoViewModel = viewModel(factory = ContenidoTecnicoViewModelFactory(context))
    val contenidos by viewModel.contenidos.collectAsState(initial = emptyList())
    val sesiones: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context))
    val usuario by sesiones.usuarioActual.collectAsState(initial = null)
    val idUsuario = usuario?.id ?: 0
    val cursosFavoritos by sesiones.idsCursosFavoritos(idUsuario).collectAsState(initial = emptyList())
    val videosFavoritos by sesiones.idsVideosFavoritos(idUsuario).collectAsState(initial = emptyList())
    val favoritos = if (tipo == "CURSO") cursosFavoritos else videosFavoritos
    val valoraciones by sesiones.valoracionesContenido.collectAsState(initial = emptyList())
    val intereses = usuario?.interesesContenido.orEmpty().split(",")
        .map { it.trim() }.filter { it.isNotBlank() }
    var busqueda by rememberSaveable(tipo) { mutableStateOf("") }
    var categoria by rememberSaveable(tipo) { mutableStateOf("Todos") }
    val esCurso = tipo == "CURSO"

    PlantillaBiblioteca(
        titulo = if (esCurso) "Cursos del Atelier" else "Biblioteca de videos técnicos",
        bajada = if (esCurso) "Aprende técnicas de pastelería, chocolatería y panadería a tu ritmo."
            else "Técnicas e ideas prácticas para mejorar cada preparación.",
        contenidos = contenidos.filter { it.tipo == tipo && it.publicado },
        busqueda = busqueda,
        onBusqueda = { busqueda = it },
        categoria = categoria,
        onCategoria = { categoria = it },
        onAbrir = onAbrir,
        favoritos = favoritos,
        valoraciones = valoraciones,
        intereses = intereses,
        onFavorito = { contenido ->
            if (esCurso) {
                sesiones.cambiarFavoritoCurso(idUsuario, contenido.id, favoritos.contains(contenido.id))
            } else {
                sesiones.cambiarFavoritoVideo(idUsuario, contenido.id, favoritos.contains(contenido.id))
            }
        }
    )
}
