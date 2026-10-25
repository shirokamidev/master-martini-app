package cl.duoc.mastermartini.ui.components

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Surface
import cl.duoc.mastermartini.ui.design.atoms.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.VerdePino

@Composable
fun MediaPreviewImage(uri: String, descripcion: String, modifier: Modifier = Modifier) {
    var mostrarAmpliada by remember(uri) { mutableStateOf(false) }
    ImagenEnCarga(
        model = uri,
        contentDescription = "$descripcion. Toca para ampliar",
        contentScale = ContentScale.Crop,
        modifier = modifier.clip(RoundedCornerShape(12.dp))
            .border(1.dp, BordeLino, RoundedCornerShape(12.dp))
            .clickable { mostrarAmpliada = true }
    )
    if (mostrarAmpliada) {
        Dialog(onDismissRequest = { mostrarAmpliada = false }, properties = propiedadesDialogoAdaptable()) {
            Surface(
                modifier = anchoDialogoAdaptable(Modifier.fillMaxWidth()),
                color = CremaMarfil,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, BordeLino)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(descripcion, color = VerdePino, fontWeight = FontWeight.Bold)
                    ImagenEnCarga(
                        model = uri,
                        contentDescription = descripcion,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxWidth().heightIn(min = 160.dp, max = LocalConfiguration.current.screenHeightDp.dp * 0.65f)
                            .height((LocalConfiguration.current.screenHeightDp * 0.52f).dp)
                    )
                    Button(onClick = { mostrarAmpliada = false }, modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = VerdePino)) {
                        Text("Cerrar", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun MediaPreviewVideo(uri: String, descripcion: String, modifier: Modifier = Modifier) {
    var mostrarAmpliado by remember(uri) { mutableStateOf(false) }
    var portadaLista by remember(uri) { mutableStateOf(false) }
    Box(
        modifier = modifier.clip(RoundedCornerShape(12.dp))
            .border(1.dp, BordeLino, RoundedCornerShape(12.dp))
            .clickable(enabled = portadaLista) { mostrarAmpliado = true },
        contentAlignment = Alignment.Center
    ) {
        VideoThumbnail(
            uriVideo = Uri.parse(uri),
            imagenUri = "",
            modifier = Modifier.fillMaxSize(),
            onPortadaLista = { portadaLista = true }
        )
        if (portadaLista) {
            BotonReproducirVideo(onClick = { mostrarAmpliado = true })
        }
    }
    if (mostrarAmpliado) {
        Dialog(onDismissRequest = { mostrarAmpliado = false }, properties = propiedadesDialogoAdaptable()) {
            Surface(
                modifier = anchoDialogoAdaptable(Modifier.fillMaxWidth()),
                color = CremaMarfil,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, BordeLino)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(descripcion, color = VerdePino, fontWeight = FontWeight.Bold)
                    ReproductorVideo(uriVideo = Uri.parse(uri),
                        modifier = Modifier.fillMaxWidth().heightIn(min = 170.dp, max = LocalConfiguration.current.screenHeightDp.dp * 0.50f)
                            .height((LocalConfiguration.current.screenHeightDp * 0.34f).dp))
                    Button(onClick = { mostrarAmpliado = false }, modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = VerdePino)) {
                        Text("Cerrar", color = Color.White)
                    }
                }
            }
        }
    }
}
