package cl.duoc.mastermartini.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.InicializadorDatos
import cl.duoc.mastermartini.presentation.auth.AutenticacionViewModelFactory
import kotlinx.coroutines.flow.first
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
import cl.duoc.mastermartini.presentation.catalogo.CatalogoScreen
import cl.duoc.mastermartini.presentation.catalogo.DetalleProductoScreen
import cl.duoc.mastermartini.presentation.contenido.DetalleContenidoScreen
import cl.duoc.mastermartini.presentation.cursos.CursosScreen
import cl.duoc.mastermartini.presentation.videos.VideosScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import cl.duoc.mastermartini.presentation.recetas.RecetasScreen
import cl.duoc.mastermartini.presentation.recetas.DetalleRecetaScreen
import cl.duoc.mastermartini.presentation.contacto.ContactoScreen
import cl.duoc.mastermartini.presentation.home.InicioScreen
import cl.duoc.mastermartini.presentation.splash.SplashScreen
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import kotlinx.coroutines.delay

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    val context = LocalContext.current.applicationContext
    val database = remember(context) { BaseDatosAplicacion.obtener(context) }
    val preferencias = remember(context) { PreferenciasUsuario(context) }
    val autenticacion: AutenticacionViewModel = viewModel(
        factory = AutenticacionViewModelFactory(context)
    )
    val entrada by navController.currentBackStackEntryAsState()
    val rutaActual = entrada?.destination?.route
    val rutasDisponibles = setOf(Screen.Home.route, "catalogo", Screen.Recetas.route, Screen.Cursos.route, Screen.Videos.route)
    val mostrarBarras = rutaActual?.substringBefore("?") in rutasDisponibles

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
                    InicializadorDatos.cargar(database, context)
                    delay(800)
                    val sesion = preferencias.sesionActivaId.first()
                    val usuario = if (sesion > 0) database.usuarioDao().obtenerPorId(sesion) else null
                    val destino = if (sesion == 0 || usuario != null) {
                        Screen.Home.route
                    } else {
                        if (sesion > 0) preferencias.guardarSesionActivaId(-1)
                        Screen.Login.route
                    }
                    navController.navigate(destino) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
            composable(Screen.Login.route) {
                InicioSesionScreen(
                    viewModel = autenticacion,
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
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
                    onRegistroSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(Screen.RegistroEmpresa.route) {
                RegistroEmpresaScreen(
                    viewModel = autenticacion,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToPersona = { navController.popBackStack(Screen.RegistroPersona.route, false) },
                    onNavigateToLogin = { navController.popBackStack(Screen.Login.route, false) },
                    onRegistroSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(Screen.Home.route) {
                InicioScreen(
                    onNavigateToCatalogo = { navController.navigate(Screen.Catalogo.crearRuta(it)) },
                    onNavigateToRecetas = { navController.navigate(Screen.Recetas.route) },
                    onNavigateToCursos = { navController.navigate(Screen.Cursos.route) },
                    onNavigateToVideos = { navController.navigate(Screen.Videos.route) },
                    onNavigateToExplorar = {},
                    onNavigateToDondeComprar = null,
                    onNavigateToScanner = null,
                    onNavigateToDetalleProducto = { navController.navigate(Screen.DetalleProducto.crearRuta(it)) },
                    onNavigateToDetalleReceta = { navController.navigate(Screen.DetalleReceta.crearRuta(it)) }
                )
            }
            composable(
                route = Screen.Catalogo.route,
                arguments = listOf(navArgument("categoria") { 
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                 })
            ) { entradaCatalogo ->
                CatalogoScreen(
                    categoriaInicial = entradaCatalogo.arguments?.getString("categoria"),
                    onNavigateToDetalle = { navController.navigate(Screen.DetalleProducto.crearRuta(it)) },
                    onNavigateToDondeComprar = null
                )
            }
            composable(
                route = Screen.DetalleProducto.route,
                arguments = listOf(navArgument("productoId") { type = NavType.IntType })
            ) { entradaProducto ->
                DetalleProductoScreen(
                    productoId = entradaProducto.arguments?.getInt("productoId") ?: 0,
                    onBack = { navController.popBackStack() },
                    onNavigateToRecetas = { linea ->
                        val categoria = when {
                            linea.contains("Chocolate", true) || linea.contains("Caravella", true) -> "Chocolatería"
                            linea.contains("Gelato", true) || linea.contains("Helado", true) -> "Gelatería"
                            linea.contains("Bollería", true) || linea.contains("Margarina", true) -> "Bollería & Hojaldre"
                            linea.contains("Crema", true) || linea.contains("Pastelería", true) -> "Pastelería Fina"
                            else -> "Todos"
                        }
                        navController.currentBackStackEntry?.savedStateHandle?.set("categoriaRecetasInicial", categoria)
                        navController.navigate(Screen.Recetas.route)
                    }
                )
            }
            composable(
                route = Screen.Contacto.route,
                arguments = listOf(navArgument("consultaId") {
                    type = NavType.IntType
                    defaultValue = 0
                })
            ) { entradaContacto ->
                ContactoScreen(
                    onVolver = { navController.popBackStack() },
                    consultaInicialId = entradaContacto.arguments?.getInt("consultaId")?.takeIf { it > 0 }
                )
            }
            composable(Screen.Recetas.route) {
                val categoriaInicial = navController.previousBackStackEntry?.savedStateHandle
                    ?.get<String>("categoriaRecetasInicial") ?: "Todos"
                RecetasScreen(
                    categoriaInicial = categoriaInicial,
                    onNavigateToCursos = { navController.navigate(Screen.Cursos.route) },
                    onNavigateToVideos = { navController.navigate(Screen.Videos.route) },
                    onNavigateToDetalleReceta = { navController.navigate(Screen.DetalleReceta.crearRuta(it)) }
                )
            }
            composable(
                route = Screen.DetalleReceta.route,
                arguments = listOf(navArgument("recetaId") { type = NavType.IntType })
            ) { entradaReceta ->
                DetalleRecetaScreen(
                    recetaId = entradaReceta.arguments?.getInt("recetaId") ?: 0,
                    onBack = { navController.popBackStack() },
                    onNavigateToProducto = { navController.navigate(Screen.DetalleProducto.crearRuta(it)) }
                )
            }
            composable(Screen.Cursos.route) {
                CursosScreen(onAbrir = { navController.navigate(Screen.DetalleContenido.crearRuta(it)) })
            }
            composable(Screen.Videos.route) {
                VideosScreen(onAbrir = { navController.navigate(Screen.DetalleContenido.crearRuta(it)) })
            }
            composable(
                route = Screen.DetalleContenido.route,
                arguments = listOf(navArgument("contenidoId") { type = NavType.IntType })
            ) { entradaContenido ->
                DetalleContenidoScreen(
                    contenidoId = entradaContenido.arguments?.getInt("contenidoId") ?: 0,
                    onVolver = { navController.popBackStack() }
                )
            }
        }
    }
}
