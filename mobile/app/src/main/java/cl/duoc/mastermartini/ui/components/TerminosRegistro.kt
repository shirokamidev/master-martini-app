package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.design.atoms.Checkbox
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun TerminosRegistro(
    aceptado: Boolean,
    error: String?,
    onCambiar: (Boolean) -> Unit
) {
    var mostrarCondiciones by remember { mutableStateOf(false) }
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Checkbox(
                checked = aceptado,
                onCheckedChange = onCambiar,
                modifier = Modifier.size(Dimensiones.altoCasillaMinimo)
            )
            Column(modifier = Modifier.weight(1f).alinearTextoConCasilla(24.sp, Dimensiones.altoCasillaMinimo)) {
                Text(
                    cl.duoc.mastermartini.ui.design.foundations.etiquetaFormulario("Acepto los términos y condiciones de uso *"),
                    color = TextoPrincipal,
                    lineHeight = EspaciadoLineasTexto.linea24,
                    modifier = Modifier.clickable { onCambiar(!aceptado) }
                )
                Text(
                    "Leer las condiciones",
                    color = VerdePino,
                    modifier = Modifier.clickable { mostrarCondiciones = true }
                )
            }
        }
        if (error != null) {
            TextoErrorCampo(error)
        }
    }

    if (mostrarCondiciones) {
        val altoMaximo = androidx.compose.ui.platform.LocalConfiguration.current.screenHeightDp.dp * 0.86f
        androidx.compose.ui.window.Dialog(
            onDismissRequest = { mostrarCondiciones = false },
            properties = propiedadesDialogoAdaptable()
        ) {
            androidx.compose.material3.Surface(
                modifier = anchoDialogoAdaptable(
                    Modifier.fillMaxWidth().padding(horizontal = 12.dp)
                ),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioDialogo),
                color = CremaMarfil
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().heightIn(max = altoMaximo).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        "Condiciones de uso",
                        color = VerdePino,
                        style = androidx.compose.material3.MaterialTheme.typography.titleLarge
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth().weight(1f, fill = false)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text("Uso de la aplicación", color = TextoPrincipal,
                            style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                        Text("Master Martini Chile ofrece información sobre productos, recetas, cursos y contenidos profesionales. La disponibilidad de productos, los horarios y los puntos de venta deben confirmarse antes de realizar una compra.")
                        Text("Tus datos y preferencias", color = TextoPrincipal,
                            style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                        Text("Los datos de tu cuenta, intereses y actividades se conservan en este dispositivo para que puedas utilizar las funciones de la aplicación. La información que ingresas no se envía automáticamente a la empresa.")
                        Text("Comunicaciones", color = TextoPrincipal,
                            style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                        Text("La autorización para recibir noticias y promociones es independiente de la aceptación de estas condiciones. Puedes cambiar tu preferencia cuando quieras.")
                        Text("Privacidad", color = TextoPrincipal,
                            style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                        Text("Para conocer el tratamiento de datos que realiza Martini Professional en sus servicios oficiales, consulta su política de privacidad.")
                        Text("Consultar la política de privacidad oficial", color = VerdePino,
                            modifier = Modifier.clickable {
                                val enlace = android.net.Uri.parse("https://www.martiniprofessional.cl/privacy-policy")
                                context.startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, enlace))
                            })
                    }
                    cl.duoc.mastermartini.ui.design.atoms.Button(
                        onClick = { mostrarCondiciones = false },
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
                    ) { Text("Cerrar") }
                }
            }
        }
    }
}
