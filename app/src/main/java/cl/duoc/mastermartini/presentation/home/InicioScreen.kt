package cl.duoc.mastermartini.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.domain.model.ResumenValoracionContenido
import cl.duoc.mastermartini.domain.model.ResumenValoracionProducto
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import cl.duoc.mastermartini.ui.utils.getWindowWidthSizeClass


@Composable
fun InicioScreen(
    onNavigateToCatalogo: (String?) -> Unit,
    onNavigateToRecetas: () -> Unit,
    onNavigateToCursos: () -> Unit,
    onNavigateToVideos: () -> Unit,
    onNavigateToExplorar: () -> Unit,
    onNavigateToDondeComprar: (() -> Unit)?,
    onNavigateToScanner: (() -> Unit)?,
    onNavigateToDetalleProducto: (Int) -> Unit,
    onNavigateToDetalleReceta: (Int) -> Unit
) {
    val context = LocalContext.current
    val anchoTarjeta = when (getWindowWidthSizeClass()) {
        WindowWidthSizeClass.Compact -> 244.dp
        WindowWidthSizeClass.Medium -> 220.dp
        else -> 240.dp
    }
    val coroutineScope = rememberCoroutineScope()
    val estadoDestacados = rememberLazyListState()
    LaunchedEffect(Unit) { estadoDestacados.scrollToItem(0) }
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))

    val usuarioEntity by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioEntity?.id ?: 0
    val idsProductosFavoritos by contenidoViewModel.idsProductosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val idsRecetasFavoritas by contenidoViewModel.idsRecetasFavoritas(usuarioId).collectAsState(initial = emptyList())
    val productos by contenidoViewModel.productos.collectAsState(initial = emptyList())
    val valoracionesProductos by contenidoViewModel.valoracionesProductos.collectAsState(initial = emptyList())
    val valoracionesContenido by contenidoViewModel.valoracionesContenido.collectAsState(initial = emptyList())
    val destacados = remember(productos, valoracionesProductos) {
        productos.sortedWith(
            compareByDescending<ProductoEntity> { ResumenValoracionProducto.calcular(it, valoracionesProductos) }
                .thenBy { it.id }
        ).take(2)
    }
    val recetas by contenidoViewModel.recetas.collectAsState(initial = emptyList())

    val recetaDestacada = remember(recetas, valoracionesContenido) {
        recetas.sortedWith(
            compareByDescending<RecetaEntity> {
                ResumenValoracionContenido.promedio("RECETA", it.id, valoracionesContenido)
            }.thenBy { it.id }
        ).firstOrNull()
    }

    val nombreUsuario = when {
        usuarioEntity?.tipoCuenta.equals("EMPRESA", ignoreCase = true) ->
            usuarioEntity?.razonSocial ?: "Empresa"
        usuarioEntity != null ->
            usuarioEntity?.nombre?.split(" ")?.firstOrNull() ?: "Maestro"
        else -> "Visitante"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        item {
            Text(
                text = "¡Hola, $nombreUsuario! Descubre lo nuevo para ti",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = Gotham,
                    fontWeight = FontWeight.Bold,
                    color = VerdePinoOscuro
                ),
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
            )
        }

        item {
            HeroBannerMasterMartini(
                onExplorarCatalogoClick = { onNavigateToCatalogo(null) }
            )
        }


        if (onNavigateToDondeComprar != null || onNavigateToScanner != null) item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Herramientas de Taller",
                    fontSize = EscalaTexto.subtitulo,
                    fontWeight = FontWeight.Bold,
                    color = TextoPrincipal
                )
                Text(
                    text = "Encuentra productos y consulta sus fichas técnicas",
                    fontSize = EscalaTexto.detalle,
                    color = TextoSecundario
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    if (onNavigateToDondeComprar != null) TarjetaAccesoRapido(
                        titulo = "Dónde comprar",
                        subtitulo = "Encuentra locales cerca de ti",
                        icono = Icons.Default.LocationOn,
                        iconoColor = VerdePino,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToDondeComprar
                    )

                    if (onNavigateToScanner != null) TarjetaAccesoRapido(
                        titulo = "Escanear producto",
                        subtitulo = "Consulta por código de barras",
                        icono = Icons.Default.QrCodeScanner,
                        iconoColor = DoradoCaramelo,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToScanner
                    )
                }
            }
        }

        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "Aprende con Master Martini",
                    color = VerdePino,
                    fontWeight = FontWeight.Bold,
                    fontSize = EscalaTexto.tituloTarjeta
                )
                Text(
                    "Cursos y videos técnicos para seguir perfeccionando tus preparaciones.",
                    color = TextoSecundario
                )
                cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                    "Explorar cursos técnicos", onNavigateToCursos
                )

            }
        }

        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Recipe Destacada del Atelier",
                    fontSize = EscalaTexto.tituloTarjeta,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Gotham,
                    color = TextoPrincipal
                )
                Text(
                    text = "Técnicas culinarias explicadas paso a paso por nuestros Chefs Asesores",
                    fontSize = EscalaTexto.etiqueta,
                    color = TextoSecundario
                )

                Spacer(modifier = Modifier.height(10.dp))

                TarjetaRecetaDestacada(
                    receta = recetaDestacada,
                    onVerRecetaClick = onNavigateToDetalleReceta,
                    esFavorita = recetaDestacada != null && idsRecetasFavoritas.contains(recetaDestacada.id),
                    onCambiarFavorito = {
                        val actual = recetaDestacada
                        if (actual != null) {
                            contenidoViewModel.cambiarFavoritoReceta(
                                usuarioId, actual.id, idsRecetasFavoritas.contains(actual.id)
                            )
                        }
                    }
                )
            }
        }

        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                val fuenteGrande = androidx.compose.ui.platform.LocalDensity.current.fontScale >= 1.22f
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Productos Destacados",
                            fontSize = EscalaTexto.tituloTarjeta,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )
                        Text(
                            text = "Materias primas preferidas por maestros pasteleros",
                            fontSize = EscalaTexto.detalle,
                            color = TextoSecundario
                        )
                    }

                    if (!fuenteGrande) Text(
                        text = "Ver todo",
                        fontSize = EscalaTexto.secundario,
                        fontWeight = FontWeight.SemiBold,
                        color = VerdePino,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier
                            .padding(top = 3.dp)
                            .clickable { onNavigateToCatalogo(null) }
                    )
                    }
                    if (fuenteGrande) {
                        cl.duoc.mastermartini.ui.design.atoms.TextButton(
                            onClick = { onNavigateToCatalogo(null) },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Ver todo el catálogo", color = VerdePino)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (productos.isEmpty()) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                        border = BorderStroke(1.dp, BordeLino),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun)
                    ) {
                        Text(
                            text = "Cargando catálogo maestro de productos...",
                            modifier = Modifier.padding(20.dp),
                            color = TextoSecundario,
                            fontSize = EscalaTexto.secundario
                        )
                    }
                } else {
                    androidx.compose.foundation.layout.BoxWithConstraints(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val tarjetasEnColumna = androidx.compose.ui.platform.LocalConfiguration.current.orientation !=
                            android.content.res.Configuration.ORIENTATION_LANDSCAPE &&
                            androidx.compose.ui.platform.LocalDensity.current.fontScale >= 1.25f
                        val anchoDisponible = if (tarjetasEnColumna) maxWidth else (maxWidth - 12.dp) / 2
                        val contenidoTarjetas: @Composable () -> Unit = {
                            destacados.forEach { producto ->
                                val esFav = idsProductosFavoritos.contains(producto.id)
                                TarjetaProductoDestacado(
                                    producto = producto,
                                    modifier = Modifier,
                                    anchoTarjeta = anchoDisponible,
                                    valoracion = ResumenValoracionProducto.calcular(producto, valoracionesProductos),
                                    esFavorito = esFav,
                                    onCardClick = { onNavigateToDetalleProducto(producto.id) },
                                    onToggleFavorito = {
                                        contenidoViewModel.cambiarFavoritoProducto(usuarioId, producto.id, esFav)
                                    },
                                    onDondeComprarClick = onNavigateToDondeComprar
                                )
                            }
                        }
                        if (tarjetasEnColumna) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) { contenidoTarjetas() }
                        } else {
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) { contenidoTarjetas() }
                        }
                    }
                }
            }
        }



    }
}
