package cl.duoc.mastermartini.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.School


fun destinosNavegacion(esAdministrador: Boolean, incluirVideos: Boolean): List<ElementoNavegacionInferior> {
    val destinos = mutableListOf(
        ElementoNavegacionInferior("Inicio", Screen.Home.route, Icons.Default.Home),
        ElementoNavegacionInferior("Catálogo", "catalogo", Icons.AutoMirrored.Filled.MenuBook),
        ElementoNavegacionInferior("Recetas", Screen.Recetas.route, Icons.Default.RestaurantMenu),
        ElementoNavegacionInferior("Cursos", Screen.Cursos.route, Icons.Default.School)
    )
    if (incluirVideos) {
        destinos.add(ElementoNavegacionInferior("Videos", Screen.Videos.route, Icons.Default.PlayCircle))
    }
    if (esAdministrador) {
        destinos.add(ElementoNavegacionInferior("Panel", Screen.Gestion.route, Icons.Default.Dashboard))
    } else {
        destinos.add(ElementoNavegacionInferior("Perfil", Screen.Perfil.route, Icons.Default.Person))
    }
    return destinos
}
