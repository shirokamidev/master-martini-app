package cl.duoc.mastermartini.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor


@Composable
fun BarraInferiorMasterMartini(
    navController: NavHostController,
    currentRoute: String?,
    compacto: Boolean = false,
    esAdministrador: Boolean = false
) {
    val destinos = destinosNavegacion(esAdministrador, incluirVideos = true)
    val anchoPantalla = LocalConfiguration.current.screenWidthDp
    val escalaFuente = LocalDensity.current.fontScale
    val mostrarEtiquetas = !compacto && escalaFuente < 1.15f && anchoPantalla >= 390

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(CremaMarfil)
                .padding(horizontal = 2.dp),
            horizontalArrangement = Arrangement.spacedBy(0.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            destinos.forEach { destino ->
                val rutaBase = destino.route.substringBefore("?")
                val seleccionado = currentRoute?.substringBefore("?")?.startsWith(rutaBase) == true
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .clickable {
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
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(38.dp)
                            .height(34.dp)
                            .background(
                                if (seleccionado) VerdePinoContenedor else Color.Transparent,
                                RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = destino.icon,
                            contentDescription = destino.title,
                            modifier = Modifier.height(23.dp),
                            tint = if (seleccionado) VerdePino else TextoSecundario
                        )
                    }
                }
            }
        }
    }
}
