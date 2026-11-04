package cl.duoc.mastermartini.presentation.explorar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.domain.model.ResumenValoracionProducto
import cl.duoc.mastermartini.presentation.catalogo.CatalogoProductoCard
import cl.duoc.mastermartini.presentation.contenido.ContenidoTecnicoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoTecnicoViewModelFactory
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.presentation.gestion.CategoriasProductoViewModel
import cl.duoc.mastermartini.presentation.gestion.CategoriasProductoViewModelFactory
import cl.duoc.mastermartini.presentation.recetas.RecipeCard
import cl.duoc.mastermartini.ui.components.OpcionFiltro
import cl.duoc.mastermartini.ui.components.FiltrosBiblioteca
import cl.duoc.mastermartini.ui.design.molecules.BusquedaContenido
import cl.duoc.mastermartini.ui.design.organisms.TarjetaContenidoTecnico
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
fun ExplorarScreen(
    busquedaInicial: String = "",
    onAbrirReceta: (Int) -> Unit,
    onAbrirContenido: (Int) -> Unit,
    onAbrirProducto: (Int) -> Unit = {},
    onDondeComprar: () -> Unit = {}
) {
    val contexto = LocalContext.current.applicationContext
    val recetasViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(contexto))
    val contenidosViewModel: ContenidoTecnicoViewModel = viewModel(factory = ContenidoTecnicoViewModelFactory(contexto))
    val categoriasViewModel: CategoriasProductoViewModel = viewModel(factory = CategoriasProductoViewModelFactory(contexto))
    val recetas by recetasViewModel.recetas.collectAsState(initial = emptyList())
    val autores by recetasViewModel.usuarios.collectAsState(initial = emptyList())
    val productos by recetasViewModel.productos.collectAsState(initial = emptyList())
    val valoraciones by recetasViewModel.valoracionesProductos.collectAsState(initial = emptyList())
    val categoriasProductos by categoriasViewModel.categorias.collectAsState(initial = emptyList())
    val categoriasRecetas by recetasViewModel.categoriasReceta.collectAsState(initial = emptyList())
    val contenidos by contenidosViewModel.contenidos.collectAsState(initial = emptyList())
    val usuario by recetasViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuario?.id ?: 0
    val recetasFavoritas by recetasViewModel.idsRecetasFavoritas(usuarioId).collectAsState(initial = emptyList())
    val productosFavoritos by recetasViewModel.idsProductosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val cursosFavoritos by recetasViewModel.idsCursosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val videosFavoritos by recetasViewModel.idsVideosFavoritos(usuarioId).collectAsState(initial = emptyList())
    var busqueda by rememberSaveable(busquedaInicial) { mutableStateOf(busquedaInicial) }
    var filtroSeleccionado by rememberSaveable { mutableStateOf("Todos") }
    val intereses = usuario?.interesesContenido.orEmpty().split(",")
        .map { it.trim() }.filter { it.isNotBlank() }
    val contenidosPublicados = contenidos.filter { it.publicado && it.tipo in listOf("CURSO", "VIDEO") }
    val filtros = FiltrosBiblioteca.opciones(
        categoriasProductos.map { it.nombre },
        productos.map { it.linea },
        categoriasRecetas.map { it.nombre },
        recetas.map { it.categoria },
        contenidosPublicados.map { it.categoria }
    )

    val productosFiltrados = productos.filter { producto ->
        val coincideBusqueda = busqueda.isBlank() ||
            producto.nombre.contains(busqueda, true) ||
            producto.linea.contains(busqueda, true) ||
            producto.descripcion.contains(busqueda, true) ||
            producto.sku.contains(busqueda, true) ||
            producto.codigoBarras.contains(busqueda, true)
        val coincideFiltro = when (filtroSeleccionado) {
            "Todos" -> true
            "Favoritos" -> productosFavoritos.contains(producto.id)
            "Mis intereses" -> intereses.any { interes ->
                producto.linea.contains(interes, true) || producto.nombre.contains(interes, true)
            }
            else -> producto.linea.equals(filtroSeleccionado, true)
        }
        coincideBusqueda && coincideFiltro
    }
    val recetasFiltradas = recetas.filter { receta ->
        val coincideBusqueda = busqueda.isBlank() ||
            receta.titulo.contains(busqueda, true) ||
            receta.categoria.contains(busqueda, true) ||
            receta.productoEstrella.contains(busqueda, true) ||
            receta.pasoAPaso.contains(busqueda, true) ||
            receta.descripcion.contains(busqueda, true) ||
            receta.ingredientes.contains(busqueda, true)
        val coincideFiltro = when (filtroSeleccionado) {
            "Todos" -> true
            "Favoritos" -> recetasFavoritas.contains(receta.id)
            "Mis intereses" -> intereses.any { interes ->
                receta.categoria.contains(interes, true) || interes.contains(receta.categoria, true)
            }
            else -> receta.categoria.equals(filtroSeleccionado, true)
        }
        coincideBusqueda && coincideFiltro
    }
    val contenidosFiltrados = contenidosPublicados.filter { contenido ->
        val coincideBusqueda = busqueda.isBlank() ||
            contenido.titulo.contains(busqueda, true) ||
            contenido.categoria.contains(busqueda, true) ||
            contenido.descripcion.contains(busqueda, true)
        val favoritosContenido = if (contenido.tipo == "CURSO") cursosFavoritos else videosFavoritos
        val coincideFiltro = when (filtroSeleccionado) {
            "Todos" -> true
            "Favoritos" -> favoritosContenido.contains(contenido.id)
            "Mis intereses" -> intereses.any { interes ->
                contenido.categoria.contains(interes, true) || interes.contains(contenido.categoria, true)
            }
            else -> contenido.categoria.equals(filtroSeleccionado, true)
        }
        coincideBusqueda && coincideFiltro
    }

    val columnas = cl.duoc.mastermartini.ui.utils.libraryColumnCount()

    LazyVerticalGrid(
        columns = GridCells.Fixed(columnas),
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                cl.duoc.mastermartini.ui.components.EncabezadoColeccion(
                    subtitulo = "BIBLIOTECA DEL ATELIER",
                    titulo = "Explorar el Atelier",
                    descripcion = "Encuentra productos, recetas, videos y cursos para tu especialidad."
                )
                BusquedaContenido(busqueda, { busqueda = it }, "Buscar título, categoría o ingrediente")
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filtros) { opcion ->
                        OpcionFiltro(
                            texto = opcion,
                            seleccionado = filtroSeleccionado == opcion,
                            onClick = { filtroSeleccionado = opcion }
                        )
                    }
                }
            }
        }
        itemsIndexed(productosFiltrados, key = { _, producto -> "producto_${producto.id}" }) { _, producto ->
            val esFavorito = productosFavoritos.contains(producto.id)
            CatalogoProductoCard(
                producto = producto,
                modifier = Modifier,
                esFavorito = esFavorito,
                valoracion = ResumenValoracionProducto.calcular(producto, valoraciones),
                onClick = { onAbrirProducto(producto.id) },
                onToggleFavorito = {
                    recetasViewModel.cambiarFavoritoProducto(usuarioId, producto.id, esFavorito)
                },
                onDondeComprarClick = onDondeComprar
            )
        }
        itemsIndexed(recetasFiltradas, key = { _, receta -> "receta_${receta.id}" }) { _, receta ->
            val esFavorita = recetasFavoritas.contains(receta.id)
            RecipeCard(
                receta = receta,
                modifier = Modifier,
                nombreAutor = autores.firstOrNull { it.id == receta.autorUsuarioId }?.let { autor ->
                    if (autor.tipoCuenta == "CHEF_INTERNO") {
                        "${autor.primerNombre} ${autor.primerApellido}, chef asesora"
                    } else {
                        autor.nombre
                    }
                } ?: "Autor no indicado",
                esFavorita = esFavorita,
                onAbrirModoCocina = { onAbrirReceta(receta.id) },
                onToggleFavorito = {
                    recetasViewModel.cambiarFavoritoReceta(usuarioId, receta.id, esFavorita)
                }
            )
        }
        itemsIndexed(contenidosFiltrados, key = { _, contenido -> "contenido_${contenido.id}" }) { _, contenido ->
            val favoritosContenido = if (contenido.tipo == "CURSO") cursosFavoritos else videosFavoritos
            val esFavorito = favoritosContenido.contains(contenido.id)
            TarjetaContenidoTecnico(
                contenido = contenido,
                modifier = Modifier,
                onAbrir = { onAbrirContenido(contenido.id) },
                esFavorito = esFavorito,
                onFavorito = {
                    if (contenido.tipo == "CURSO") {
                        recetasViewModel.cambiarFavoritoCurso(usuarioId, contenido.id, esFavorito)
                    } else {
                        recetasViewModel.cambiarFavoritoVideo(usuarioId, contenido.id, esFavorito)
                    }
                }
            )
        }
        if (productosFiltrados.isEmpty() && recetasFiltradas.isEmpty() && contenidosFiltrados.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text("No hay contenidos que coincidan con los filtros seleccionados.", color = TextoSecundario)
            }
        }
    }
}
