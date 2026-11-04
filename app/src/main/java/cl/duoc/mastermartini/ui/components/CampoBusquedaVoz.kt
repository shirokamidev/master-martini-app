package cl.duoc.mastermartini.ui.components

import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.RecognizerIntent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun CampoBusquedaVoz(
    texto: String,
    onTextoCambiado: (String) -> Unit,
    pista: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val vibrar = recordarVibracionInteraccion()
    val reconocimiento = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { resultado ->
        if (resultado.resultCode == android.app.Activity.RESULT_OK) {
            val frases = resultado.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val primera = frases?.firstOrNull()
            if (!primera.isNullOrBlank()) onTextoCambiado(primera.take(100))
        }
    }
    OutlinedTextField(
        value = texto,
        onValueChange = { onTextoCambiado(it.take(100)) },
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(pista, maxLines = 2) },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = VerdePino) },
        trailingIcon = {
            Row {
                if (texto.isNotEmpty()) {
                    IconButton(onClick = { onTextoCambiado("") }) {
                        Icon(Icons.Default.Close, contentDescription = "Limpiar búsqueda", tint = VerdePino)
                    }
                }
                IconButton(onClick = {
                    vibrar()
                    val voz = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-CL")
                        putExtra(RecognizerIntent.EXTRA_PROMPT, "¿Qué estás buscando?")
                    }
                    try {
                        reconocimiento.launch(voz)
                    } catch (_: ActivityNotFoundException) {
                        Toast.makeText(context, "El dispositivo no dispone de reconocimiento de voz.", Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Icon(Icons.Default.Mic, contentDescription = "Buscar por voz", tint = VerdePino)
                }
            }
        },
        singleLine = false,
        minLines = 1,
        maxLines = 2,
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioTarjeta),
        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
            bordeSinFoco = BordeLino
        )
    )
}
