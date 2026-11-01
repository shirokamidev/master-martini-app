package cl.duoc.mastermartini.presentation.recetas

import android.app.Activity
import android.speech.RecognizerIntent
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.itemsIndexed as gridItemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.components.OpcionFiltro
import cl.duoc.mastermartini.ui.components.FiltrosBiblioteca
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.alinearTextoConCasilla
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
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
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro


@Composable
fun RecetasScreen(
    onNavigateToDetalleReceta: (Int) -> Unit,
    categoriaInicial: String = "Todos",
    onNavigateToCursos: () -> Unit = {},
    onNavigateToVideos: () -> Unit = {},
    onNavigateToExplorar: () -> Unit = {}
) {
    val context = LocalContext.current
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))

    val usuarioEntity by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioEntity?.id ?: 0
    val idsRecetasFavoritas by contenidoViewModel.idsRecetasFavoritas(usuarioId).collectAsState(initial = emptyList())

    val recetas by contenidoViewModel.recetas.collectAsState(initial = emptyList())
    val autores by contenidoViewModel.usuarios.collectAsState(initial = emptyList())
    val categorias by contenidoViewModel.categoriasReceta.collectAsState(initial = emptyList())

    var textoBusqueda by remember { mutableStateOf("") }
    var categoriaSeleccionada by remember(categoriaInicial) { mutableStateOf(categoriaInicial) }
    val reconocimientoVoz = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        if (resultado.resultCode == Activity.RESULT_OK) {
            val palabras = resultado.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            textoBusqueda = palabras?.firstOrNull().orEmpty()
        }
    }
    val intereses = usuarioEntity?.interesesContenido.orEmpty()
        .split(",").map { it.trim() }.filter { it.isNotBlank() }

    val categoriasChips = FiltrosBiblioteca.opciones(
        categorias.map { it.nombre },
        recetas.map { it.categoria }
    )

    val columnas = cl.duoc.mastermartini.ui.utils.libraryColumnCount()

    val recetasFiltradas = remember(recetas, textoBusqueda, categoriaSeleccionada, idsRecetasFavoritas, intereses) {
        recetas.filter { receta ->
            val coincideCategoria = when (categoriaSeleccionada) {
                "Todos" -> true
                "Favoritos" -> receta.id in idsRecetasFavoritas
                "Mis intereses" -> intereses.any { interes ->
                    receta.categoria.contains(interes, ignoreCase = true) ||
                        interes.contains(receta.categoria, ignoreCase = true)
                }
                else -> receta.categoria.equals(categoriaSeleccionada, ignoreCase = true)
            }

            val coincideTexto = if (textoBusqueda.isBlank()) {
                true
            } else {
                receta.titulo.contains(textoBusqueda, ignoreCase = true) ||
                        receta.productoEstrella.contains(textoBusqueda, ignoreCase = true) ||
                        receta.descripcion.contains(textoBusqueda, ignoreCase = true) ||
                        receta.categoria.contains(textoBusqueda, ignoreCase = true)
            }

            coincideCategoria && coincideTexto
        }
    }

        androidx.compose.foundation.lazy.grid.LazyVerticalGrid(
        columns = androidx.compose.foundation.lazy.grid.GridCells.Fixed(columnas),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize().background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.fillMaxWidth()) {
                cl.duoc.mastermartini.ui.components.EncabezadoColeccion(
                    subtitulo = "TÉCNICAS Y PREPARACIONES",
                    titulo = "Recetario Técnico & Masterclasses",
                    descripcion = "Explora preparaciones profesionales paso a paso y descubre técnicas de nuestros chefs asesores."
                )
                Spacer(modifier = Modifier.height(12.dp))

                cl.duoc.mastermartini.ui.components.CampoBusquedaVoz(
                    texto = textoBusqueda,
                    onTextoCambiado = { textoBusqueda = it },
                    pista = "Buscar preparación o producto maestro..."
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categoriasChips.size) { indice ->
                        val categoria = categoriasChips[indice]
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
        if (recetasFiltradas.isEmpty()) {
            item(span = { androidx.compose.foundation.lazy.grid.GridItemSpan(maxLineSpan) }) {
                Text("No se encontraron recetas. Prueba otra búsqueda o selecciona Todos.",
                    color = TextoSecundario, modifier = Modifier.padding(vertical = 20.dp))
            }
        } else {
            gridItemsIndexed(recetasFiltradas, key = { _, receta -> receta.id }) { _, receta ->
                val esFav = idsRecetasFavoritas.contains(receta.id)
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
                    esFavorita = esFav,
                    onAbrirModoCocina = { onNavigateToDetalleReceta(receta.id) },
                    onToggleFavorito = {
                        contenidoViewModel.cambiarFavoritoReceta(usuarioId, receta.id, esFav)
                    }
                )
            }
        }
    }
}

