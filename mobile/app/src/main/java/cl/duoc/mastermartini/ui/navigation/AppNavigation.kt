package cl.duoc.mastermartini.ui.navigation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.SystemClock
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.draw.alpha
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import cl.duoc.mastermartini.presentation.auth.AutenticacionViewModel
import cl.duoc.mastermartini.presentation.auth.AutenticacionViewModelFactory
import cl.duoc.mastermartini.presentation.auth.InicioSesionScreen
import cl.duoc.mastermartini.presentation.auth.RegistroEmpresaScreen
import cl.duoc.mastermartini.presentation.auth.RegistroPersonaScreen
import cl.duoc.mastermartini.presentation.catalogo.CatalogoScreen
import cl.duoc.mastermartini.presentation.catalogo.DetalleProductoScreen
import cl.duoc.mastermartini.presentation.contacto.ContactoScreen
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.presentation.contenido.DetalleContenidoScreen
import cl.duoc.mastermartini.presentation.cursos.CursosScreen
import cl.duoc.mastermartini.presentation.dondecomprar.DondeComprarScreen
import cl.duoc.mastermartini.presentation.explorar.ExplorarScreen
import cl.duoc.mastermartini.presentation.favoritos.FavoritosScreen
import cl.duoc.mastermartini.presentation.gestion.GestionScreen
import cl.duoc.mastermartini.presentation.gestion.GestionViewModel
import cl.duoc.mastermartini.presentation.gestion.GestionViewModelFactory
import cl.duoc.mastermartini.presentation.home.InicioScreen
import cl.duoc.mastermartini.presentation.perfil.PerfilScreen
import cl.duoc.mastermartini.presentation.recetas.DetalleRecetaScreen
import cl.duoc.mastermartini.presentation.recetas.RecetasScreen
import cl.duoc.mastermartini.presentation.scanner.EscanerScreen
import cl.duoc.mastermartini.presentation.splash.SplashScreen
import cl.duoc.mastermartini.presentation.videos.VideosScreen
import cl.duoc.mastermartini.ui.components.LocalFavoriteAuthGate
import cl.duoc.mastermartini.ui.components.LocalRatingAuthGate
import cl.duoc.mastermartini.ui.components.GuestLoginRequiredDialog
import cl.duoc.mastermartini.ui.components.GuestAccessReason
import cl.duoc.mastermartini.ui.components.ValoracionesContenidoLocales
import cl.duoc.mastermartini.ui.components.RespuestaHapticaLocal
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.EstadoContraste
import cl.duoc.mastermartini.ui.theme.MasterMartiniAppTheme
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {

    val context = LocalContext.current
    val authViewModel: AutenticacionViewModel = viewModel(
        factory = AutenticacionViewModelFactory(context.applicationContext)
    )

    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))
    val errorRemoto by contenidoViewModel.errorRemoto.collectAsState()
    LaunchedEffect(errorRemoto) {
        if (errorRemoto.isNotBlank()) {
            android.widget.Toast.makeText(context, errorRemoto, android.widget.Toast.LENGTH_LONG).show()
            contenidoViewModel.limpiarErrorRemoto()
        }
    }
    val usuarioActivo by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioActivo?.id ?: 0
    val esAdministrador = cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(usuarioActivo?.tipoCuenta)

    val baseDatos = remember(context) { cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion.obtener(context.applicationContext) }
    val sincronizacionCatalogo = remember(baseDatos) { cl.duoc.mastermartini.data.repository.SincronizacionCatalogo(baseDatos) }
    val actividadRemota = remember(baseDatos) { cl.duoc.mastermartini.data.repository.ActividadRemota(baseDatos) }
    val fontScale by contenidoViewModel.escalaFuente(usuarioId).collectAsState(initial = 1.0f)
    val altoContrasteInvitado by remember(contenidoViewModel) {
        contenidoViewModel.altoContraste(0)
    }.collectAsState(initial = false)
    val altoContraste by remember(contenidoViewModel, usuarioId) {
        contenidoViewModel.altoContraste(usuarioId)
    }.collectAsState(initial = false)
    val vibracionActiva by contenidoViewModel.vibracion(usuarioId).collectAsState(initial = true)
    val sesionActivaId by contenidoViewModel.sesionActivaId.collectAsState(initial = null)
    LaunchedEffect(sesionActivaId, usuarioId, altoContraste, altoContrasteInvitado) {
        EstadoContraste.activado.value = if (sesionActivaId == -1 || usuarioId <= 0) {
            altoContrasteInvitado
        } else {
            altoContraste
        }
    }
    val contrasteVisible = EstadoContraste.activado.value
    val gestionViewModel: GestionViewModel = viewModel(factory = GestionViewModelFactory(context.applicationContext))
    val avisos by remember(usuarioId) { gestionViewModel.notificaciones(usuarioId) }.collectAsState(initial = emptyList())

    val avisosNovedades by contenidoViewModel.notificationNews(usuarioId).collectAsState(initial = true)
    val avisosIntereses by contenidoViewModel.notificationInterests(usuarioId).collectAsState(initial = true)
    val avisosVisibles = if (usuarioId > 0) avisos.filter { aviso ->
        when (aviso.tipo) {
            cl.duoc.mastermartini.data.notification.TipoNotificacion.FAVORITOS -> false
            cl.duoc.mastermartini.data.notification.TipoNotificacion.INTERESES -> avisosIntereses
            cl.duoc.mastermartini.data.notification.TipoNotificacion.RESPUESTA -> true
            else -> avisosNovedades
        }
    } else emptyList()
    var permisoNotificacionesRevisado by remember { mutableIntStateOf(0) }
    val solicitarPermisoNotificaciones = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { permisoNotificacionesRevisado += 1 }
    LaunchedEffect(usuarioId, avisosNovedades, avisosIntereses) {
        if (usuarioId > 0 && (avisosNovedades || avisosIntereses) && Build.VERSION.SDK_INT >= 33 &&
            context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            solicitarPermisoNotificaciones.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    LaunchedEffect(sesionActivaId, usuarioActivo?.id) {
        val sesion = sesionActivaId ?: return@LaunchedEffect
        val token = cl.duoc.mastermartini.data.remote.RetrofitInstance.token
        if (sesion > 0 && (token.isNullOrBlank() || !cl.duoc.mastermartini.data.local.datastore.TokenSesion.vigente(token))) {
            contenidoViewModel.cerrarSesion {
                navController.navigate(Screen.Login.route) {
                    popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                    launchSingleTop = true
                }
            }
            return@LaunchedEffect
        }
        if (sesion > 0 && usuarioActivo?.id != sesion) {
            if (!contenidoViewModel.activarSesion(sesion)) {
                cl.duoc.mastermartini.data.remote.MensajesServicio.registrar("No se encontró el perfil local de la sesión guardada.")
                contenidoViewModel.cerrarSesion {
                    EstadoContraste.activado.value = altoContrasteInvitado
                    authViewModel.limpiarFormularios()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            }
            return@LaunchedEffect
        }
        val destino = RouteGuard().initialRoute(sesion, usuarioActivo?.tipoCuenta)
        val actual = navController.currentDestination?.route
        if (actual == Screen.Splash.route || actual == Screen.Login.route ||
            (sesion >= 0 && (actual == Screen.RegistroPersona.route || actual == Screen.RegistroEmpresa.route))
        ) {
            navController.navigate(destino) {
                popUpTo(actual ?: Screen.Splash.route) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    val repartidorNotificaciones = remember(context) {
        cl.duoc.mastermartini.data.notification.DespachadorNotificacionesPendientes(context.applicationContext)
    }

    val preferenciasSesion = remember(context) { cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario(context.applicationContext) }
    val alcanceSesion = rememberCoroutineScope()
    var ultimaActividadRegistrada by remember { mutableStateOf(0L) }
    val registrarActividad: () -> Unit = {
        val ahora = SystemClock.elapsedRealtime()
        val identificadorSesion = sesionActivaId
        if (identificadorSesion != null && identificadorSesion > 0 && esAdministrador && ahora - ultimaActividadRegistrada >= 10_000L) {
            ultimaActividadRegistrada = ahora
            alcanceSesion.launch { preferenciasSesion.registrarActividadSesion() }
        }
    }
    val actividadActual by rememberUpdatedState(registrarActividad)
    val monitorActividad = Modifier
        .pointerInput(sesionActivaId) {
            awaitPointerEventScope {
                while (true) {
                    val evento = awaitPointerEvent(PointerEventPass.Initial)
                    if (evento.changes.any { it.changedToDownIgnoreConsumed() }) {
                        actividadActual()
                    }
                }
            }
        }
        .onPreviewKeyEvent {
            actividadActual()
            false
        }
    LaunchedEffect(sesionActivaId, usuarioActivo?.id, usuarioActivo?.tipoCuenta) {
        val cuenta = usuarioActivo
        val identificadorSesion = sesionActivaId
        if (identificadorSesion != null && identificadorSesion > 0 && cuenta?.id == identificadorSesion) {
            preferenciasSesion.verificarRolSesion(identificadorSesion, cuenta.tipoCuenta)
        }
    }
    val cerrarSesionVencida: () -> Unit = {
        EstadoContraste.activado.value = altoContrasteInvitado
        contenidoViewModel.cerrarSesion {
            authViewModel.limpiarFormularios()
            navController.navigate(Screen.Login.route) {
                popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                launchSingleTop = true
            }
        }
    }
    val lifecycleOwner = LocalLifecycleOwner.current
    val idEnPantalla by rememberUpdatedState(sesionActivaId)
    val rolEnPantalla by rememberUpdatedState(usuarioActivo?.tipoCuenta)
    val cierreActual by rememberUpdatedState(cerrarSesionVencida)
    DisposableEffect(lifecycleOwner, preferenciasSesion) {
        val observer = LifecycleEventObserver { _, evento ->
            if (evento == Lifecycle.Event.ON_RESUME && (idEnPantalla ?: 0) > 0) {
                alcanceSesion.launch {
                    val token = cl.duoc.mastermartini.data.remote.RetrofitInstance.token
                    if (token.isNullOrBlank() || !cl.duoc.mastermartini.data.local.datastore.TokenSesion.vigente(token) ||
                        (cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(rolEnPantalla) && preferenciasSesion.cerrarSesionSiVencio())) {
                        cierreActual()
                    }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    LaunchedEffect(sesionActivaId, esAdministrador) {
        val identificadorSesion = sesionActivaId
        if (identificadorSesion == -1 && usuarioId > 0) {
            cerrarSesionVencida()
        }
        if (identificadorSesion != null && identificadorSesion > 0 && esAdministrador) {
            while (true) {
                delay(30_000)
                if (preferenciasSesion.cerrarSesionSiVencio()) {
                    cerrarSesionVencida()
                    break
                }
            }
        }
    }

    var mostrarDialogoNotificaciones by remember { mutableStateOf(false) }
    var mostrarDialogoIngreso by remember { mutableStateOf(false) }
    var motivoDialogoIngreso by remember { mutableStateOf(GuestAccessReason.FAVORITOS) }
    var mostrarDialogoBusqueda by remember { mutableStateOf(false) }
    var solicitarMapa by remember { mutableStateOf(false) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val admiteActualizacion = listOf(
        "home", "catalogo", "recetas", "cursos", "videos", "explorar",
        "donde_comprar", "favoritos", "gestion", "perfil",
        "contacto", "detalle_producto", "detalle_receta", "detalle_contenido", "scanner"
    ).any { ruta -> currentRoute?.startsWith(ruta) == true }
    var errorSincronizacion by remember { mutableStateOf<String?>(null) }
    var cargandoRemoto by remember { mutableStateOf(false) }
    var catalogoSincronizado by rememberSaveable { mutableStateOf(false) }
    var actualizando by remember { mutableStateOf(false) }
    var solicitudActualizacion by remember { mutableIntStateOf(0) }
    val solicitarActualizacion: () -> Unit = {
        if (!cargandoRemoto && !actualizando) {
            actualizando = true
            solicitudActualizacion += 1
        }
    }
    val reintentoActual by rememberUpdatedState(solicitarActualizacion)
    var appActiva by remember { mutableStateOf(lifecycleOwner.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) }
    var revisionContenido by remember { mutableIntStateOf(0) }
    DisposableEffect(lifecycleOwner) {
        val observador = LifecycleEventObserver { _, evento ->
            if (evento == Lifecycle.Event.ON_RESUME) {
                appActiva = true
                if (errorSincronizacion != null) reintentoActual()
            } else if (evento == Lifecycle.Event.ON_PAUSE) {
                appActiva = false
            }
        }
        lifecycleOwner.lifecycle.addObserver(observador)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observador) }
    }
    var seccionGestionParaCarga by remember { mutableStateOf("") }
    var mostrarPantallaCarga by remember(currentRoute, seccionGestionParaCarga) {
        mutableStateOf(currentRoute != null && currentRoute != Screen.Splash.route &&
            currentRoute != Screen.Scanner.route && currentRoute?.startsWith("gestion") != true)
    }

    LaunchedEffect(currentRoute, seccionGestionParaCarga) {
        if (currentRoute != null && currentRoute != Screen.Splash.route &&
            currentRoute != Screen.Scanner.route
        ) {
            mostrarPantallaCarga = true
            delay(260)
            mostrarPantallaCarga = false
        }
    }

    LaunchedEffect(usuarioId, currentRoute, solicitudActualizacion) {
        if (!admiteActualizacion && currentRoute != null && currentRoute != Screen.Splash.route) {
            actualizando = false
            return@LaunchedEffect
        }
        cargandoRemoto = true
        if (!actualizando) errorSincronizacion = null
        try {
            cl.duoc.mastermartini.data.local.room.InicializadorDatos.cargar(baseDatos, context.applicationContext)
            sincronizacionCatalogo.sincronizar()
            catalogoSincronizado = true
            if (usuarioId > 0 && !cl.duoc.mastermartini.data.remote.RetrofitInstance.token.isNullOrBlank()) {
                actividadRemota.sincronizar(usuarioId)
                val repositorioUsuario = cl.duoc.mastermartini.data.repository.UsuarioRepository(baseDatos.usuarioDao(), baseDatos.interesesDao())
                repositorioUsuario.sincronizarIntereses(usuarioId)
                preferenciasSesion.guardarFotoPerfil(usuarioId, repositorioUsuario.obtenerFotoPerfil(usuarioId))
                preferenciasSesion.sincronizarAvisos(usuarioId)
                cl.duoc.mastermartini.data.repository.ComunicacionesRemotas(baseDatos, context = context.applicationContext).sincronizar(usuarioId)
            }
            errorSincronizacion = null
        } catch (error: kotlinx.coroutines.CancellationException) {
            throw error
        } catch (error: Exception) {
            errorSincronizacion = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo sincronizar con el servidor.")
        } finally {
            cargandoRemoto = false
            actualizando = false
        }
    }

    LaunchedEffect(usuarioId, permisoNotificacionesRevisado, avisosNovedades, avisosIntereses, appActiva) {
        if (appActiva && usuarioId > 0 && !cl.duoc.mastermartini.data.remote.RetrofitInstance.token.isNullOrBlank()) {
            while (true) {
                try {
                    val comunicaciones = cl.duoc.mastermartini.data.repository.ComunicacionesRemotas(baseDatos, context = context.applicationContext)
                    comunicaciones.sincronizarAvisos(usuarioId)
                    preferenciasSesion.sincronizarAvisos(usuarioId)
                    repartidorNotificaciones.deliverForSession(usuarioId)
                } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                    throw cancelacion
                } catch (error: Exception) {
                    cl.duoc.mastermartini.data.remote.MensajesServicio.registrar("Sincronización de avisos: ${error.javaClass.simpleName}")
                }
                delay(15000)
            }
        }
    }

    val mostrarTopBar = currentRoute != null && (
        currentRoute.startsWith("home") ||
        currentRoute.startsWith("catalogo") ||
        currentRoute.startsWith("recetas") ||
        currentRoute.startsWith("cursos") ||
        currentRoute.startsWith("explorar") ||
        currentRoute.startsWith("contacto") ||
        currentRoute.startsWith("donde_comprar") ||
        currentRoute.startsWith("videos") ||
        currentRoute.startsWith("detalle_contenido") ||
        currentRoute.startsWith("favoritos") ||
        currentRoute.startsWith("perfil") ||
        currentRoute.startsWith("detalle_receta") ||
        currentRoute.startsWith("detalle_producto")
    )
    val mostrarBottomBar = mostrarTopBar

    val currentDensity = LocalDensity.current
    val tecladoVisible = WindowInsets.ime.getBottom(currentDensity) > 0
    val navegacionCompacta = LocalConfiguration.current.screenHeightDp < 500
    val navegacionLateral = LocalConfiguration.current.screenWidthDp > LocalConfiguration.current.screenHeightDp
    CompositionLocalProvider(
        LocalDensity provides Density(
            density = currentDensity.density,
            fontScale = if (currentRoute == Screen.Login.route || currentRoute == Screen.RegistroPersona.route || currentRoute == Screen.RegistroEmpresa.route) 1f else fontScale
        ),
        RespuestaHapticaLocal provides vibracionActiva,
        LocalFavoriteAuthGate provides {
            if (usuarioId <= 0) {
                motivoDialogoIngreso = GuestAccessReason.FAVORITOS
                mostrarDialogoIngreso = true
                true
            } else false
        },
        LocalRatingAuthGate provides {
            if (usuarioId <= 0) {
                motivoDialogoIngreso = GuestAccessReason.VALORACIONES
                mostrarDialogoIngreso = true
                true
            } else false
        },
        ValoracionesContenidoLocales provides revisionContenido
    ) {
        MasterMartiniAppTheme(highContrast = contrasteVisible) {
        Scaffold(
            modifier = monitorActividad.background(Color.Black).navigationBarsPadding().displayCutoutPadding(),
            containerColor = if (contrasteVisible) Color.White else CremaMarfil,
            topBar = {
                if (mostrarTopBar) {
                    BarraSuperiorMasterMartini(
                        onSearchClick = { mostrarDialogoBusqueda = true },
                        onScannerClick = { navController.navigate(Screen.Scanner.route) },
                        onMapClick = { solicitarMapa = false; navController.navigate(Screen.DondeComprar.route) },
                        onNotificationsClick = {
                            if (usuarioId <= 0) {
                                motivoDialogoIngreso = GuestAccessReason.NOTIFICACIONES
                                mostrarDialogoIngreso = true
                            } else {
                                mostrarDialogoNotificaciones = true
                                if (avisosVisibles.any { !it.leida }) {
                                    gestionViewModel.marcarNotificacionesLeidas(usuarioId)
                                }
                            }
                        },
                        hayNotificacionesNuevas = avisosVisibles.any { !it.leida },
                        onFavoritosClick = { navController.navigate(Screen.Favoritos.crearRuta(0)) },
                        onCerrarSesion = if (usuarioId > 0) {
                            {
                                EstadoContraste.activado.value = altoContrasteInvitado
                                contenidoViewModel.cerrarSesion {
                                    authViewModel.limpiarFormularios()
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(0) { inclusive = true }
                                    }
                                }
                            }
                        } else null,
                        onInicioClick = { navController.navigate(Screen.Home.route) {
                            launchSingleTop = true
                            popUpTo(Screen.Home.route) { inclusive = false }
                        } }
                    )
                }
            },
            bottomBar = {
                if (mostrarBottomBar && !tecladoVisible) {
                    BarraInferiorMasterMartini(
                        navController = navController,
                        currentRoute = currentRoute,
                        compacto = navegacionCompacta || fontScale >= 1.25f,
                        esAdministrador = esAdministrador
                    )
                }
            }
        ) { innerPadding ->
            androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            val pantallaCargando = !catalogoSincronizado && admiteActualizacion && cargandoRemoto && !actualizando || (mostrarPantallaCarga && currentRoute?.startsWith("gestion") != true && currentRoute?.startsWith("perfil") != true && currentRoute?.startsWith("contacto") != true)
            val pantallaError = admiteActualizacion && !catalogoSincronizado && errorSincronizacion != null && (!cargandoRemoto || actualizando) && currentRoute?.startsWith("gestion") != true && currentRoute?.startsWith("perfil") != true && currentRoute?.startsWith("contacto") != true
            cl.duoc.mastermartini.ui.components.RecargaContenido(
                refrescando = actualizando,
                habilitado = admiteActualizacion && !pantallaCargando && currentRoute?.startsWith("gestion") != true,
                onActualizar = solicitarActualizacion,
                modifier = Modifier.fillMaxSize()
            ) {
            Row(modifier = Modifier.fillMaxSize().alpha(if (pantallaCargando || pantallaError) 0f else 1f)) {

                androidx.compose.runtime.key(revisionContenido) {
                NavHost(
                    navController = navController,
                    startDestination = Screen.Splash.route,
                    modifier = Modifier.weight(1f),
                    enterTransition = { fadeIn(animationSpec = tween(180)) },
                    exitTransition = { fadeOut(animationSpec = tween(160)) },
                    popEnterTransition = { fadeIn(animationSpec = tween(180)) },
                    popExitTransition = { fadeOut(animationSpec = tween(160)) }
                ) {

            composable(Screen.Splash.route) {
                SplashScreen()
            }

            composable(Screen.Login.route) {
                InicioSesionScreen(
                    viewModel = authViewModel,
                    onLoginSuccess = { tipoCuenta ->
                        val destino = if (cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(tipoCuenta)) {
                            Screen.Gestion.crearRuta()
                        } else {
                            Screen.Home.route
                        }
                        if (navController.currentDestination?.route == Screen.Login.route) {
                            navController.navigate(destino) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    },
                    onGuestLogin = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onNavigateToRegistroPersona = {
                        navController.navigate(Screen.RegistroPersona.route)
                    }
                )
            }

            composable(Screen.RegistroPersona.route) {
                RegistroPersonaScreen(
                    viewModel = authViewModel,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToEmpresa = {
                        navController.navigate(Screen.RegistroEmpresa.route) {
                            popUpTo(Screen.RegistroPersona.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        authViewModel.limpiarFormularios()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.RegistroPersona.route) { inclusive = true }
                        }
                    },
                    onRegistroSuccess = {}
                )
            }

            composable(Screen.RegistroEmpresa.route) {
                RegistroEmpresaScreen(
                    viewModel = authViewModel,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToPersona = {
                        navController.navigate(Screen.RegistroPersona.route) {
                            popUpTo(Screen.RegistroEmpresa.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        authViewModel.limpiarFormularios()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.RegistroEmpresa.route) { inclusive = true }
                        }
                    },
                    onRegistroSuccess = {}
                )
            }

            composable(Screen.Home.route) {
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                InicioScreen(
                    onNavigateToCatalogo = { categoria ->
                        navController.navigate(Screen.Catalogo.crearRuta(categoria))
                    },
                    onNavigateToRecetas = { navController.navigate(Screen.Recetas.route) },
                    onNavigateToCursos = { navController.navigate(Screen.Cursos.route) },
                    onNavigateToVideos = { navController.navigate(Screen.Videos.route) },
                    onNavigateToExplorar = { navController.navigate(Screen.Explorar.crearRuta()) },
                    onNavigateToDondeComprar = { navController.navigate(Screen.DondeComprar.route) },
                    onNavigateToScanner = { navController.navigate(Screen.Scanner.route) },
                    onNavigateToDetalleProducto = { productoId ->
                        navController.navigate(Screen.DetalleProducto.crearRuta(productoId))
                    },
                    onNavigateToDetalleReceta = { recetaId ->
                        navController.navigate(Screen.DetalleReceta.crearRuta(recetaId))
                    }
                )
                }
            }

            composable(
                Screen.Gestion.route,
                arguments = listOf(navArgument("seccion") {
                    type = NavType.StringType
                    defaultValue = "Resumen"
                })
            ) { backStackEntry ->
                var seccionGestionActual by rememberSaveable(backStackEntry.id) {
                    mutableStateOf(backStackEntry.arguments?.getString("seccion") ?: "Resumen")
                }
                if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(usuarioActivo?.tipoCuenta)) {
                    LaunchedEffect(usuarioActivo?.tipoCuenta, sesionActivaId) {
                        if (sesionActivaId != null && (sesionActivaId == 0 || usuarioActivo != null)) {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Gestion.route) { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    }
                } else {
                    androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                        GestionScreen(
                    seccionInicial = seccionGestionActual,
                    onSeccionCambiada = {
                        seccionGestionActual = it
                        seccionGestionParaCarga = it
                    },
                    onVerPaginaPublica = {
                        navController.navigate(Screen.Home.route) { launchSingleTop = true }
                    },
                    onCambiarContrasena = { navController.navigate(Screen.CambiarContrasena.route) },
                    onEliminarCuenta = { navController.navigate(Screen.EliminarCuenta.route) },
                    onNotificationsClick = {
                        mostrarDialogoNotificaciones = true
                        if (avisosVisibles.any { !it.leida }) {
                            gestionViewModel.marcarNotificacionesLeidas(usuarioId)
                        }
                    },
                    onCerrarSesion = {
                        EstadoContraste.activado.value = altoContrasteInvitado
                        contenidoViewModel.cerrarSesion {
                            authViewModel.limpiarFormularios()
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                        )
                    }
                }
            }

            composable(
                route = Screen.Catalogo.route,
                arguments = listOf(
                    navArgument("categoria") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { backStackEntry ->
                val categoriaArg = backStackEntry.arguments?.getString("categoria")
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                CatalogoScreen(
                    categoriaInicial = categoriaArg,
                    onNavigateToDetalle = { productoId ->
                        navController.navigate(Screen.DetalleProducto.crearRuta(productoId))
                    },
                    onNavigateToDondeComprar = {
                        navController.navigate(Screen.DondeComprar.route)
                    }
                )
                }
            }

            composable(
                route = Screen.DetalleProducto.route,
                arguments = listOf(
                    navArgument("productoId") {
                        type = NavType.IntType
                        defaultValue = 1
                    }
                )
            ) { backStackEntry ->
                val productoId = backStackEntry.arguments?.getInt("productoId") ?: 1
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                DetalleProductoScreen(
                    productoId = productoId,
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
            }

            composable(
                Screen.Explorar.route,
                arguments = listOf(navArgument("busqueda") {
                    type = NavType.StringType
                    defaultValue = ""
                })
            ) { backStackEntry ->
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                ExplorarScreen(
                    busquedaInicial = backStackEntry.arguments?.getString("busqueda") ?: "",
                    onAbrirReceta = { navController.navigate(Screen.DetalleReceta.crearRuta(it)) },
                    onAbrirContenido = { navController.navigate(Screen.DetalleContenido.crearRuta(it)) },
                    onAbrirProducto = { navController.navigate(Screen.DetalleProducto.crearRuta(it)) },
                    onDondeComprar = { navController.navigate(Screen.DondeComprar.route) }
                )
                }
            }

            composable(
                Screen.Contacto.route,
                arguments = listOf(navArgument("consultaId") {
                    type = NavType.IntType
                    defaultValue = -1
                })
            ) { backStackEntry ->
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                ContactoScreen(
                    onVolver = { navController.popBackStack() },
                    consultaInicialId = backStackEntry.arguments?.getInt("consultaId")?.takeIf { it > 0 }
                )
                }
            }

            composable(Screen.Cursos.route) {
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                    CursosScreen { contenidoId ->
                        navController.navigate(Screen.DetalleContenido.crearRuta(contenidoId))
                    }
                }
            }

            composable(Screen.Videos.route) {
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                    VideosScreen { contenidoId ->
                        navController.navigate(Screen.DetalleContenido.crearRuta(contenidoId))
                    }
                }
            }

            composable(
                Screen.DetalleContenido.route,
                arguments = listOf(navArgument("contenidoId") { type = NavType.IntType })
            ) { backStackEntry ->
                val contenidoId = backStackEntry.arguments?.getInt("contenidoId") ?: 0
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                    DetalleContenidoScreen(contenidoId) { navController.popBackStack() }
                }
            }

            composable(Screen.Recetas.route) {
                val categoriaInicial = navController.previousBackStackEntry?.savedStateHandle
                    ?.get<String>("categoriaRecetasInicial") ?: "Todos"
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                RecetasScreen(
                    categoriaInicial = categoriaInicial,
                    onNavigateToCursos = { navController.navigate(Screen.Cursos.route) },
                    onNavigateToVideos = { navController.navigate(Screen.Videos.route) },
                    onNavigateToExplorar = { navController.navigate(Screen.Explorar.crearRuta()) },
                    onNavigateToDetalleReceta = { recetaId ->
                        navController.navigate(Screen.DetalleReceta.crearRuta(recetaId))
                    }
                )
                }
            }

            composable(
                route = Screen.DetalleReceta.route,
                arguments = listOf(
                    navArgument("recetaId") {
                        type = NavType.IntType
                        defaultValue = 1
                    }
                )
            ) { backStackEntry ->
                val recetaId = backStackEntry.arguments?.getInt("recetaId") ?: 1
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                DetalleRecetaScreen(
                    recetaId = recetaId,
                    onBack = { navController.popBackStack() },
                    onNavigateToProducto = { productoId ->
                        navController.navigate(Screen.DetalleProducto.crearRuta(productoId))
                    },
                    onNavigateToDondeComprar = {
                        navController.navigate(Screen.DondeComprar.route)
                    }
                )
                }
            }

            composable(Screen.DondeComprar.route) {
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                DondeComprarScreen(
                    onBackClick = { navController.popBackStack() },
                    mostrarMapaInicial = solicitarMapa,
                    onMapaInicialProcesado = { solicitarMapa = false }
                )
                }
            }

            composable(Screen.Scanner.route) {
                EscanerScreen(
                    onBack = { navController.popBackStack() },
                    onProductoDetectado = { productoId ->
                        navController.navigate(Screen.DetalleProducto.crearRuta(productoId))
                    }
                )
            }

            composable(
                route = Screen.Favoritos.route,
                arguments = listOf(
                    navArgument("tab") {
                        type = NavType.IntType
                        defaultValue = 0
                    }
                )
            ) { backStackEntry ->
                val tabArg = backStackEntry.arguments?.getInt("tab") ?: 0
                androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                FavoritosScreen(
                    tabInicial = tabArg,
                    onNavigateToCatalogo = {
                        navController.navigate(Screen.Catalogo.crearRuta())
                    },
                    onNavigateToRecetas = {
                        navController.navigate(Screen.Recetas.route)
                    },
                    onNavigateToDetalleProducto = { productoId ->
                        navController.navigate(Screen.DetalleProducto.crearRuta(productoId))
                    },
                    onNavigateToDetalleReceta = { recetaId ->
                        navController.navigate(Screen.DetalleReceta.crearRuta(recetaId))
                    },
                    onNavigateToCurso = { contenidoId ->
                        navController.navigate(Screen.DetalleContenido.crearRuta(contenidoId))
                    },
                    onNavigateToCursos = { navController.navigate(Screen.Cursos.route) },
                    onNavigateToVideos = { navController.navigate(Screen.Videos.route) },
                    onNavigateToDondeComprar = { navController.navigate(Screen.DondeComprar.route) },
                    onNavigateToLogin = { navController.navigate(Screen.Login.route) }
                )
                }
            }

            composable(Screen.CambiarContrasena.route) {
                cl.duoc.mastermartini.ui.components.SeguridadCuentaScreen(
                    usuarioId = usuarioActivo?.id ?: 0,
                    eliminarCuenta = false,
                    contenidoViewModel = contenidoViewModel,
                    onVolver = { navController.popBackStack() },
                    onCuentaEliminada = { navController.navigate(Screen.Login.route) }
                )
            }
            composable(Screen.EliminarCuenta.route) {
                cl.duoc.mastermartini.ui.components.SeguridadCuentaScreen(
                    usuarioId = usuarioActivo?.id ?: 0,
                    eliminarCuenta = true,
                    contenidoViewModel = contenidoViewModel,
                    onVolver = { navController.popBackStack() },
                    onCuentaEliminada = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Perfil.route) {
                if (esAdministrador) {
                    androidx.compose.runtime.LaunchedEffect(usuarioActivo?.tipoCuenta) {
                        navController.navigate(Screen.Gestion.crearRuta("Mi cuenta")) {
                            popUpTo(Screen.Perfil.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                } else {
                    androidx.compose.runtime.key(ValoracionesContenidoLocales.current) {
                        PerfilScreen(
                    onCerrarSesion = {
                        EstadoContraste.activado.value = altoContrasteInvitado
                        authViewModel.limpiarFormularios()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    onNavigateToFavoritosProductos = {
                        navController.navigate(Screen.Favoritos.crearRuta(0))
                    },
                    onNavigateToFavoritosRecetas = {
                        navController.navigate(Screen.Favoritos.crearRuta(1))
                    },
                    onNavigateToFavoritosCursos = {
                        navController.navigate(Screen.Favoritos.crearRuta(2))
                    },
                    onNavigateToFavoritosVideos = {
                        navController.navigate(Screen.Favoritos.crearRuta(3))
                    },
                    onNavigateToFavoritosPuntos = {
                        navController.navigate(Screen.Favoritos.crearRuta(4))
                    },
                    onNavigateToRegistro = { navController.navigate(Screen.RegistroPersona.route) },
                    onNavigateToGestion = { navController.navigate(Screen.Gestion.crearRuta()) },
                    onNavigateToContacto = { navController.navigate(Screen.Contacto.crearRuta()) },
                    onCambiarContrasena = { navController.navigate(Screen.CambiarContrasena.route) },
                    onEliminarCuenta = { navController.navigate(Screen.EliminarCuenta.route) }
                        )
                    }
                }
            }
                }
        }
        }
        if (pantallaError) {
            Surface(modifier = Modifier.fillMaxSize().clickable { }, color = CremaMarfil) {
                Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                    cl.duoc.mastermartini.ui.components.AvisoConexion(
                        mensaje = errorSincronizacion.orEmpty(),
                        procesando = actualizando,
                        onReintentar = solicitarActualizacion
                    )
                }
            }
        } else if ((!cargandoRemoto || actualizando) && errorSincronizacion != null && admiteActualizacion &&
            currentRoute?.startsWith("gestion") != true && currentRoute?.startsWith("contacto") != true &&
            currentRoute?.startsWith("perfil") != true) {
            Surface(modifier = Modifier.align(Alignment.TopCenter).fillMaxWidth(), color = CremaMarfil) {
                cl.duoc.mastermartini.ui.components.AvisoConexion(
                    mensaje = errorSincronizacion.orEmpty(),
                    procesando = actualizando,
                    onReintentar = solicitarActualizacion,
                    modifier = Modifier.padding(16.dp),
                    informacionPrevia = true
                )
            }
        } else if (pantallaCargando) {
            cl.duoc.mastermartini.ui.components.PantallaCarga(
                modifier = Modifier.fillMaxSize(),
                onDismiss = { mostrarPantallaCarga = false }
            )
        }
        }
        }
    }

    if (mostrarDialogoBusqueda && errorSincronizacion == null) {
        var terminoBusqueda by remember { mutableStateOf("") }
        androidx.compose.ui.window.Dialog(
            onDismissRequest = { mostrarDialogoBusqueda = false },
            properties = cl.duoc.mastermartini.ui.components.propiedadesDialogoAdaptable()
        ) {
            androidx.compose.material3.Surface(
                color = CremaMarfil,
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioTarjeta),
                modifier = cl.duoc.mastermartini.ui.components.anchoDialogoAdaptable(Modifier.fillMaxWidth())
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("¿Qué estás buscando?", color = VerdePino, fontWeight = FontWeight.Bold)
                    cl.duoc.mastermartini.ui.components.CampoBusquedaVoz(
                        terminoBusqueda, { terminoBusqueda = it }, "Productos, recetas, cursos o videos..."
                    )
                    Button(
                        onClick = {
                            mostrarDialogoBusqueda = false
                            navController.navigate(Screen.Explorar.crearRuta(terminoBusqueda))
                        },
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                        colors = ButtonDefaults.buttonColors(containerColor = VerdePino), shape = RoundedCornerShape(Dimensiones.radioBoton)
                    ) { Text("Buscar", color = Color.White) }
                    cl.duoc.mastermartini.ui.design.atoms.TextButton(
                        onClick = { mostrarDialogoBusqueda = false },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Cerrar", color = VerdePino) }
                }
            }
        }
    }

    if (mostrarDialogoIngreso) {
        GuestLoginRequiredDialog(
            onLogin = {
                mostrarDialogoIngreso = false
                contenidoViewModel.cerrarSesion {
                    authViewModel.limpiarFormularios()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            },
            onDismiss = { mostrarDialogoIngreso = false },
            reason = motivoDialogoIngreso
        )
    }

    if (mostrarDialogoNotificaciones) {
        DialogoNotificacionesMasterMartini(
            novedades = avisosVisibles,
            onEliminar = { id -> gestionViewModel.eliminarNotificacion(usuarioId, id) },
            onAbrir = { aviso ->
                val destino = aviso.rutaDestino.ifBlank {
                    when (aviso.tipo) {
                        cl.duoc.mastermartini.data.notification.TipoNotificacion.RESPUESTA -> if (esAdministrador) Screen.Gestion.crearRuta("Consultas") else Screen.Contacto.crearRuta()
                        cl.duoc.mastermartini.data.notification.TipoNotificacion.FAVORITOS -> Screen.Favoritos.crearRuta(0)
                        cl.duoc.mastermartini.data.notification.TipoNotificacion.INTERESES -> Screen.Explorar.crearRuta()
                        else -> Screen.Home.route
                    }
                }
                val rutaValida = destino == "home" || destino == "catalogo" || destino == "recetas" ||
                    destino == "cursos" || destino == "videos" || destino == "donde_comprar" ||
                    destino == "contacto" || (destino.startsWith("contacto?consultaId=") && destino.substringAfter("=").toIntOrNull() != null) || destino == "favoritos" || destino == "explorar" ||
                    destino.startsWith("detalle_producto/") && destino.substringAfter('/').toIntOrNull() != null ||
                    destino.startsWith("detalle_receta/") && destino.substringAfter('/').toIntOrNull() != null ||
                    destino.startsWith("detalle_contenido/") && destino.substringAfter('/').toIntOrNull() != null ||
                    destino == Screen.Gestion.crearRuta("Consultas") && esAdministrador ||
                    destino.startsWith("favoritos?tab=")
                mostrarDialogoNotificaciones = false
                navController.navigate(if (rutaValida) destino else Screen.Home.route) {
                    launchSingleTop = true
                }
            },
            onEliminarTodas = { gestionViewModel.eliminarTodasMisNotificaciones(usuarioId) },
            onDismiss = { mostrarDialogoNotificaciones = false }
        )
    }
    }
}
}
