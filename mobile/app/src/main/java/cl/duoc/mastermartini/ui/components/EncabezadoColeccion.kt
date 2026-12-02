package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.CheapPineSans
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun EncabezadoColeccion(
    subtitulo: String,
    titulo: String,
    descripcion: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = subtitulo.uppercase(),
            color = DoradoCaramelo,
            fontFamily = CheapPineSans,
            fontSize = EscalaTexto.tituloTarjetaAmplio,
            fontWeight = FontWeight.Normal,
            lineHeight = EspaciadoLineasTexto.linea26
        )
        Text(
            text = titulo.uppercase(),
            color = VerdePino,
            fontFamily = CheapPineSans,
            fontSize = EscalaTexto.encabezado,
            fontWeight = FontWeight.Normal,
            lineHeight = EspaciadoLineasTexto.linea34
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = descripcion,
            color = TextoSecundario,
            fontSize = EscalaTexto.etiqueta,
            lineHeight = EspaciadoLineasTexto.linea21
        )
    }
}
