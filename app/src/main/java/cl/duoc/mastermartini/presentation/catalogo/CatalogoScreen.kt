package cl.duoc.mastermartini.presentation.catalogo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items as itemsHorizontales
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.domain.model.ResumenValoracionProducto
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.presentation.gestion.CategoriasProductoViewModel
import cl.duoc.mastermartini.presentation.gestion.CategoriasProductoViewModelFactory
import cl.duoc.mastermartini.ui.components.OpcionFiltro
import cl.duoc.mastermartini.ui.components.FiltrosBiblioteca
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
fun CatalogoScreen(
    categoriaInicial: String? = null,
    onNavigateToDetalle: (Int) -> Unit,
    onNavigateToDondeComprar: (() -> Unit)?
) {
    val context = LocalContext.current
    val escalaTexto = androidx.compose.ui.platform.LocalDensity.current.fontScale
    val columnas = if (androidx.compose.ui.platform.LocalConfiguration.current.orientation ==
        android.content.res.Configuration.ORIENTATION_LANDSCAPE) {
        2
    } else if (escalaTexto >= 1.25f) {
        1
    } else {
        2
    }
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))
    val categoriasViewModel: CategoriasProductoViewModel = viewModel(
        factory = CategoriasProductoViewModelFactory(context.applicationContext)
    )
    val categoriasRegistradas by categoriasViewModel.categorias.collectAsState(initial = emptyList())

    val usuarioEntity by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioEntity?.id ?: 0
    val idsFavoritos by contenidoViewModel.idsProductosFavoritos(usuarioId).collectAsState(initial = emptyList())

    val productos by contenidoViewModel.productos.collectAsState(initial = emptyList())
    val valoraciones by contenidoViewModel.valoracionesProductos.collectAsState(initial = emptyList())

    var textoBusqueda by remember { mutableStateOf("") }

    val chipInicial = remember(categoriaInicial) {
        when {
            categoriaInicial == null -> "Todos"
            categoriaInicial.contains("Chocolate", ignoreCase = true) -> "Chocolates"
            categoriaInicial.contains("Crema", ignoreCase = true) -> "Cremas"
            categoriaInicial.contains("Margarina", ignoreCase = true) -> "Margarinas"
            categoriaInicial.contains("Gelato", ignoreCase = true) ||
                    categoriaInicial.contains("Premezcla", ignoreCase = true) -> "Premezclas"
            else -> "Todos"
        }
    }

    var categoriaSeleccionada by remember(categoriaInicial) { mutableStateOf(chipInicial) }

    val categoriasChips = FiltrosBiblioteca.opciones(
        categoriasRegistradas.map { it.nombre },
        productos.map { it.linea }
    )
    val intereses = usuarioEntity?.interesesContenido.orEmpty().split(",")
        .map { it.trim() }.filter { it.isNotBlank() }

    val productosFiltrados = remember(productos, textoBusqueda, categoriaSeleccionada, idsFavoritos, intereses, categoriaInicial, chipInicial) {
        productos.filter { producto ->

            val coincideCategoria = when (categoriaSeleccionada) {
                "Todos" -> true
                "Favoritos" -> idsFavoritos.contains(producto.id)
                "Mis intereses" -> intereses.any { interes ->
                    producto.linea.contains(interes, ignoreCase = true) ||
                        producto.nombre.contains(interes, ignoreCase = true) ||
                        (interes.contains("Panadería", true) && producto.linea.contains("Bollería", true)) ||
                        (interes.contains("Pastelería", true) && producto.linea.contains("Crema", true))
                }
                else -> producto.linea.equals(categoriaSeleccionada, ignoreCase = true) ||
                    (categoriaInicial != null && categoriaSeleccionada == chipInicial &&
                        producto.linea.contains(categoriaSeleccionada.removeSuffix("s"), ignoreCase = true))
            }

            val coincideTexto = if (textoBusqueda.isBlank()) {
                true
            } else {
                producto.nombre.contains(textoBusqueda, ignoreCase = true) ||
                        producto.linea.contains(textoBusqueda, ignoreCase = true) ||
                        producto.descripcion.contains(textoBusqueda, ignoreCase = true) ||
                        producto.sku.contains(textoBusqueda, ignoreCase = true)
            }

            coincideCategoria && coincideTexto
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(columnas),
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.fillMaxWidth()) {
                cl.duoc.mastermartini.ui.components.EncabezadoColeccion(
                    subtitulo = "INSUMOS PARA PROFESIONALES",
                    titulo = "Materias Primas de Excelencia",
                    descripcion = "Descubre insumos profesionales, consulta sus especificaciones y encuentra puntos de venta."
                )
                Spacer(modifier = Modifier.height(12.dp))

                cl.duoc.mastermartini.ui.components.CampoBusquedaVoz(
                    textoBusqueda, { textoBusqueda = it }, "Buscar producto, línea o código..."
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsHorizontales(categoriasChips) { categoria ->
                        val seleccionado = categoriaSeleccionada == categoria
                        OpcionFiltro(
                            texto = categoria,
                            seleccionado = seleccionado,
                            onClick = { categoriaSeleccionada = categoria }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))
            }
        }
        if (productosFiltrados.isEmpty()) {
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                Text("No se encontraron productos. Prueba otra búsqueda o selecciona Todos.",
                    color = TextoSecundario, modifier = Modifier.padding(vertical = 20.dp))
            }
        } else {
            itemsIndexed(productosFiltrados, key = { _, producto -> producto.id }) { _, producto ->
                val esFav = idsFavoritos.contains(producto.id)
                CatalogoProductoCard(
                    producto = producto,
                    modifier = Modifier,
                    esFavorito = esFav,
                    valoracion = ResumenValoracionProducto.calcular(producto, valoraciones),
                    onClick = { onNavigateToDetalle(producto.id) },
                    onToggleFavorito = {
                        contenidoViewModel.cambiarFavoritoProducto(usuarioId, producto.id, esFav)
                    },
                    onDondeComprarClick = onNavigateToDondeComprar
                )
            }
        }
    }
}

@Composable
fun CatalogoProductoCard(
    producto: ProductoEntity,
    esFavorito: Boolean = false,
    valoracion: Float = 4.5f,
    onClick: () -> Unit,
    onToggleFavorito: () -> Unit,
    onDondeComprarClick: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    cl.duoc.mastermartini.ui.design.organisms.TarjetaProducto(
        producto = producto,
        esFavorito = esFavorito,
        valoracion = valoracion,
        onClick = onClick,
        onToggleFavorito = onToggleFavorito,
        onDondeComprarClick = onDondeComprarClick,
        modifier = modifier.fillMaxWidth()
    )
}
