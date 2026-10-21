package cl.duoc.mastermartini.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.AmarilloMiel
import cl.duoc.mastermartini.ui.theme.ChocolateOscuro
import cl.duoc.mastermartini.ui.theme.CremaChocolate


@Composable
fun GaleriaGastronomica() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ElementoFotografiaGastronomica(
            imageUrl = "https://images.unsplash.com/photo-1511381939415-e44015466834?auto=format&fit=crop&w=400&q=80",
            titulo = "Chocolates",
            subtitulo = "Caravella 60%",
            fallbackColor = ChocolateOscuro,
            modifier = Modifier.weight(1f)
        )
        ElementoFotografiaGastronomica(
            imageUrl = "https://images.unsplash.com/photo-1587314168485-3236d6710814?auto=format&fit=crop&w=400&q=80",
            titulo = "Cremas UHT",
            subtitulo = "Decor Up 1L",
            fallbackColor = CremaChocolate,
            modifier = Modifier.weight(1f)
        )
        ElementoFotografiaGastronomica(
            imageUrl = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=400&q=80",
            titulo = "Margarinas",
            subtitulo = "Máster Hojaldre",
            fallbackColor = AmarilloMiel,
            modifier = Modifier.weight(1f)
        )
    }
}
