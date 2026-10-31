package cl.duoc.mastermartini.ui.design.templates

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
import androidx.compose.foundation.lazy.items as itemsHorizontales
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity
import cl.duoc.mastermartini.ui.components.OpcionFiltro
import cl.duoc.mastermartini.ui.components.FiltrosBiblioteca
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.design.molecules.BusquedaContenido
import cl.duoc.mastermartini.ui.design.organisms.TarjetaContenidoTecnico
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
fun PlantillaBiblioteca(
    titulo: String,
    bajada: String,
    contenidos: List<ContenidoTecnicoEntity>,
    busqueda: String,
    onBusqueda: (String) -> Unit,
    categoria: String,
    onCategoria: (String) -> Unit,
    onAbrir: (Int) -> Unit,
    favoritos: List<Int> = emptyList(),
    valoraciones: List<ValoracionContenidoEntity> = emptyList(),
    intereses: List<String> = emptyList(),
    onFavorito: (ContenidoTecnicoEntity) -> Unit = {}
) {
    val esCurso = contenidos.firstOrNull()?.tipo == "CURSO" || titulo.contains("Cursos", ignoreCase = true)
    val categorias = FiltrosBiblioteca.opciones(contenidos.map { it.categoria })
    val filtrados = contenidos.filter {
        (categoria == "Todos" ||
            (categoria == "Favoritos" && favoritos.contains(it.id)) ||
            (categoria == "Mis intereses" && intereses.any { interes ->
                it.categoria.contains(interes, ignoreCase = true) ||
                    it.titulo.contains(interes, ignoreCase = true) ||
                    interes.contains(it.categoria, ignoreCase = true)
            }) || categoria.equals(it.categoria, ignoreCase = true)) &&
            (busqueda.isBlank() || it.titulo.contains(busqueda, true) ||
                it.descripcion.contains(busqueda, true) || it.categoria.contains(busqueda, true))
    }
    val columnas = cl.duoc.mastermartini.ui.utils.libraryColumnCount()

    LazyVerticalGrid(
        columns = GridCells.Fixed(columnas),
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(
            start = Dimensiones.margenPantalla,
            end = Dimensiones.margenPantalla,
            top = 12.dp,
            bottom = Dimensiones.espacioAmplio
        ),
        horizontalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular),
        verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                cl.duoc.mastermartini.ui.components.EncabezadoColeccion(
                    subtitulo = if (esCurso) "FORMACIÓN PROFESIONAL" else "RECURSOS AUDIOVISUALES",
                    titulo = titulo,
                    descripcion = bajada
                )
                BusquedaContenido(
                    busqueda,
                    onBusqueda,
                    if (esCurso) "Buscar curso, tema o especialidad..." else "Buscar video, técnica o especialidad..."
                )
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsHorizontales(categorias) { opcion ->
                        OpcionFiltro(
                            texto = opcion,
                            seleccionado = categoria == opcion,
                            onClick = { onCategoria(opcion) }
                        )
                    }
                }
            }
        }
        if (filtrados.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text("No hay contenidos que coincidan con la búsqueda.", color = TextoSecundario)
            }
        } else {
            itemsIndexed(filtrados, key = { _, contenido -> contenido.id }) { _, contenido ->
                TarjetaContenidoTecnico(
                    contenido = contenido,
                    modifier = Modifier,
                    onAbrir = { onAbrir(contenido.id) },
                    esFavorito = favoritos.contains(contenido.id),
                    onFavorito = { onFavorito(contenido) }
                )
            }
        }
    }
}
