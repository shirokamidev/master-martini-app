package cl.duoc.mastermartini.ui.design.organisms

import cl.duoc.mastermartini.ui.theme.DoradoBoton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.ui.components.BotonDondeComprar
import cl.duoc.mastermartini.ui.components.BotonFavorito
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.ResumenVisualValoracion
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.utils.UtilidadesImagenProducto


@Composable
fun TarjetaProducto(
    producto: ProductoEntity,
    esFavorito: Boolean,
    valoracion: Float,
    onClick: () -> Unit,
    onToggleFavorito: () -> Unit,
    onDondeComprarClick: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    val escalaFuente = LocalDensity.current.fontScale
    val alturaImagen = when {
        escalaFuente >= 1.25f -> 142.dp
        escalaFuente > 1.05f -> 124.dp
        else -> 110.dp
    }
    var lineasTitulo by remember(producto.id) { mutableIntStateOf(1) }
    val lineasTotales = if (escalaFuente >= 1.25f) 5 else 4
    val lineasDescripcion = (lineasTotales - lineasTitulo).coerceAtLeast(1)

    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        TarjetaConPie(
            contenido = {
                Column {
                    Box(modifier = Modifier.fillMaxWidth().height(alturaImagen)) {
                        ImagenEnCarga(
                            model = UtilidadesImagenProducto.obtenerUrl(producto),
                            contentDescription = producto.nombre,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        BotonFavorito(
                            esFavorito = esFavorito,
                            onClick = onToggleFavorito,
                            modifier = Modifier.align(Alignment.BottomEnd).padding(6.dp)
                        )
                    }
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = producto.nombre,
                            fontSize = EscalaTexto.detalle,
                            lineHeight = EspaciadoLineasTexto.linea18,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            onTextLayout = { resultado -> lineasTitulo = resultado.lineCount }
                        )
                        Text(
                            text = producto.descripcion,
                            fontSize = EscalaTexto.pequeno,
                            lineHeight = EspaciadoLineasTexto.linea18,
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
                    modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, bottom = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ResumenVisualValoracion(valoracion)
                    }
                    Box(
                        modifier = Modifier.fillMaxWidth()
                            .heightIn(min = 44.dp)
                            .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioCompacto))
                            .background(DoradoBoton)
                            .clickable(onClick = onClick),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Ver ficha técnica",
                            fontSize = EscalaTexto.pequeno,
                            fontWeight = FontWeight.Bold,
                            color = androidx.compose.ui.graphics.Color.White
                        )
                    }
                    if (onDondeComprarClick != null) {
                        BotonDondeComprar(onClick = onDondeComprarClick)
                    }
            }
                }
        )
    }
}
