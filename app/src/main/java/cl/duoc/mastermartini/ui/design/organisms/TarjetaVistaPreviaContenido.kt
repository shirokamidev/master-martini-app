package cl.duoc.mastermartini.ui.design.organisms

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import cl.duoc.mastermartini.data.local.room.ContenidoTecnicoInicial
import cl.duoc.mastermartini.ui.theme.MasterMartiniAppTheme


@Preview(showBackground = true, widthDp = 360)
@Composable
fun TarjetaVistaPreviaContenido() {
    MasterMartiniAppTheme {
        TarjetaContenidoTecnico(
            contenido = ContenidoTecnicoInicial.obtener().first(),
            onAbrir = {}
        )
    }
}
