package cl.duoc.mastermartini.presentation.catalogo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DeviceThermostat
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.domain.model.ResumenValoracionProducto
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.components.DialogoValoracionProducto
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.DoradoOcre
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import cl.duoc.mastermartini.ui.utils.UtilidadesImagenProducto


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DetalleProductoScreen(
    productoId: Int,
    onBack: () -> Unit,
    onNavigateToRecetas: ((String) -> Unit)?
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))

    var producto by remember { mutableStateOf<ProductoEntity?>(null) }

    val usuarioEntity by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioEntity?.id ?: 0
    val idsFavoritos by contenidoViewModel.idsProductosFavoritos(usuarioId).collectAsState(initial = emptyList())
    val esFavorito = idsFavoritos.contains(productoId)
    val valoraciones by contenidoViewModel.valoracionesProductos.collectAsState(initial = emptyList())
    var mostrarDialogoValoracion by remember { mutableStateOf(false) }

    LaunchedEffect(productoId) {
        val entidad = contenidoViewModel.productoPorId(productoId)
        producto = entidad
    }

    val solicitarIngresoParaValorar = cl.duoc.mastermartini.ui.components.LocalRatingAuthGate.current
    val vibrarFavorito = cl.duoc.mastermartini.ui.components.recordarVibracionInteraccion()

    fun alternarFavorito() {
        vibrarFavorito()
        val productoSeleccionado = producto ?: return
        contenidoViewModel.cambiarFavoritoProducto(usuarioId, productoSeleccionado.id, esFavorito)
    }

    fun compartirProducto() {
        val productoSeleccionado = producto ?: return
        cl.duoc.mastermartini.ui.utils.CompartirMasterMartini.abrir(
            context,
            "Ficha técnica: ${productoSeleccionado.nombre}",
            cl.duoc.mastermartini.ui.utils.CompartirMasterMartini.producto(productoSeleccionado)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaMarfil)
    ) {

        if (producto == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Cargando especificaciones técnicas...",
                    color = TextoSecundario,
                    fontSize = EscalaTexto.etiqueta
                )
            }
        } else {
            val productoSeleccionado = producto ?: return
            val promedio = ResumenValoracionProducto.calcular(productoSeleccionado, valoraciones)
            val totalValoraciones = ResumenValoracionProducto.contar(productoSeleccionado, valoraciones)
            val valoracionUsuario = valoraciones.firstOrNull { it.productoId == productoId && it.usuarioId == usuarioId }
            if (mostrarDialogoValoracion) {
                DialogoValoracionProducto(
                    valoracionActual = promedio,
                    cantidadValoraciones = totalValoraciones,
                    onGuardar = { puntuacion ->
                        contenidoViewModel.guardarValoracionProducto(usuarioId, productoId, puntuacion)
                        mostrarDialogoValoracion = false
                    },
                    onCerrar = { mostrarDialogoValoracion = false }
                )
            }

            val imageUrl = UtilidadesImagenProducto.obtenerUrl(productoSeleccionado, esDetalle = true)

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    cl.duoc.mastermartini.ui.components.EncabezadoDetalle(
                        titulo = "Ficha técnica",
                        onVolver = onBack,
                        onCompartir = { compartirProducto() },
                        esFavorito = esFavorito,
                        onFavorito = { alternarFavorito() }
                    )
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioTarjeta),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            ImagenEnCarga(
                                model = imageUrl,
                                contentDescription = productoSeleccionado.nombre,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(12.dp)
                                    .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioDiscreto))
                                    .background(VerdePinoOscuro.copy(alpha = 0.9f))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = productoSeleccionado.formato,
                                    fontSize = EscalaTexto.pequeno,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Text(
                                text = "IMPORTADO DE ITALIA · UNIGRÀ S.P.A.",
                                fontSize = EscalaTexto.minimo,
                                fontWeight = FontWeight.Bold,
                                color = DoradoOcre,
                                letterSpacing = EscalaEspaciadoLetras.valor0_4
                            )
                            Text(
                                text = "SKU: ${productoSeleccionado.sku}",
                                fontSize = EscalaTexto.pequeno,
                                color = TextoSecundario
                            )
                        }

                        Text(
                            text = productoSeleccionado.nombre,
                            fontSize = EscalaTexto.tituloSeccion,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Gotham,
                            color = TextoPrincipal,
                            lineHeight = EspaciadoLineasTexto.linea28
                        )

                        cl.duoc.mastermartini.ui.components.FilaResumenValoracion(
                            promedio = promedio,
                            cantidad = totalValoraciones,
                            habilitado = true,
                            onValorar = {
                                if (usuarioId <= 0) solicitarIngresoParaValorar()
                                else if (valoracionUsuario != null) contenidoViewModel.quitarValoracionProducto(usuarioId, productoId)
                                else mostrarDialogoValoracion = true
                            },
                            textoAccion = if (usuarioId == 0) "Inicia sesión" else if (valoracionUsuario != null) "Quitar" else "Valorar"
                        )

                        Text(
                            text = productoSeleccionado.descripcion,
                            fontSize = EscalaTexto.secundario,
                            color = TextoSecundario,
                            lineHeight = EspaciadoLineasTexto.linea19
                        )
                    }
                }


                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Certificaciones y Sellos de Calidad",
                            fontSize = EscalaTexto.secundario,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )

                        val certificaciones = listOf(
                            "Libre de Gluten (Sin TACC)",
                            "Certificación Kosher",
                            "Certificación Halal",
                            "Grasas Sin Hidrogenar"
                        )

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(certificaciones) { cert ->
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                                        .background(CremaCampo)
                                        .border(1.dp, BordeLino, RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                                        .padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = VerdePino,
                                        modifier = Modifier.size(13.dp).alinearPrimeraLinea(18.sp, 13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = cert,
                                        fontSize = EscalaTexto.pequeno,
                                        lineHeight = EspaciadoLineasTexto.linea18,
                                        fontWeight = FontWeight.SemiBold,
                                        color = TextoPrincipal
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Especificaciones Técnicas",
                            fontSize = EscalaTexto.secundario,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            maxItemsInEachRow = if (LocalDensity.current.fontScale >= 1.15f) 1 else 2,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            val anchoFicha = if (LocalDensity.current.fontScale >= 1.15f) 1f else 0.48f
                            TarjetaEspecificacion(
                                titulo = "Punto de Fusión",
                                valor = productoSeleccionado.puntoFusion,
                                detalle = if (productoSeleccionado.puntoFusion != "N/A") "Temperatura de cristalización" else "Estable a temperatura ambiente",
                                icono = Icons.Default.DeviceThermostat,
                                modifier = Modifier.fillMaxWidth(anchoFicha)
                            )
                            TarjetaEspecificacion(
                                titulo = "Fluidez Técnica",
                                valor = "${productoSeleccionado.fluidez}/5 Gotas",
                                detalle = "Ideal para moldeo y baños",
                                icono = Icons.Default.WaterDrop,
                                modifier = Modifier.fillMaxWidth(anchoFicha)
                            )
                        }

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            maxItemsInEachRow = if (LocalDensity.current.fontScale >= 1.15f) 1 else 2,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            val anchoFicha = if (LocalDensity.current.fontScale >= 1.15f) 1f else 0.48f
                            TarjetaEspecificacion(
                                titulo = "Vida Útil",
                                valor = "12 - 18 Meses",
                                detalle = "Almacenar entre 18°C - 20°C",
                                icono = Icons.Default.CalendarMonth,
                                modifier = Modifier.fillMaxWidth(anchoFicha)
                            )
                            TarjetaEspecificacion(
                                titulo = "Código de barras",
                                valor = productoSeleccionado.codigoBarras,
                                detalle = "Lectura por escáner de cámara",
                                icono = Icons.Default.QrCode,
                                modifier = Modifier.fillMaxWidth(anchoFicha)
                            )
                        }
                    }
                }

                item {
                    EmpresasComercializadorasProducto(productoId)
                }

                item {
                    TarjetaCurvaTemplado(productoSeleccionado)
                }

                if (onNavigateToRecetas != null) item {
                    Button(
                        onClick = { onNavigateToRecetas(productoSeleccionado.linea) },
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                        shape = RoundedCornerShape(Dimensiones.radioBoton),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdePino,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(vertical = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.RestaurantMenu,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Ver recetas relacionadas",
                            fontSize = EscalaTexto.secundario,
                            fontWeight = FontWeight.Bold,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}
