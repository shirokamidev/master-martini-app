package cl.duoc.mastermartini.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.EstadoContraste


@Composable
fun PreferenciasAccesibilidad(
    escalaFuente: Float,
    altoContraste: Boolean,
    vibracionActiva: Boolean,
    onCambiarEscala: (Float) -> Unit,
    onCambiarContraste: (Boolean) -> Unit,
    onCambiarVibracion: (Boolean) -> Unit,
    onRestablecer: () -> Unit
) {
    val contrasteVisible = EstadoContraste.activado.value
    var confirmacion by remember { mutableStateOf("") }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.AccessibilityNew, contentDescription = null, tint = VerdePino, modifier = Modifier.size(20.dp).alinearPrimeraLinea(24.sp, 20.dp))
                Text("Accesibilidad y lectura", color = TextoPrincipal, fontWeight = FontWeight.Bold)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.FormatSize, contentDescription = null, tint = TextoSecundario, modifier = Modifier.size(18.dp).alinearPrimeraLinea(24.sp, 18.dp))
                    Text("Tamaño de letra", color = TextoPrincipal)
                }
                Text(
                    when {
                        escalaFuente <= 1.05f -> "Normal"
                        escalaFuente <= 1.20f -> "Mediana"
                        else -> "Grande"
                    },
                    color = VerdePino,
                    fontWeight = FontWeight.Bold
                )
            }
            Slider(
                value = escalaFuente,
                onValueChange = { valor ->
                    confirmacion = "Preferencias actualizadas correctamente."
                    onCambiarEscala(valor)
                },
                valueRange = 1f..1.25f,
                steps = 1,
                colors = SliderDefaults.colors(
                    thumbColor = VerdePino,
                    activeTrackColor = VerdePino,
                    inactiveTrackColor = BordeLino
                )
            )
            HorizontalDivider(color = BordeLino)
            PreferenciaInterruptor(
                titulo = "Modo alto contraste",
                descripcion = "Resalta los bordes y mejora la legibilidad",
                activada = contrasteVisible,
                onCambiar = { valor ->
                    EstadoContraste.activado.value = valor
                    confirmacion = "Preferencias actualizadas correctamente."
                    onCambiarContraste(valor)
                }
            )
            HorizontalDivider(color = BordeLino)
            PreferenciaInterruptor(
                titulo = "Vibración de respuesta",
                descripcion = "Confirma favoritos y acciones importantes",
                activada = vibracionActiva,
                onCambiar = { valor ->
                    confirmacion = "Preferencias actualizadas correctamente."
                    onCambiarVibracion(valor)
                }
            )
            if (confirmacion.isNotBlank()) MensajeFormulario(confirmacion, correcto = true)
            cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                texto = "Restablecer accesibilidad",
                onClick = {
                    confirmacion = "Accesibilidad restablecida correctamente."
                    EstadoContraste.activado.value = false
                    onRestablecer()
                }
            )
        }
    }
}

@Composable
private fun PreferenciaInterruptor(
    titulo: String,
    descripcion: String,
    activada: Boolean,
    onCambiar: (Boolean) -> Unit
) {
    val colorTexto by animateColorAsState(
        targetValue = if (activada) VerdePino else TextoPrincipal,
        label = "Estado de preferencia"
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(titulo, color = colorTexto, fontWeight = FontWeight.Medium)
            Text(descripcion, color = TextoSecundario, fontSize = EscalaTexto.detalle)
        }
        Switch(
            checked = activada,
            onCheckedChange = onCambiar,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = VerdePino,
                uncheckedTrackColor = BordeLino,
                uncheckedThumbColor = Color.White,
                uncheckedBorderColor = VerdePino
            )
        )
    }
}
