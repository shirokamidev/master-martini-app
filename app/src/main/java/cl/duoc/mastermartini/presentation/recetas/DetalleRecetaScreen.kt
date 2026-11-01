package cl.duoc.mastermartini.presentation.recetas

import android.net.Uri
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.ReproductorVideo
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.components.alinearTextoConCasilla
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.Checkbox
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaCampo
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
import cl.duoc.mastermartini.ui.theme.VerdePinoSuave
import cl.duoc.mastermartini.util.GeneradorPdfReceta
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@Composable
fun DetalleRecetaScreen(
    recetaId: Int,
    onBack: () -> Unit,
    onNavigateToProducto: ((Int) -> Unit)? = null,
    onNavigateToDondeComprar: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))

    var receta by remember { mutableStateOf<RecetaEntity?>(null) }

    val usuarioEntity by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioEntity?.id ?: 0
    val autores by contenidoViewModel.usuarios.collectAsState(initial = emptyList())
    val valoracionesContenido by contenidoViewModel.valoracionesContenido.collectAsState(initial = emptyList())
    val idsRecetasFavoritas by contenidoViewModel.idsRecetasFavoritas(usuarioId).collectAsState(initial = emptyList())
    val esFavorita = idsRecetasFavoritas.contains(recetaId)

    val ingredientesPesados = remember { mutableStateMapOf<Int, Boolean>() }
    val pasosCompletados = remember { mutableStateMapOf<Int, Boolean>() }

    var mostrarVideoSeleccionado by rememberSaveable(recetaId) { mutableStateOf(false) }

    val videoScale by animateFloatAsState(
        targetValue = if (mostrarVideoSeleccionado) 1.0f else 0.98f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = Spring.StiffnessMediumLow),
        label = "video_zoom_scale"
    )

    val videoElevation by animateDpAsState(
        targetValue = if (mostrarVideoSeleccionado) 8.dp else 2.dp,
        label = "video_zoom_elevation"
    )

    LaunchedEffect(recetaId) {
        val entidad = contenidoViewModel.recetaPorId(recetaId)
        receta = entidad
    }

    val vibrarFavorito = cl.duoc.mastermartini.ui.components.recordarVibracionInteraccion()

    fun alternarFavorita() {
        vibrarFavorito()
        val recetaSeleccionada = receta ?: return
        contenidoViewModel.cambiarFavoritoReceta(usuarioId, recetaSeleccionada.id, esFavorita)
    }

    fun compartirReceta() {
        val recetaSeleccionada = receta ?: return
        cl.duoc.mastermartini.ui.utils.CompartirMasterMartini.abrir(
            context,
            "Receta del Atelier: ${recetaSeleccionada.titulo}",
            cl.duoc.mastermartini.ui.utils.CompartirMasterMartini.receta(recetaSeleccionada)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaMarfil)
    ) {

        if (receta == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Cargando receta técnica...",
                    color = TextoSecundario,
                    fontSize = EscalaTexto.etiqueta
                )
            }
        } else {
            val recetaSeleccionada = receta ?: return

            val listaIngredientes = remember(recetaSeleccionada.ingredientes) {
                recetaSeleccionada.ingredientes
                    .split("\n")
                    .map { it.trim().removePrefix("-").trim() }
                    .filter { it.isNotBlank() }
            }

            val listaPasos = remember(recetaSeleccionada.pasoAPaso) {
                recetaSeleccionada.pasoAPaso
                    .split("\n")
                    .map { it.trim().replace(Regex("^\\d+[.)]\\s*"), "") }
                    .filter { it.isNotBlank() }
            }

            val imageUrl = AyudanteImagenReceta.obtenerImagenReceta(recetaSeleccionada)
            var portadaLista by remember(imageUrl) { mutableStateOf(false) }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    cl.duoc.mastermartini.ui.components.EncabezadoDetalle(
                        titulo = "Modo Cocina - Paso a Paso",
                        onVolver = onBack,
                        onCompartir = { compartirReceta() },
                        esFavorito = esFavorita,
                        onFavorito = { alternarFavorita() }
                    )
                }


                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().height(245.dp)
                            .graphicsLayer { scaleX = videoScale; scaleY = videoScale },
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioTarjeta),
                        elevation = CardDefaults.cardElevation(defaultElevation = videoElevation),
                        border = BorderStroke(1.dp, BordeLino)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            if (mostrarVideoSeleccionado) {
                                val videoUri = if (recetaSeleccionada.videoUri.isNotBlank()) {
                                    Uri.parse(recetaSeleccionada.videoUri)
                                } else {
                                    Uri.parse("android.resource://${context.packageName}/${cl.duoc.mastermartini.R.raw.video_ejemplo}")
                                }
                                ReproductorVideo(
                                    videoUri,
                                    Modifier.fillMaxSize(),
                                    controlesCentrados = true,
                                    esFavoritoAlReproducir = esFavorita,
                                    onFavoritoAlReproducir = { alternarFavorita() }
                                )
                            } else {
                                ImagenEnCarga(
                                    model = imageUrl,
                                    contentDescription = recetaSeleccionada.titulo,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop,
                                    onCargaFinalizada = { portadaLista = true }
                                )
                                if (portadaLista) Box(
                                    modifier = Modifier.fillMaxSize()
                                        .background(Color.Black.copy(alpha = 0.24f))
                                        .clickable { mostrarVideoSeleccionado = true },
                                    contentAlignment = Alignment.Center
                                ) {
                                    cl.duoc.mastermartini.ui.components.BotonReproducirVideo(
                                        onClick = { mostrarVideoSeleccionado = true }
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = recetaSeleccionada.categoria.uppercase(),
                            fontSize = EscalaTexto.pequeno,
                            fontWeight = FontWeight.Bold,
                            color = DoradoCaramelo,
                            letterSpacing = EscalaEspaciadoLetras.valor1_2
                        )

                        Text(
                            text = recetaSeleccionada.titulo,
                            fontSize = EscalaTexto.tituloSeccionAmplio,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Gotham,
                            color = TextoPrincipal,
                            lineHeight = EspaciadoLineasTexto.linea29
                        )

                        cl.duoc.mastermartini.ui.components.ValoracionContenido(
                            tipo = "RECETA",
                            contenidoId = recetaSeleccionada.id,
                            usuarioId = usuarioId,
                            valoraciones = valoracionesContenido,
                            onGuardar = { puntuacion ->
                                contenidoViewModel.guardarValoracionContenido("RECETA", recetaSeleccionada.id, usuarioId, puntuacion)
                            },
                            onEliminar = {
                                contenidoViewModel.quitarValoracionContenido("RECETA", recetaSeleccionada.id, usuarioId)
                            }
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = "Producto maestro",
                                tint = DoradoCaramelo,
                                modifier = Modifier.size(16.dp).alinearPrimeraLinea(20.sp, 16.dp)
                            )
                            Text(
                                text = "Producto maestro: ${recetaSeleccionada.productoEstrella}",
                                fontSize = EscalaTexto.secundario,
                                fontWeight = FontWeight.SemiBold,
                                color = VerdePino
                            )
                        }
                        Text(
                            text = DescripcionReceta.obtener(recetaSeleccionada),
                            color = TextoPrincipal,
                            fontSize = EscalaTexto.secundario,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                }

                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Publicado por " + (autores.firstOrNull { it.id == recetaSeleccionada.autorUsuarioId }?.let { autor ->
                                if (autor.tipoCuenta == "CHEF_INTERNO") {
                                    "${autor.primerNombre} ${autor.primerApellido}, chef asesora"
                                } else {
                                    autor.nombre
                                }
                            } ?: "Autor no indicado"),
                            color = TextoSecundario,
                            fontSize = EscalaTexto.detalle
                        )
                        Text(
                            text = if (recetaSeleccionada.fechaPublicacion > 0L) {
                                "Fecha: " + SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("es-CL"))
                                    .format(Date(recetaSeleccionada.fechaPublicacion))
                            } else {
                                "Fecha: 13/09/2026"
                            },
                            color = TextoSecundario,
                            fontSize = EscalaTexto.detalle
                        )
                    }
                }

                item {
                    val fuenteAmpliada = LocalDensity.current.fontScale >= 1.15f
                    androidx.compose.foundation.layout.FlowRow(
                        maxItemsInEachRow = if (fuenteAmpliada) 1 else 3,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val ancho = if (fuenteAmpliada) 1f else 0.31f
                        TarjetaParametroReceta(
                            titulo = "Tiempo total", valor = "${recetaSeleccionada.duracionMinutos} min",
                            icono = Icons.Default.Schedule, modifier = Modifier.fillMaxWidth(ancho)
                        )
                        TarjetaParametroReceta(
                            titulo = "Dificultad", valor = recetaSeleccionada.dificultad,
                            icono = Icons.Default.Psychology, modifier = Modifier.fillMaxWidth(ancho)
                        )
                        TarjetaParametroReceta(
                            titulo = "Rendimiento", valor = "${recetaSeleccionada.rendimientoPorciones} porciones",
                            icono = Icons.Default.Cake, modifier = Modifier.fillMaxWidth(ancho)
                        )
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                        border = BorderStroke(1.dp, BordeLino)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Restaurant,
                                        contentDescription = null,
                                        tint = VerdePino,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = "Mise en place (ingredientes)",
                                        fontSize = EscalaTexto.cuerpoReducido,
                                        fontWeight = FontWeight.Bold,
                                        color = TextoPrincipal,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                val pesados = listaIngredientes.indices.count { ingredientesPesados[it] == true }
                                Text(
                                    text = "$pesados de ${listaIngredientes.size} ingredientes pesados",
                                    fontSize = EscalaTexto.pequeno,
                                    fontWeight = FontWeight.Bold,
                                    color = if (pesados == listaIngredientes.size) VerdePino else TextoSecundario
                                )
                            }

                            Text(
                                text = "Marca cada producto a medida que lo pesas en tu mesón de trabajo:",
                                fontSize = EscalaTexto.detalle,
                                color = TextoSecundario
                            )

                            listaIngredientes.forEachIndexed { index, ingrediente ->
                                val estaMarcado = ingredientesPesados[index] == true
                                val esProductoMasterMartini = ingrediente.contains("Caravella", ignoreCase = true) ||
                                        ingrediente.contains("Decor Up", ignoreCase = true) ||
                                        ingrediente.contains("Máster", ignoreCase = true) ||
                                        ingrediente.contains("Ariba", ignoreCase = true) ||
                                        ingrediente.contains("Variegato", ignoreCase = true)

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioCompacto))
                                        .background(if (estaMarcado) CremaCampo.copy(alpha = 0.5f) else Color.Transparent)
                                        .clickable {
                                            ingredientesPesados[index] = !estaMarcado
                                        }
                                        .padding(vertical = 4.dp, horizontal = 2.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Checkbox(
                                        modifier = Modifier.size(36.dp),
                                        checked = estaMarcado,
                                        onCheckedChange = { checked ->
                                            ingredientesPesados[index] = checked
                                        },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = VerdePino,
                                            uncheckedColor = TextoSecundario
                                        )
                                    )

                                    Column(modifier = Modifier.weight(1f).alinearTextoConCasilla(20.sp, 36.dp)) {
                                        Text(
                                            text = ingrediente,
                                            fontSize = EscalaTexto.secundario,
                                            lineHeight = EspaciadoLineasTexto.linea20,
                                            fontWeight = if (estaMarcado) FontWeight.Normal else FontWeight.Medium,
                                            color = if (estaMarcado) TextoSecundario else TextoPrincipal,
                                            textDecoration = if (estaMarcado) TextDecoration.LineThrough else TextDecoration.None
                                        )

                                        if (esProductoMasterMartini) {
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Row(
                                                verticalAlignment = Alignment.Top,
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioMinimo))
                                                    .background(DoradoCaramelo.copy(alpha = 0.15f))
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Verified,
                                                    contentDescription = null,
                                                    tint = DoradoCaramelo,
                                                    modifier = Modifier.size(12.dp).alinearPrimeraLinea(15.sp, 12.dp)
                                                )
                                                Spacer(modifier = Modifier.width(3.dp))
                                                Text(
                                                    text = "Producto oficial Master Martini",
                                                    fontSize = EscalaTexto.minimo,
                                                    lineHeight = EspaciadoLineasTexto.linea15,
                                                    fontWeight = FontWeight.Bold,
                                                    color = DoradoCaramelo
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (onNavigateToDondeComprar != null) item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToDondeComprar() },
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioContenido),
                        colors = CardDefaults.cardColors(containerColor = VerdePinoSuave),
                        border = BorderStroke(1.dp, VerdePino.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Place,
                                    contentDescription = "Ubicaciones",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp).alinearPrimeraLinea(20.sp, 20.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "¿Dónde comprar estos productos?",
                                        fontSize = EscalaTexto.secundario,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Ver tiendas y supermercados oficiales cercanos",
                                        fontSize = EscalaTexto.pequeno,
                                        color = Color.White
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Ver",
                                fontSize = EscalaTexto.detalle,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Preparación Paso a Paso",
                                fontSize = EscalaTexto.cuerpo,
                                fontWeight = FontWeight.Bold,
                                color = TextoPrincipal
                            )
                            val hechos = listaPasos.indices.count { pasosCompletados[it] == true }
                            Text(
                                text = "$hechos / ${listaPasos.size} listos",
                                fontSize = EscalaTexto.pequeno,
                                fontWeight = FontWeight.Bold,
                                color = VerdePino
                            )
                        }

                        listaPasos.forEachIndexed { index, paso ->
                            val estaCompletado = pasosCompletados[index] == true

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        pasosCompletados[index] = !estaCompletado
                                    },
                                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioContenido),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (estaCompletado) VerdePinoContenedor.copy(alpha = 0.35f) else CremaTarjeta
                                ),
                                border = BorderStroke(
                                    1.dp,
                                    if (estaCompletado) VerdePino.copy(alpha = 0.3f) else BordeLino
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {

                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(if (estaCompletado) VerdePino else VerdePinoOscuro),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (estaCompletado) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Completado",
                                                tint = Color.White,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        } else {
                                            Text(
                                                text = "${index + 1}",
                                                fontSize = EscalaTexto.detalle,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                        }
                                    }

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = paso.replace(Regex("^\\s*\\d+[.)]\\s*"), ""),
                                            fontSize = EscalaTexto.secundario,
                                            color = TextoPrincipal,
                                            lineHeight = EspaciadoLineasTexto.linea19,
                                            fontWeight = if (estaCompletado) FontWeight.Normal else FontWeight.Medium
                                        )

                                        Spacer(modifier = Modifier.height(4.dp))

                                        Text(
                                            text = if (estaCompletado) "✓ Paso marcado como completado" else "Toca para marcar como completado",
                                            fontSize = EscalaTexto.minimo,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (estaCompletado) VerdePino else TextoSecundario
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    val proTipTexto = when {
                        recetaSeleccionada.titulo.contains("Croissant", ignoreCase = true) ->
                            "El éxito del hojaldre reside en mantener la Margarina Máster y la masa a la misma plasticidad (16°C a 18°C). No fuerces el estirado si la masa ofrece resistencia; dale 15 minutos adicionales de frío para relajar el gluten."
                        recetaSeleccionada.titulo.contains("Selva Negra", ignoreCase = true) ->
                            "Para una estabilidad perfecta de la Crema Decor Up, asegúrate de que el tazón y las varillas de la batidora estén bajo los 10°C antes de iniciar el batido. Bate a velocidad media constante para lograr microburbujas uniformes que no se agrieten."
                        recetaSeleccionada.titulo.contains("Bombones", ignoreCase = true) ||
                                recetaSeleccionada.categoria.contains("Chocolate", ignoreCase = true) ->
                            "Emulsiona la ganache siempre desde el centro hacia afuera formando un núcleo elástico brillante. Al fundir la Cobertura Caravella, no superes los 45°C para no quemar las proteínas ni alterar la fluidez."
                        else ->
                            "Pesa siempre los ingredientes en balanza de precisión (gramos). La pastelería es química exacta y la temperatura ambiente del obrador determina el comportamiento térmico de grasas y coberturas."
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                        colors = CardDefaults.cardColors(containerColor = CremaCampo),
                        border = BorderStroke(1.5.dp, DoradoCaramelo)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    tint = DoradoCaramelo,
                                    modifier = Modifier.size(17.dp).alinearPrimeraLinea(17.sp, 17.dp)
                                )
                                Text(
                                    text = "MASTER MARTINI PRO TIP - SECRETO DEL MAESTRO",
                                    fontSize = EscalaTexto.pequeno,
                                    fontWeight = FontWeight.Bold,
                                    color = DoradoCaramelo,
                                    letterSpacing = EscalaEspaciadoLetras.valor0_8
                                )
                            }

                            Text(
                                text = proTipTexto,
                                fontSize = EscalaTexto.detalle,
                                color = TextoPrincipal,
                                lineHeight = EspaciadoLineasTexto.linea18
                            )
                        }
                    }
                }

                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        OutlinedButton(
                            onClick = {
                                GeneradorPdfReceta.exportarPdfReceta(context, recetaSeleccionada)
                            },
                            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                            shape = RoundedCornerShape(Dimensiones.radioBoton),
                            border = null,
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = cl.duoc.mastermartini.ui.theme.DoradoBoton,
                                contentColor = androidx.compose.ui.graphics.Color.White
                            ),
                            contentPadding = PaddingValues(vertical = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.PictureAsPdf,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Descargar receta en PDF",
                                fontSize = EscalaTexto.secundario,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Button(
                            onClick = onBack,
                            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                            shape = RoundedCornerShape(Dimensiones.radioBoton),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdePino,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(vertical = 12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "FINALIZAR MODO COCINA",
                                fontSize = EscalaTexto.secundario,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
