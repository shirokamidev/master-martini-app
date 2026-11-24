package cl.duoc.mastermartini.presentation.favoritos

import android.content.Intent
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.School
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.repository.PuntoFavoritoRepository
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.presentation.recetas.DescripcionReceta
import cl.duoc.mastermartini.presentation.recetas.AyudanteImagenReceta
import cl.duoc.mastermartini.ui.components.ValoracionesContenidoLocales
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.design.organisms.TarjetaFavorito
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.utils.UtilidadesImagenProducto
import cl.duoc.mastermartini.ui.utils.libraryColumnCount


@Composable
fun FavoritosScreen(
    tabInicial: Int = 0,
    onNavigateToCatalogo: () -> Unit,
    onNavigateToRecetas: () -> Unit,
    onNavigateToDetalleProducto: (Int) -> Unit,
    onNavigateToDetalleReceta: (Int) -> Unit,
    onNavigateToCurso: (Int) -> Unit = {},
    onNavigateToCursos: () -> Unit = {},
    onNavigateToVideos: () -> Unit = {},
    onNavigateToDondeComprar: () -> Unit = {},
    onNavigateToLogin: () -> Unit = {}
) {
    val context = LocalContext.current
    val viewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))
    val usuario by viewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuario?.id ?: 0
    val puntosRepository = remember(context) { PuntoFavoritoRepository(context.applicationContext) }
    var puntos by remember(usuarioId) { mutableStateOf(emptyList<cl.duoc.mastermartini.domain.model.UbicacionFavorita>()) }
    val revisionContenido = ValoracionesContenidoLocales.current
    val alcanceFavoritos = rememberCoroutineScope()
    LaunchedEffect(revisionContenido, usuarioId) {
        try {
            puntos = puntosRepository.obtener(usuarioId)
        } catch (cancelacion: kotlinx.coroutines.CancellationException) {
            throw cancelacion
        } catch (error: Exception) {
            android.widget.Toast.makeText(context, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron consultar los favoritos."), android.widget.Toast.LENGTH_SHORT).show()
        }
    }
    val productos by viewModel.productosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val recetas by viewModel.recetasFavoritas(usuarioId).collectAsState(initial = emptyList())
    val cursos by viewModel.cursosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val videos by viewModel.videosFavoritos(usuarioId).collectAsState(initial = emptyList())
    var pestana by rememberSaveable(tabInicial) { mutableIntStateOf(tabInicial) }
    val columnas = libraryColumnCount()

    if (usuarioId <= 0) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            modifier = Modifier.fillMaxSize().background(CremaMarfil),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("SELECCIÓN PERSONAL DEL MAESTRO", color = DoradoCaramelo, fontWeight = FontWeight.Bold)
                    Text("Mis favoritos", color = VerdePino, fontSize = EscalaTexto.tituloSeccion, fontWeight = FontWeight.Bold)
                }
            }
            item {
                cl.duoc.mastermartini.ui.components.GuestFavoritesMessage(onNavigateToLogin)
            }
        }
        return
    }

    val espacios = 12.dp

    LazyVerticalGrid(
        columns = GridCells.Fixed(columnas),
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(espacios),
        verticalArrangement = Arrangement.spacedBy(espacios)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Text(
                    text = "SELECCIÓN PERSONAL DEL MAESTRO",
                    fontSize = EscalaTexto.pequeno,
                    fontWeight = FontWeight.Bold,
                    color = DoradoCaramelo,
                    letterSpacing = EscalaEspaciadoLetras.valor1_3
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Mis favoritos",
                    fontSize = EscalaTexto.tituloSeccion,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Gotham,
                    color = VerdePino
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    listOf("Productos", "Recetas", "Cursos", "Videos", "Puntos").forEachIndexed { indice, nombre ->
                        val seleccionado = pestana == indice
                        Column(
                            modifier = Modifier.weight(1f)
                                .clickable { pestana = indice }
                                .height(48.dp)
                                .padding(vertical = 3.dp)
                                .drawBehind {
                                    if (seleccionado) {
                                        val grosor = 3.dp.toPx()
                                        drawLine(VerdePino, Offset(0f, size.height - grosor / 2),
                                            Offset(size.width, size.height - grosor / 2), grosor)
                                    }
                                },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = nombre,
                                fontSize = (12f / androidx.compose.ui.platform.LocalDensity.current.fontScale.coerceAtLeast(1f)).sp,
                                fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Medium,
                                color = if (seleccionado) VerdePino else TextoSecundario,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                softWrap = true,
                                modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
        if (pestana == 0) {
            if (productos.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EstadoVacioFavoritos("Aún no tienes productos guardados.",
                        "Explorar catálogo", Icons.AutoMirrored.Filled.MenuBook, onNavigateToCatalogo)
                }
            } else {
                itemsIndexed(productos, key = { _, producto -> producto.id }) { _, producto ->
                    TarjetaFavorito(
                        modifier = Modifier,
                        titulo = producto.nombre,
                        etiqueta = producto.linea,
                        descripcion = producto.descripcion,
                        imagen = UtilidadesImagenProducto.obtenerUrl(producto),
                        accion = "Ver ficha técnica",
                        icono = Icons.Default.Inventory2,
                        onAbrir = { onNavigateToDetalleProducto(producto.id) },
                        onQuitar = { viewModel.quitarFavoritoProducto(usuarioId, producto.id) }
                    )
                }
            }
        } else if (pestana == 1) {
            if (recetas.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EstadoVacioFavoritos("Aún no tienes recetas guardadas.",
                        "Explorar recetas", Icons.Default.RestaurantMenu, onNavigateToRecetas)
                }
            } else {
                itemsIndexed(recetas, key = { _, receta -> receta.id }) { _, receta ->
                    TarjetaFavorito(
                        modifier = Modifier,
                        titulo = receta.titulo,
                        etiqueta = receta.categoria,
                        descripcion = DescripcionReceta.obtener(receta),
                        imagen = AyudanteImagenReceta.obtenerImagenReceta(receta),
                        accion = "Ver receta",
                        icono = Icons.Default.RestaurantMenu,
                        onAbrir = { onNavigateToDetalleReceta(receta.id) },
                        onQuitar = { viewModel.quitarFavoritoReceta(usuarioId, receta.id) }
                    )
                }
            }
        } else if (pestana == 2 || pestana == 3) {
            val contenidos = if (pestana == 2) cursos else videos
            if (contenidos.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EstadoVacioFavoritos(
                        if (pestana == 2) "Aún no tienes cursos guardados." else "Aún no tienes videos guardados.",
                        if (pestana == 2) "Explorar cursos" else "Explorar videos",
                        Icons.AutoMirrored.Filled.MenuBook,
                        if (pestana == 2) onNavigateToCursos else onNavigateToVideos
                    )
                }
            } else {
                itemsIndexed(contenidos, key = { _, contenido -> contenido.id }) { _, contenido ->
                    TarjetaFavorito(
                        modifier = Modifier,
                        titulo = contenido.titulo,
                        etiqueta = contenido.categoria,
                        descripcion = contenido.descripcion,
                        imagen = contenido.imagenUri,
                        accion = if (pestana == 2) "Ver curso" else "Ver video",
                        icono = if (pestana == 2) Icons.Default.School else Icons.Default.PlayCircle,
                        onAbrir = { onNavigateToCurso(contenido.id) },
                        onQuitar = {
                            if (pestana == 2) viewModel.quitarFavoritoCurso(usuarioId, contenido.id)
                            else viewModel.quitarFavoritoVideo(usuarioId, contenido.id)
                        }
                    )
                }
            }
        } else {
            if (puntos.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    EstadoVacioFavoritos("Aún no tienes puntos de venta guardados.",
                        "Explorar puntos de venta", Icons.Default.Place, onNavigateToDondeComprar)
                }
            } else {
                itemsIndexed(puntos, key = { _, punto -> punto.clave }) { _, punto ->
                    TarjetaFavorito(
                        modifier = Modifier,
                        titulo = punto.nombre,
                        etiqueta = punto.cadena,
                        descripcion = "${punto.direccion}, ${punto.comuna} · ${punto.horario.ifBlank { cl.duoc.mastermartini.domain.model.HorarioLocalVenta.obtener(punto.direccion) }}",
                        imagen = null,
                        accion = "Ver punto en Google Maps",
                        onAbrir = {
                            val url = cl.duoc.mastermartini.ui.utils.EnlacesLocales.punto(
                                punto.nombre, punto.direccion, punto.comuna
                            )
                            context.startActivity(Intent(Intent.ACTION_VIEW, url))
                        },
                        onQuitar = {
                            alcanceFavoritos.launch {
                                try {
                                    puntos = puntosRepository.cambiar(usuarioId, punto)
                                } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                    throw cancelacion
                                } catch (error: Exception) {
                                    android.widget.Toast.makeText(context, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo quitar el favorito."), android.widget.Toast.LENGTH_SHORT).show()
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun EstadoVacioFavoritos(
    mensaje: String,
    textoBoton: String,
    icono: androidx.compose.ui.graphics.vector.ImageVector,
    onExplorarClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, start = 6.dp, end = 6.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioTarjeta),
            colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
            border = BorderStroke(1.dp, BordeLino),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(DoradoCaramelo.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = DoradoCaramelo,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Text(
                    text = "Aún no tienes elementos guardados en tu selección",
                    fontSize = EscalaTexto.cuerpo,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Gotham,
                    color = TextoPrincipal,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = mensaje,
                    fontSize = EscalaTexto.detalle,
                    color = TextoSecundario,
                    textAlign = TextAlign.Center,
                    lineHeight = EspaciadoLineasTexto.linea17
                )

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = onExplorarClick,
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                    shape = RoundedCornerShape(Dimensiones.radioBoton),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdePino,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Icon(
                        imageVector = icono,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = textoBoton,
                        fontSize = EscalaTexto.detalle,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
