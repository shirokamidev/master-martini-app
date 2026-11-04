package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun SeguridadCuentaScreen(
    usuarioId: Int,
    eliminarCuenta: Boolean,
    contenidoViewModel: ContenidoViewModel,
    onVolver: () -> Unit,
    onCuentaEliminada: () -> Unit
) {
    var claveActual by remember { mutableStateOf("") }
    var claveNueva by remember { mutableStateOf("") }
    var confirmacion by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var intento by remember { mutableStateOf(false) }
    var procesando by remember { mutableStateOf(false) }
    val titulo = if (eliminarCuenta) "Eliminar mi cuenta" else "Cambiar contraseña"
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(CremaMarfil).imePadding(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onVolver) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = VerdePino)
                }
                Text(titulo, color = VerdePino, fontWeight = FontWeight.Bold,
                    style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
            }
        }
        if (eliminarCuenta) {
            item { Text("Esta acción es permanente en este dispositivo. Se eliminarán los datos asociados a tu cuenta, tus favoritos, consultas y progreso de cursos.") }
            item {
                CampoClaveCuenta("Contraseña actual *", claveActual, { claveActual = it; mensaje = "" },
                    if (intento && claveActual.isBlank()) "Ingresa tu contraseña para confirmar la eliminación." else null)
            }
        } else {
            item {
                CampoClaveCuenta("Contraseña actual *", claveActual, { claveActual = it; mensaje = "" },
                    if (intento && claveActual.isBlank()) "Ingresa tu contraseña actual." else null)
            }
            item {
                CampoClaveCuenta("Nueva contraseña *", claveNueva, { claveNueva = it; mensaje = "" },
                    if (intento && !campoCumpleFormato(claveNueva, "Contraseña")) "Ingresa una contraseña válida." else null)
            }
            item {
                CampoClaveCuenta("Confirmar nueva contraseña *", confirmacion, { confirmacion = it; mensaje = "" },
                    if (intento && (confirmacion.isBlank() || claveNueva != confirmacion)) "Las contraseñas deben coincidir." else null)
            }
        }
        if (mensaje.isNotBlank()) {
            item { MensajeFormulario(mensaje, esMensajeCorrecto(mensaje)) }
        }
        item {
            Button(
                onClick = {
                    intento = true
                    if (usuarioId <= 0) {
                        mensaje = "Inicia sesión para continuar."
                    } else if (eliminarCuenta) {
                        if (claveActual.isBlank()) {
                            mensaje = MENSAJE_CAMPOS_PENDIENTES
                        } else {
                            procesando = true
                            mensaje = ""
                            contenidoViewModel.eliminarMiCuenta(usuarioId, claveActual) { exito, resultado ->
                                mensaje = resultado
                                procesando = false
                                if (exito) onCuentaEliminada()
                            }
                        }
                    } else if (claveActual.isBlank() || !campoCumpleFormato(claveNueva, "Contraseña") ||
                        confirmacion != claveNueva) {
                        mensaje = MENSAJE_CAMPOS_PENDIENTES
                    } else {
                        procesando = true
                        mensaje = ""
                        contenidoViewModel.cambiarContrasena(usuarioId, claveActual, claveNueva, confirmacion) { resultado ->
                            mensaje = resultado
                            procesando = false
                            if (resultado.startsWith("Contraseña actualizada")) onVolver()
                        }
                    }
                },
                enabled = !procesando,
                modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                shape = RoundedCornerShape(Dimensiones.radioBoton),
                colors = ButtonDefaults.buttonColors(containerColor = if (eliminarCuenta) ErrorRojo else VerdePino, disabledContainerColor = if (eliminarCuenta) ErrorRojo else VerdePino)
            ) {
                TextoBotonOperacion(if (eliminarCuenta) "Eliminar definitivamente" else "Guardar contraseña", procesando)
            }
        }
    }
}

@Composable
private fun CampoClaveCuenta(
    etiqueta: String,
    valor: String,
    onCambiar: (String) -> Unit,
    error: String?
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario(etiqueta)
        OutlinedTextField(
            value = valor,
            onValueChange = { onCambiar(it.take(72)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text(cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario(etiqueta)) },
            visualTransformation = PasswordVisualTransformation(),
            isError = error != null,
            trailingIcon = { IconoEstadoCampo(valor, etiqueta, error = error != null, valido = false) }
        )
        if (error != null) TextoErrorCampo(error)
    }
}
