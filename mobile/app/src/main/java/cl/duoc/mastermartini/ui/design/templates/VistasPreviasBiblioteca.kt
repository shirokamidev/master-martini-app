package cl.duoc.mastermartini.ui.design.templates

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import cl.duoc.mastermartini.data.local.room.ContenidoTecnicoInicial
import cl.duoc.mastermartini.ui.theme.MasterMartiniAppTheme


@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun BibliotecaCompactaPreview() {
    MasterMartiniAppTheme {
        PlantillaBiblioteca(
            titulo = "Cursos del Atelier",
            bajada = "Aprende con nuestros contenidos técnicos.",
            contenidos = ContenidoTecnicoInicial.obtener().filter { it.tipo == "CURSO" },
            busqueda = "", onBusqueda = {}, categoria = "Todas", onCategoria = {}, onAbrir = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 860, heightDp = 500)
@Composable
fun BibliotecaHorizontalPreview() {
    MasterMartiniAppTheme {
        PlantillaBiblioteca(
            titulo = "Cursos del Atelier",
            bajada = "Aprende con nuestros contenidos técnicos.",
            contenidos = ContenidoTecnicoInicial.obtener().filter { it.tipo == "CURSO" },
            busqueda = "", onBusqueda = {}, categoria = "Todas", onCategoria = {}, onAbrir = {}
        )
    }
}