@Composable
fun RecipeCard(
    receta: RecetaEntity,
    nombreAutor: String,
    esFavorita: Boolean = false,
    onAbrirModoCocina: () -> Unit,
    onToggleFavorito: () -> Unit,
    modifier: Modifier = Modifier
) {

    val vibrar = cl.duoc.mastermartini.ui.components.recordarVibracionInteraccion()
    var lineasTitulo by rememberSaveable(receta.id) { mutableIntStateOf(1) }
    val imageUrl = AyudanteImagenReceta.obtenerImagenReceta(receta)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onAbrirModoCocina() },
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        cl.duoc.mastermartini.ui.design.organisms.TarjetaConPie(
            contenido = {
                Column {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                    ) {
                        ImagenEnCarga(
                            model = imageUrl,
                            contentDescription = receta.titulo,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(10.dp)
                                .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioDiscreto))
                                .background(
                                    if (receta.dificultad.contains("Avanzado", ignoreCase = true)) DoradoCaramelo
                                    else VerdePinoOscuro.copy(alpha = 0.9f)
                                )
                                .padding(horizontal = 9.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "NIVEL: ${receta.dificultad.uppercase()}",
                                fontSize = EscalaTexto.minimo,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                letterSpacing = EscalaEspaciadoLetras.valor0_7
                            )
                        }

                        Row(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp)
                                .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioDiscreto))
                                .background(CremaTarjeta.copy(alpha = 0.92f))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = null,
                                modifier = Modifier.size(13.dp),
                                tint = VerdePino
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${receta.duracionMinutos} min",
                                fontSize = EscalaTexto.pequeno,
                                fontWeight = FontWeight.Bold,
                                color = TextoPrincipal
                            )
                        }

                        cl.duoc.mastermartini.ui.components.BotonFavorito(
                            esFavorito = esFavorita,
                            onClick = onToggleFavorito,
                            modifier = Modifier.align(Alignment.BottomEnd).padding(10.dp)
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = receta.titulo,
                            fontSize = EscalaTexto.subtitulo,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Gotham,
                            color = TextoPrincipal,
                            lineHeight = EspaciadoLineasTexto.linea22,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            onTextLayout = { resultado -> lineasTitulo = resultado.lineCount }
                        )

                        val lineasDescripcion = if (lineasTitulo > 1) 2 else 3
                        Text(
                            text = DescripcionReceta.obtener(receta),
                            fontSize = EscalaTexto.detalle,
                            lineHeight = EspaciadoLineasTexto.linea22,
                            color = TextoSecundario,
                            minLines = lineasDescripcion,
                            maxLines = lineasDescripcion,
                            overflow = TextOverflow.Ellipsis
                        )

                    }
                }
            },
            pie = {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(VerdePinoContenedor),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp),
                                    tint = VerdePinoOscuro
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = nombreAutor,
                                modifier = Modifier.alinearTextoConCasilla(18.sp, 24.dp),
                                fontSize = EscalaTexto.pequeno,
                                lineHeight = EspaciadoLineasTexto.linea18,
                                color = TextoSecundario,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Button(
                            onClick = onAbrirModoCocina,
                            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                            shape = RoundedCornerShape(Dimensiones.radioBoton),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdePino,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 7.dp)
                        ) {
                            Text(
                                text = "MODO COCINA",
                                fontSize = EscalaTexto.pequeno,
                                fontWeight = FontWeight.Bold
                            )
                        }
                }
                }
        )
    }
}
