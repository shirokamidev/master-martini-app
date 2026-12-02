package cl.duoc.mastermartini.presentation.dondecomprar

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed as gridItemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.repository.DistanciasRutaRepository
import cl.duoc.mastermartini.data.repository.PuntoFavoritoRepository
import cl.duoc.mastermartini.domain.model.DistanciaRuta
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.presentation.gestion.GestionViewModel
import cl.duoc.mastermartini.presentation.gestion.GestionViewModelFactory
import cl.duoc.mastermartini.ui.components.alinearTextoConCasilla
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority


fun abrirEnGoogleMaps(context: Context, tienda: AlmacenProductos) {
    val ruta = cl.duoc.mastermartini.ui.utils.EnlacesLocales.ruta(
        tienda.nombre, tienda.direccion, tienda.comuna
    )
    val googleMaps = Intent(Intent.ACTION_VIEW, ruta).apply {
        setPackage("com.google.android.apps.maps")
    }
    try {
        context.startActivity(googleMaps)
    } catch (excepcion: android.content.ActivityNotFoundException) {
        context.startActivity(Intent(Intent.ACTION_VIEW, ruta))
    }
}
@Composable
fun DondeComprarScreen(
    onBackClick: (() -> Unit)? = null,
    mostrarMapaInicial: Boolean = false,
    onMapaInicialProcesado: () -> Unit = {}
) {
    val context = LocalContext.current
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))
    val usuario by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuario?.id ?: 0
    val favoritosRepository = remember(context) { PuntoFavoritoRepository(context.applicationContext) }
    var puntosFavoritos by remember(usuarioId) { mutableStateOf(emptyList<cl.duoc.mastermartini.domain.model.UbicacionFavorita>()) }
    val revisionContenido = cl.duoc.mastermartini.ui.components.ValoracionesContenidoLocales.current
    val alcanceFavoritos = rememberCoroutineScope()
    LaunchedEffect(revisionContenido, usuarioId) {
        try {
            puntosFavoritos = favoritosRepository.obtener(usuarioId)
        } catch (cancelacion: kotlinx.coroutines.CancellationException) {
            throw cancelacion
        } catch (error: Exception) {
            android.widget.Toast.makeText(context, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron consultar los favoritos."), android.widget.Toast.LENGTH_SHORT).show()
        }
    }
    val gestionViewModel: GestionViewModel = viewModel(factory = GestionViewModelFactory(context.applicationContext))
    val puntosGuardados by gestionViewModel.puntosVenta.collectAsState(initial = emptyList())
    val usuariosGuardados by gestionViewModel.usuarios.collectAsState(initial = emptyList())
    val productosGuardados by gestionViewModel.productos.collectAsState(initial = emptyList())
    val relacionesGuardadas by gestionViewModel.productosEmpresa.collectAsState(initial = emptyList())

    var ubicacionActual by remember { mutableStateOf<Pair<Double, Double>?>(null) }
    var permisoConcedido by remember { mutableStateOf(false) }
    var textoBusqueda by remember { mutableStateOf("") }
    var filtroTipoSeleccionado by remember { mutableStateOf("Todos") }
    var mostrarMapaLocales by remember { mutableStateOf(mostrarMapaInicial) }
    LaunchedEffect(mostrarMapaInicial) {
        if (mostrarMapaInicial) {
            mostrarMapaLocales = true
            onMapaInicialProcesado()
        }
    }

    val tiposChips = listOf("Todos", "Supermercados", "Distribuidores Mayoristas")

    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    fun obtenerUbicacionGPS() {
        permisoConcedido = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (!permisoConcedido) ubicacionActual = null
    }

    val propietario = androidx.lifecycle.compose.LocalLifecycleOwner.current
    var ubicacionActiva by remember { mutableStateOf(propietario.lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)) }
    androidx.compose.runtime.DisposableEffect(propietario) {
        val observador = androidx.lifecycle.LifecycleEventObserver { _, evento ->
            if (evento == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                ubicacionActiva = true
                obtenerUbicacionGPS()
            } else if (evento == androidx.lifecycle.Lifecycle.Event.ON_PAUSE) {
                ubicacionActiva = false
            }
        }
        propietario.lifecycle.addObserver(observador)
        onDispose { propietario.lifecycle.removeObserver(observador) }
    }
    androidx.compose.runtime.DisposableEffect(permisoConcedido, fusedLocationClient, ubicacionActiva) {
        val callback = object : com.google.android.gms.location.LocationCallback() {
            override fun onLocationResult(resultado: com.google.android.gms.location.LocationResult) {
                resultado.lastLocation?.let { ubicacionActual = Pair(it.latitude, it.longitude) }
            }
        }
        if (permisoConcedido && ubicacionActiva) {
            try {
                val solicitud = com.google.android.gms.location.LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 5000L).build()
                fusedLocationClient.requestLocationUpdates(solicitud, callback, android.os.Looper.getMainLooper())
            } catch (error: SecurityException) {
                permisoConcedido = false
            }
        }
        onDispose { fusedLocationClient.removeLocationUpdates(callback) }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val concedido = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        permisoConcedido = concedido
        obtenerUbicacionGPS()
    }

    LaunchedEffect(Unit) {
        val fineLocationPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        val coarseLocationPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (fineLocationPermission || coarseLocationPermission) {
            permisoConcedido = true
            obtenerUbicacionGPS()
        } else {
            ubicacionActual = null
            permissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    val tiendasReales = remember {
        listOf(
            AlmacenProductos(
                nombre = "Express de Líder Manuel Montt",
                cadena = "Supermercado Líder",
                direccion = "Av. Manuel Montt 80",
                comuna = "Providencia",
                latitud = -33.42935,
                longitud = -70.61973,
                telefono = "600 600 9191",
                horario = "Lun a Sáb: 08:00 - 21:30, Dom: 08:00 - 21:00",
                esDistribuidorMayorista = false
            ),
            AlmacenProductos(
                nombre = "Express de Líder Nueva Providencia",
                cadena = "Supermercado Líder",
                direccion = "Av. Nueva Providencia 2249",
                comuna = "Providencia",
                latitud = -33.42282,
                longitud = -70.60853,
                telefono = "600 600 9191",
                horario = "Lun a Vie: 07:30 - 21:30, Sáb: 08:00 - 21:30, Dom: 08:30 - 21:00",
                esDistribuidorMayorista = false
            ),
            AlmacenProductos(
                nombre = "Supermercado Santa Isabel Portugal",
                cadena = "Supermercado Santa Isabel",
                direccion = "Portugal 112",
                comuna = "Santiago Centro",
                latitud = -33.4435,
                longitud = -70.6385,
                telefono = "600 400 3000",
                horario = "Lun a Vie: 08:30 - 20:00, Sáb y Dom: 09:00 - 20:00",
                esDistribuidorMayorista = false
            ),
            AlmacenProductos(
                nombre = "Supermercado Santa Isabel Bustamante",
                cadena = "Supermercado Santa Isabel",
                direccion = "Av. Vicuña Mackenna 1048",
                comuna = "Ñuñoa",
                latitud = -33.4551439,
                longitud = -70.6297232,
                telefono = "600 400 3000",
                horario = "Lun a Sáb: 08:30 - 21:00, Dom: 09:00 - 21:00",
                esDistribuidorMayorista = false
            ),
            AlmacenProductos(
                nombre = "Supermercado Unimarc Manuel Montt",
                cadena = "Supermercado Unimarc",
                direccion = "Av. Manuel Montt 1097",
                comuna = "Providencia",
                latitud = -33.4379894,
                longitud = -70.6159936,
                telefono = "600 600 0025",
                horario = "Lun a Sáb: 08:30 - 21:30, Dom: 09:00 - 21:30",
                esDistribuidorMayorista = false
            ),
            AlmacenProductos(
                nombre = "Supermercado Unimarc Diego Portales",
                cadena = "Supermercado Unimarc",
                direccion = "Av. Portugal 56",
                comuna = "Santiago Centro",
                latitud = -33.44093,
                longitud = -70.63964,
                telefono = "600 600 0025",
                horario = "Lun a Sáb: 08:30 - 21:00, Dom: 10:00 - 19:00",
                esDistribuidorMayorista = false
            ),
            AlmacenProductos(
                nombre = "Master Martini Chile (Casa Matriz)",
                cadena = "Distribuidor Central",
                direccion = "Av. Américo Vespucio 1385, Módulo 3",
                comuna = "Quilicura",
                latitud = -33.3921,
                longitud = -70.7380,
                telefono = "+56 2 26611700",
                horario = "Lun a Vie: 09:00 - 18:00",
                esDistribuidorMayorista = true
            ),
            AlmacenProductos(
                nombre = "Cherry Chile Productos Gastronómicos",
                cadena = "Distribuidor Oficial",
                direccion = "Av. Manuel Montt 088",
                comuna = "Providencia",
                latitud = -33.4295,
                longitud = -70.6198,
                telefono = "+56 9 9818 5589",
                horario = "Lun a Vie: 10:00 - 19:00, Sáb: 10:00 - 14:00",
                esDistribuidorMayorista = true
            ),
            AlmacenProductos(
                nombre = "Comercial Castro Lo Valledor Local 219",
                cadena = "Distribuidor Mayorista",
                direccion = "Av. Cerrillos 4030, Local 219",
                comuna = "Cerrillos",
                latitud = -33.4896771,
                longitud = -70.6888858,
                telefono = "+56 2 2355 6000",
                horario = "Lun a Sáb: 07:00 - 15:00",
                esDistribuidorMayorista = true
            )
        )
    }

    val puntosDeEmpresas = remember(puntosGuardados, usuariosGuardados, productosGuardados, relacionesGuardadas) {
        puntosGuardados.map { punto ->
            val empresa = usuariosGuardados.firstOrNull { it.id == punto.empresaId }
            val tiendaOriginal = tiendasReales.firstOrNull {
                it.nombre == punto.nombre
            }
            val nombresProductos = relacionesGuardadas
                .filter { it.empresaId == punto.empresaId }
                .mapNotNull { relacion -> productosGuardados.firstOrNull { it.id == relacion.productoId }?.nombre }
                .joinToString(", ")
            AlmacenProductos(
                nombre = punto.nombre,
                cadena = tiendaOriginal?.cadena ?: empresa?.nombre ?: "Punto de venta",
                direccion = punto.direccion,
                comuna = punto.comuna,
                latitud = punto.latitud,
                longitud = punto.longitud,
                telefono = punto.telefono,
                horario = tiendaOriginal?.horario ?: "Consultar al local",
                esDistribuidorMayorista = tiendaOriginal?.esDistribuidorMayorista ?: true,
                productosDisponibles = nombresProductos
            )
        }
    }
    val tiendasDisponibles = if (puntosDeEmpresas.isNotEmpty()) puntosDeEmpresas else tiendasReales

    val ubicacionGpsDisponible = permisoConcedido && ubicacionActual != null
    val latActual = ubicacionActual?.first
    val lngActual = ubicacionActual?.second

    var distanciasPorRuta by remember { mutableStateOf<Map<Int, DistanciaRuta>>(emptyMap()) }
    LaunchedEffect(ubicacionActual, tiendasDisponibles) {
        val posicion = ubicacionActual
        if (posicion == null) {
            distanciasPorRuta = emptyMap()
        } else {
            distanciasPorRuta = DistanciasRutaRepository().calcularDistancias(
                posicion.first,
                posicion.second,
                tiendasDisponibles.map { Pair(it.latitud, it.longitud) }
            )
        }
    }

    val tiendasFiltradas = remember(tiendasDisponibles, textoBusqueda, filtroTipoSeleccionado, distanciasPorRuta) {
        tiendasDisponibles
            .filter { item ->
                val coincideTipo = when (filtroTipoSeleccionado) {
                    "Supermercados" -> !item.esDistribuidorMayorista
                    "Distribuidores Mayoristas" -> item.esDistribuidorMayorista
                    else -> true
                }
                val coincideTexto = item.nombre.contains(textoBusqueda, ignoreCase = true) ||
                        item.cadena.contains(textoBusqueda, ignoreCase = true) ||
                        item.comuna.contains(textoBusqueda, ignoreCase = true) ||
                        item.direccion.contains(textoBusqueda, ignoreCase = true) ||
                        item.productosDisponibles.contains(textoBusqueda, ignoreCase = true)
                coincideTipo && coincideTexto
            }
            .sortedBy { tienda ->
                val indice = tiendasDisponibles.indexOf(tienda)
                distanciasPorRuta[indice]?.kilometros ?: Double.MAX_VALUE
            }
    }

    val columnas = cl.duoc.mastermartini.ui.utils.libraryColumnCount()

    LazyVerticalGrid(
        columns = GridCells.Fixed(columnas),
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.fillMaxWidth()) {
                if (onBackClick != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clickable { onBackClick() }
                            .padding(bottom = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = VerdePino
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Volver",
                            fontSize = EscalaTexto.etiqueta,
                            fontWeight = FontWeight.SemiBold,
                            color = VerdePino
                        )
                    }
                }

                cl.duoc.mastermartini.ui.components.EncabezadoColeccion(
                    subtitulo = "RED DE DISTRIBUCIÓN",
                    titulo = "Puntos de Venta & Distribuidores",
                    descripcion = "Encuentra puntos de venta y distribuidores. Las distancias y tiempos se estiman por carretera cuando la ruta está disponible."
                )

            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                colors = CardDefaults.cardColors(
                    containerColor = if (permisoConcedido) VerdePinoContenedor.copy(alpha = 0.5f) else CremaCampo
                ),
                border = BorderStroke(
                    1.dp,
                    if (permisoConcedido) VerdePino.copy(alpha = 0.3f) else DoradoCaramelo
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(if (permisoConcedido) VerdePino else DoradoCaramelo),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (permisoConcedido) Icons.Default.MyLocation else Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.alinearTextoConCasilla(20.sp, 36.dp)) {
                            Text(
                                text = if (ubicacionGpsDisponible) "Ubicación GPS disponible" else if (permisoConcedido) "Buscando ubicación GPS…" else "Ubicación no disponible",
                                fontSize = EscalaTexto.secundario,
                                lineHeight = EspaciadoLineasTexto.linea20,
                                fontWeight = FontWeight.Bold,
                                color = TextoPrincipal
                            )
                            Text(
                                text = if (ubicacionGpsDisponible)
                                    "Las rutas por carretera se calculan cuando hay conexión"
                                else
                                    "Activa la ubicación para consultar los locales más cercanos.",
                                fontSize = EscalaTexto.pequeno,
                                color = TextoSecundario
                            )
                        }
                    }

                    if (!permisoConcedido) {
                        Button(
                            onClick = {
                                permissionLauncher.launch(
                                    arrayOf(
                                        Manifest.permission.ACCESS_FINE_LOCATION,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    )
                                )
                            },
                            shape = RoundedCornerShape(Dimensiones.radioBoton),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DoradoCaramelo,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp), modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo)
                        ) {
                            Text("Activar GPS", fontSize = EscalaTexto.pequeno, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            cl.duoc.mastermartini.ui.components.CampoBusquedaVoz(
                textoBusqueda, { textoBusqueda = it }, "Buscar supermercado, distribuidor o comuna..."
            )
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tiposChips) { chip ->
                    cl.duoc.mastermartini.ui.components.OpcionFiltro(
                        texto = chip,
                        seleccionado = chip == filtroTipoSeleccionado,
                        onClick = { filtroTipoSeleccionado = chip }
                    )
                }
            }
        }

        if (tiendasFiltradas.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = "No se encontraron puntos de venta con los filtros seleccionados.",
                    modifier = Modifier.padding(vertical = 18.dp),
                    color = TextoSecundario
                )
            }
        } else {
            gridItemsIndexed(tiendasFiltradas, key = { _, tienda -> tienda.nombre + tienda.direccion }) { _, tienda ->
                val indiceTienda = tiendasDisponibles.indexOf(tienda)
                TarjetaPuntoVenta(
                    tienda = tienda,
                    modifier = Modifier,
                    distanciaRuta = distanciasPorRuta[indiceTienda],
                    onComoLlegarClick = { abrirEnGoogleMaps(context, tienda) },
                    esFavorito = puntosFavoritos.any { it.nombre == tienda.nombre && it.direccion == tienda.direccion },
                    onFavorito = {
                        val yaGuardado = puntosFavoritos.any { it.nombre == tienda.nombre && it.direccion == tienda.direccion }
                        alcanceFavoritos.launch {
                            try {
                                puntosFavoritos = favoritosRepository.cambiar(usuarioId, tienda.comoFavorito())
                                if (!yaGuardado) {
                                }
                            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                throw cancelacion
                            } catch (error: Exception) {
                                android.widget.Toast.makeText(context, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo actualizar el favorito."), android.widget.Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    onLlamarClick = {
                        try {
                            val telefono = tienda.telefono.replace(" ", "")
                            context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$telefono")))
                        } catch (_: Exception) {
                        }
                    }
                )
            }
        }
    }
    androidx.compose.runtime.LaunchedEffect(mostrarMapaLocales) {
        if (mostrarMapaLocales) {
            mostrarMapaLocales = false
            try {
                val consulta = Uri.encode("Supermercados y distribuidores de Master Martini Chile")
                val enlace = Uri.parse("https://www.google.com/maps/search/?api=1&query=$consulta")
                context.startActivity(Intent(Intent.ACTION_VIEW, enlace))
            } catch (_: Exception) {
            }
        }
    }
}
