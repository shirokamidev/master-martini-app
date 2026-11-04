package cl.duoc.mastermartini.ui.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import cl.duoc.mastermartini.ui.theme.CremaMarfil


@Composable
internal fun BarraNavegacionMasterMartini(
    navController: NavHostController,
    currentRoute: String?,
    esAdministrador: Boolean
) {
    val destinos = destinosNavegacion(esAdministrador, incluirVideos = false)
    NavigationRail(containerColor = CremaMarfil) {
        destinos.forEach { destino ->
            val rutaBase = destino.route.substringBefore("?")
            NavigationRailItem(
                selected = currentRoute?.substringBefore("?")?.startsWith(rutaBase) == true,
                onClick = {
                    if (currentRoute?.substringBefore("?") != rutaBase) {
                        navController.navigate(rutaBase) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = { Icon(destino.icon, contentDescription = destino.title) },
                label = null,
                alwaysShowLabel = false
            )
        }
    }
}
