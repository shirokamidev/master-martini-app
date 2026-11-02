package cl.duoc.mastermartini.presentation.home

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity


@Composable
fun TarjetaProductoDestacado(
    producto: ProductoEntity,
    anchoTarjeta: Dp = 200.dp,
    valoracion: Float = 4.5f,
    esFavorito: Boolean = false,
    onCardClick: () -> Unit,
    onToggleFavorito: () -> Unit,
    onDondeComprarClick: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    cl.duoc.mastermartini.ui.design.organisms.TarjetaProducto(
        producto = producto,
        esFavorito = esFavorito,
        valoracion = valoracion,
        onClick = onCardClick,
        onToggleFavorito = onToggleFavorito,
        onDondeComprarClick = onDondeComprarClick,
        modifier = modifier.width(anchoTarjeta)
    )
}
