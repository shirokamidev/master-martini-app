package cl.duoc.mastermartini.ui.design.atoms

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun TituloSeccion(texto: String) {
    Text(
        text = texto,
        color = VerdePino,
        fontFamily = Gotham,
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.headlineSmall
    )
}
