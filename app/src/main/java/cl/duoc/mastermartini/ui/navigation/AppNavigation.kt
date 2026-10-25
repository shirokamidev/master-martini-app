package cl.duoc.mastermartini.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.presentation.auth.AutenticacionViewModel
import cl.duoc.mastermartini.presentation.auth.InicioSesionScreen
import cl.duoc.mastermartini.presentation.auth.RegistroPersonaScreen
import cl.duoc.mastermartini.presentation.auth.RegistroEmpresaScreen
import cl.duoc.mastermartini.presentation.contenido.BibliotecaContenidoScreen
import cl.duoc.mastermartini.presentation.home.InicioScreen
import cl.duoc.mastermartini.presentation.splash.SplashScreen
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import kotlinx.coroutines.delay

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    val autenticacion: AutenticacionViewModel = viewModel()
    val entrada by navController.currentBackStackEntryAsState()
    val rutaActual = entrada?.destination?.route
    val rutasDisponibles = setOf(Screen.Home.route, Screen.Cursos.route, Screen.Videos.route)
    val mostrarBarras = rutaActual in rutasDisponibles

    Scaffold(
        modifier = Modifier.fillMaxSize().navigationBarsPadding(),
        containerColor = CremaMarfil,
        topBar = {
            if (mostrarBarras) {
                BarraSuperiorMasterMartini(
                    onInicioClick = {
                        if (rutaActual != Screen.Home.route) {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    },
                    mostrarAcciones = false
                )
            }
        },
        bottomBar = {
            if (mostrarBarras) {
                BarraInferiorMasterMartini(
                    navController = navController,
                    currentRoute = rutaActual,
                    rutasDisponibles = rutasDisponibles
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen()
                LaunchedEffect(Unit) {
                    delay(800)
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            composable(Screen.Login.route) {
                InicioSesionScreen(
                    viewModel = autenticacion,
                    onGuestLogin = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onNavigateToRegistroPersona = { navController.navigate(Screen.RegistroPersona.route) }
                )
            }
            composable(Screen.RegistroPersona.route) {
                RegistroPersonaScreen(
                    viewModel = autenticacion,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToEmpresa = { navController.navigate(Screen.RegistroEmpresa.route) },
                    onNavigateToLogin = { navController.popBackStack(Screen.Login.route, false) },
                    onRegistroSuccess = {}
                )
            }
            composable(Screen.RegistroEmpresa.route) {
                RegistroEmpresaScreen(
                    viewModel = autenticacion,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToPersona = { navController.popBackStack(Screen.RegistroPersona.route, false) },
                    onNavigateToLogin = { navController.popBackStack(Screen.Login.route, false) },
                    onRegistroSuccess = {}
                )
            }
            composable(Screen.Home.route) { InicioScreen() }
            composable(Screen.Cursos.route) { BibliotecaContenidoScreen(tipo = "CURSO") }
            composable(Screen.Videos.route) { BibliotecaContenidoScreen(tipo = "VIDEO") }
        }
    }
}
