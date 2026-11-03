package cl.duoc.mastermartini.ui.components

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


@Composable
fun SelectorCoordenadas(
    latitud: String,
    longitud: String,
    referenciaLocal: String = "",
    onUbicacionElegida: (Double, Double) -> Unit
) {
    val contexto = LocalContext.current
    val gps = remember { LocationServices.getFusedLocationProviderClient(contexto) }
    val coroutineScope = rememberCoroutineScope()
    var mensaje by remember { mutableStateOf("") }
    var consultando by remember { mutableStateOf(false) }

    fun obtenerUbicacion() {
        val permitido = ContextCompat.checkSelfPermission(
            contexto, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(
            contexto, Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        if (!permitido) {
            mensaje = "Debes autorizar el uso de ubicación."
            return
        }
        try {
            gps.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                CancellationTokenSource().token
            ).addOnSuccessListener { ubicacion ->
                if (ubicacion == null) {
                    mensaje = "No se pudo obtener la ubicación. Ingresa la dirección del local."
                } else {
                    onUbicacionElegida(ubicacion.latitude, ubicacion.longitude)
                    mensaje = "Ubicación seleccionada correctamente. Comprueba que corresponda al local."
                }
            }.addOnFailureListener {
                mensaje = "No se pudo consultar la ubicación."
            }
        } catch (_: SecurityException) {
            mensaje = "Debes autorizar el uso de ubicación."
        }
    }

    val permisos = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { resultados ->
        if (resultados.values.any { it }) obtenerUbicacion()
        else mensaje = "Debes autorizar el uso de ubicación."
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedButton(
            onClick = {
                if (referenciaLocal.isBlank() || referenciaLocal.trim().trim(',').isBlank()) {
                    mensaje = "Escribe primero el nombre y la dirección del local."
                } else {
                    consultando = true
                    coroutineScope.launch {
                        val encontrado = withContext(Dispatchers.IO) {
                            try {
                                @Suppress("DEPRECATION")
                                Geocoder(contexto, Locale.forLanguageTag("es-CL"))
                                    .getFromLocationName("$referenciaLocal, Chile", 1)
                                    ?.firstOrNull()
                            } catch (_: Exception) {
                                null
                            }
                        }
                        consultando = false
                        if (encontrado != null) {
                            onUbicacionElegida(encontrado.latitude, encontrado.longitude)
                            mensaje = "Coordenadas seleccionadas correctamente. Comprueba el local en Google Maps."
                        } else {
                            mensaje = "No se encontró la dirección. Comprueba la comuna o escribe las coordenadas."
                        }
                    }
                }
            },
            enabled = !consultando,
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
        ) {
            Text(if (consultando) "Buscando dirección..." else "Buscar coordenadas por dirección")
        }
        OutlinedButton(
            onClick = {
                val busqueda = if (referenciaLocal.trim().trim(',').isNotBlank()) {
                    "$referenciaLocal, Chile"
                } else {
                    "$latitud,$longitud"
                }
                try {
                    val enlace = Uri.parse(
                        "https://www.google.com/maps/search/?api=1&query=${Uri.encode(busqueda)}"
                    )
                    contexto.startActivity(Intent(Intent.ACTION_VIEW, enlace))
                } catch (_: Exception) {
                    mensaje = "No se pudo abrir Google Maps."
                }
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
            enabled = referenciaLocal.isNotBlank() ||
                (latitud.toDoubleOrNull() != null && longitud.toDoubleOrNull() != null), shape = RoundedCornerShape(Dimensiones.radioBoton)
        ) { Text("Verificar dirección en Google Maps") }
        OutlinedButton(
            onClick = {
                val concedido = ContextCompat.checkSelfPermission(
                    contexto, Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(
                    contexto, Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
                if (concedido) obtenerUbicacion()
                else permisos.launch(arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ))
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
        ) { Text("Usar mi ubicación actual") }
        if (mensaje.isNotBlank()) {
            MensajeFormulario(mensaje, esMensajeCorrecto(mensaje))
        }
    }
}
