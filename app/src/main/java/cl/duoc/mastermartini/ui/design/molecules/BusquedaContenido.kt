package cl.duoc.mastermartini.ui.design.molecules

import androidx.compose.runtime.Composable
import cl.duoc.mastermartini.ui.components.CampoBusquedaVoz


@Composable
fun BusquedaContenido(texto: String, cambiar: (String) -> Unit, pista: String) {
    CampoBusquedaVoz(texto, cambiar, pista)
}
