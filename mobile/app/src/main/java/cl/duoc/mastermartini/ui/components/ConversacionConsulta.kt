package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.ErrorOutline
import cl.duoc.mastermartini.ui.design.atoms.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaMensajeEntity
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ConversacionConsulta(
    consulta: ConsultaContactoEntity,
    mensajes: List<ConsultaMensajeEntity>,
    nombresAutores: Map<Int, String>,
    administrador: Boolean,
    mostrarVolver: Boolean = true,
    detalleAdministrativo: String = "",
    onVolver: () -> Unit,
    onEnviar: (String) -> Unit,
    onCerrar: () -> Unit = {},
    onOcultar: () -> Unit = {},
    procesandoEnvio: Boolean = false,
    procesandoCierre: Boolean = false,
    esperarConfirmacion: Boolean = false,
    enviosConfirmados: Int = 0,
    errorOperacion: String = "",
    procesandoOcultar: Boolean = false
) {
    var mensajeNuevo by remember(consulta.id) { mutableStateOf("") }
    var error by remember(consulta.id) { mutableStateOf("") }
    androidx.compose.runtime.LaunchedEffect(enviosConfirmados) {
        if (esperarConfirmacion && enviosConfirmados > 0) {
            mensajeNuevo = ""
            error = ""
        }
    }
    val ocupado = procesandoEnvio || procesandoCierre || procesandoOcultar
    val cerrada = consulta.estado == "Cerrada"
    val fecha = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL")) }

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (mostrarVolver) Button(onClick = onVolver, modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = VerdePino), shape = RoundedCornerShape(13.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            androidx.compose.foundation.layout.Spacer(modifier = Modifier.size(8.dp))
            Text("Volver al historial", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Text("Detalle de la consulta", color = VerdePino,
            style = androidx.compose.material3.MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        if (administrador) {
            val informacionAnterior = consulta.mensaje.substringAfter("\n\nActividad: ", "").trim()
            val actividad = consulta.actividad.ifBlank { informacionAnterior.substringBefore(". Nombre:") }
            val detalles = if (detalleAdministrativo.isNotBlank()) {
                detalleAdministrativo
            } else if (informacionAnterior.contains(". Nombre:")) {
                "Nombre:" + informacionAnterior.substringAfter(". Nombre:")
                    .replace(Regex("\\. (?=[A-ZÁÉÍÓÚ][^:]*:)"), "\n")
            } else detalleAdministrativo
            InquirySubmittedFields(
                fields = listOf(
                    "Tipo de actividad" to actividad,
                    "Tipo de solicitud" to consulta.asunto
                ) + detalles.lineSequence().filter { it.isNotBlank() }.map { detalle ->
                    val separador = detalle.indexOf(':')
                    if (separador > 0) detalle.take(separador).trim() to detalle.drop(separador + 1).trim()
                    else "Información adicional" to detalle
                }.toList()
            )
        } else {
            Text(consulta.asunto, color = TextoPrincipal, modifier = Modifier.fillMaxWidth(),
                style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold, maxLines = 2,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
        }
        Text("Estado: ${consulta.estado}", color = if (cerrada) ErrorRojo else VerdePino, fontWeight = FontWeight.SemiBold)
        TarjetaMensajeConsulta(
            nombre = nombresAutores[consulta.usuarioId] ?: "Cliente",
            texto = consulta.mensaje.substringBefore("\n\nActividad:"),
            fecha = fecha.format(Date(consulta.fecha))
        )
        if (consulta.respuesta.isNotBlank()) {
            TarjetaMensajeConsulta("Equipo Master Martini", consulta.respuesta, "Respuesta anterior")
        }
        mensajes.forEach { mensaje ->
            TarjetaMensajeConsulta(
                nombre = nombresAutores[mensaje.autorUsuarioId] ?: "Equipo Master Martini",
                texto = mensaje.texto,
                fecha = fecha.format(Date(mensaje.fecha))
            )
        }
        if (cerrada) {
            Card(colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                border = BorderStroke(1.dp, BordeLino)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = VerdePino)
                    Text("Esta consulta está cerrada y ya no admite nuevos mensajes.", color = TextoSecundario)
                }
            }
        } else {
            Text(if (administrador) "Responder consulta" else "Agregar seguimiento",
                fontWeight = FontWeight.Bold, color = VerdePino)
            Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = mensajeNuevo,
                        onValueChange = { mensajeNuevo = it.take(600); error = "" },
                        placeholder = { Text("Escribe tu mensaje (5 a 600 caracteres)", modifier = Modifier.padding(end = 32.dp)) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        maxLines = 6,
                        isError = error.isNotBlank()
                    )
                    if (error.isNotBlank()) {
                        Icon(
                            Icons.Default.ErrorOutline,
                            contentDescription = "Revisa el mensaje",
                            tint = ErrorRojo,
                            modifier = Modifier.align(Alignment.TopEnd).padding(top = 12.dp, end = 12.dp).size(22.dp)
                        )
                    }
                }
                if (error.isNotBlank()) TextoErrorCampo(error)
            }
            if (error.isNotBlank()) {
                MensajeFormulario(cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES, correcto = false)
            }
            if (errorOperacion.isNotBlank()) {
                MensajeFormulario(errorOperacion, correcto = false)
            }
            Button(
                enabled = !ocupado,
                onClick = {
                    val texto = mensajeNuevo.trim()
                    if (texto.length !in 5..600) {
                        error = "Escribe un mensaje de 5 a 600 caracteres."
                    } else {
                        onEnviar(texto)
                        if (!esperarConfirmacion) mensajeNuevo = ""
                        error = ""
                    }
                }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = VerdePino, disabledContainerColor = VerdePino),
                shape = RoundedCornerShape(13.dp)
            ) {
                if (!administrador && !procesandoEnvio) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null)
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.size(8.dp))
                }
                if (administrador || procesandoEnvio) {
                    TextoBotonOperacion(if (administrador) "Enviar respuesta" else "Enviar seguimiento", procesandoEnvio)
                } else {
                    Text("Enviar seguimiento", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
        if (administrador && !cerrada) {
            Button(onClick = onCerrar, enabled = !ocupado, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRojo, disabledContainerColor = ErrorRojo), shape = RoundedCornerShape(13.dp)) {
                TextoBotonOperacion("Cerrar consulta", procesandoCierre)
            }
        }
        if (!administrador) {
            Button(
                onClick = onOcultar,
                enabled = !ocupado,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRojo),
                shape = RoundedCornerShape(13.dp)
            ) {
                if (procesandoOcultar) {
                    TextoBotonOperacion("Quitar de mi historial", true)
                } else {
                    Icon(Icons.Default.DeleteOutline, contentDescription = null,
                        tint = Color.White, modifier = Modifier.size(20.dp))
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.size(8.dp))
                    Text("Quitar de mi historial", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
internal fun TarjetaMensajeConsulta(nombre: String, texto: String, fecha: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(nombre, color = VerdePino, fontWeight = FontWeight.Bold,
                maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(texto, color = TextoPrincipal)
            Text(fecha, color = TextoSecundario,
                style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun InquirySubmittedFields(fields: List<Pair<String, String>>) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        fields.forEach { (label, value) ->
            val contenido = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append("$label:") }
                append(" ")
                append(value.ifBlank { "No informado" })
            }
            Text(contenido, color = TextoSecundario)
        }
    }
}


@Composable
fun DetalleSeguimientoInvitado(
    consulta: cl.duoc.mastermartini.data.remote.SeguimientoConsultaDTO,
    onVolver: () -> Unit
) {
    val formatoFecha = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL")) }
    Button(onClick = onVolver, modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = VerdePino), shape = RoundedCornerShape(13.dp)) {
        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.size(8.dp))
        Text("Volver a la consulta", color = Color.White, fontWeight = FontWeight.Bold)
    }
    Text("Detalle de la consulta", color = VerdePino,
        style = androidx.compose.material3.MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    InquirySubmittedFields(
        fields = listOf(
            "Tipo de actividad" to consulta.actividad.orEmpty(),
            "Tipo de solicitud" to consulta.asunto,
            "Primer nombre" to consulta.primerNombre.orEmpty(),
            "Segundo nombre" to consulta.segundoNombre.orEmpty(),
            "Primer apellido" to consulta.primerApellido.orEmpty(),
            "Segundo apellido" to consulta.segundoApellido.orEmpty(),
            "Correo electrónico" to consulta.correo.orEmpty(),
            "Teléfono" to consulta.telefono.orEmpty(),
            "Razón social" to consulta.razonSocial.orEmpty(),
            "Código postal" to consulta.codigoPostal.orEmpty(),
            "Región" to consulta.region.orEmpty(),
            "Recibir información y novedades" to if (consulta.comunicaciones == true) "Sí" else "No",
            "Tipo de usuario" to "Invitado"
        )
    )
    Text("Estado: ${consulta.estado}", color = if (consulta.estado == "Cerrada") ErrorRojo else VerdePino,
        fontWeight = FontWeight.SemiBold)
    TarjetaMensajeConsulta(consulta.nombreCompleto, consulta.mensaje,
        consulta.fecha?.let { formatoFecha.format(Date(it)) } ?: "Fecha no registrada")
    if (!consulta.respuesta.isNullOrBlank()) {
        TarjetaMensajeConsulta("Administrador (nombre no registrado)", consulta.respuesta, "Respuesta anterior")
    }
    consulta.respuestas.forEach { respuesta ->
        TarjetaMensajeConsulta("${respuesta.nombreAutor} - Administrador del Sistema", respuesta.texto,
            respuesta.fecha?.let { formatoFecha.format(Date(it)) } ?: "Fecha no registrada")
    }
    if (consulta.respuesta.isNullOrBlank() && consulta.respuestas.isEmpty()) {
        Text("Todavía no hay respuestas.", color = TextoSecundario)
    }
    if (consulta.estado == "Cerrada") {
        Card(colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
            border = BorderStroke(1.dp, BordeLino)) {
            Row(modifier = Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.Lock, contentDescription = null, tint = VerdePino)
                Text("Esta consulta está cerrada y ya no admite nuevos mensajes.", color = TextoSecundario)
            }
        }
    }
}
