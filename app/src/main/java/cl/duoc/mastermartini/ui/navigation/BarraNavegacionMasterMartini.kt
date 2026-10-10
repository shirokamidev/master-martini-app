package cl.duoc.mastermartini.ui.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import cl.duoc.mastermartini.ui.theme.CremaMarfil


@Composable
internal fun BarraNavegacionMasterMartini(
    navController: NavHostController,
    currentRoute: String?,
    esAdministrador: Boolean,
    rutasDisponibles: Set<String>? = null
) {
    val destinos = destinosNavegacion(esAdministrador, incluirVideos = false)
        .filter { rutasDisponibles == null || it.route.substringBefore("?") in rutasDisponibles }
    NavigationRail(containerColor = CremaMarfil) {
        destinos.forEach { destino ->
            val rutaBase = destino.route.substringBefore("?")
            NavigationRailItem(
                selected = currentRoute?.substringBefore("?")?.startsWith(rutaBase) == true,
                onClick = {
                    if (currentRoute?.substringBefore("?") != rutaBase) {
                        navController.navigate(rutaBase) {
                            popUpTo(Screen.Home.route) {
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
