package cl.duoc.mastermartini.presentation.gestion

import cl.duoc.mastermartini.ui.components.TextoBotonOperacion
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Lock
import cl.duoc.mastermartini.ui.design.atoms.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.RespuestaConsultaInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.ui.components.TarjetaMensajeConsulta
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
internal fun GuestInquiryConversation(
    consulta: ConsultaInvitadoEntity,
    contacto: ContactoInvitadoEntity,
    respuestas: List<RespuestaConsultaInvitadoEntity>,
    usuarios: List<UsuarioEntity>,
    cuenta: UsuarioEntity?,
    database: BaseDatosAplicacion,
    onVolver: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val confirmacionCerrar = LocalConfirmacionEliminacionGestion.current
    var mensaje by remember(consulta.id) { mutableStateOf("") }
    var error by remember(consulta.id) { mutableStateOf(false) }
    var errorOperacion by remember(consulta.id) { mutableStateOf("") }
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    val ocupado = operaciones.isNotEmpty()
    val fecha = remember { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL")) }
    val cerrada = consulta.estado == "Cerrada"

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Detalle de la consulta", color = VerdePino,
            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold
        )
        cl.duoc.mastermartini.ui.components.InquirySubmittedFields(
            fields = listOf(
                "Tipo de actividad" to consulta.actividad,
                "Tipo de solicitud" to consulta.asunto,
                "Primer nombre" to contacto.primerNombre,
                "Segundo nombre" to contacto.segundoNombre,
                "Primer apellido" to contacto.primerApellido,
                "Segundo apellido" to contacto.segundoApellido,
                "Correo electrónico" to contacto.correo,
                "Teléfono" to contacto.telefono,
                "Razón social" to contacto.razonSocial,
                "Código postal" to contacto.codigoPostal,
                "Región" to contacto.region,
                "Recibir información y novedades" to if (contacto.comunicaciones) "Sí" else "No",
                "Tipo de usuario" to "Invitado"
            )
        )
        Text(
            "Estado: ${consulta.estado}",
            color = if (cerrada) ErrorRojo else VerdePino,
            fontWeight = FontWeight.SemiBold
        )

        TarjetaMensajeConsulta(
            nombre = contacto.nombreCompleto,
            texto = consulta.mensaje,
            fecha = fecha.format(Date(consulta.fecha))
        )
        respuestas.forEach { respuesta ->
            val autor = usuarios.firstOrNull { it.id == respuesta.administradorId }
            TarjetaMensajeConsulta(
                nombre = "${autor?.nombre ?: "Administrador"} - Administrador del Sistema",
                texto = respuesta.texto,
                fecha = fecha.format(Date(respuesta.fecha))
            )
        }

        if (cerrada) {
            Card(
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                border = BorderStroke(1.dp, BordeLino)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = VerdePino)
                    Text("Esta consulta está cerrada y ya no admite nuevos mensajes.", color = TextoSecundario)
                }
            }
        } else {
            Text("Responder consulta", color = VerdePino, fontWeight = FontWeight.Bold)
            Text("La respuesta quedará registrada en la consulta y estará disponible mediante su código.", color = TextoSecundario)
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = mensaje,
                    onValueChange = { mensaje = it.take(600); error = false; errorOperacion = "" },
                    placeholder = { Text("Escribe tu mensaje (5 a 600 caracteres)", modifier = Modifier.padding(end = 32.dp)) },
                    modifier = Modifier.fillMaxWidth(), minLines = 3, maxLines = 6, isError = error
                )
                if (error) {
                    Icon(
                        Icons.Default.ErrorOutline, contentDescription = "Revisa el mensaje",
                        tint = ErrorRojo,
                        modifier = Modifier.align(Alignment.TopEnd).padding(top = 12.dp, end = 12.dp).size(22.dp)
                    )
                }
            }
            if (error) {
                Text("Escribe un mensaje de 5 a 600 caracteres.", color = ErrorRojo, fontWeight = FontWeight.Bold)
            }
            if (errorOperacion.isNotBlank()) {
                cl.duoc.mastermartini.ui.components.MensajeFormulario(errorOperacion, correcto = false)
            }
            Button(
                enabled = !ocupado,
                onClick = {
                    if (cuenta == null || EstadoOperacionesGestion.operaciones.value.isNotEmpty()) return@Button
                    val texto = mensaje.trim()
                    if (texto.length !in 5..600) {
                        error = true
                    } else {
                        errorOperacion = ""
                        scope.lanzarOperacionGestion(
                            TipoOperacionGestion.RESPONDER,
                            alError = { fallo -> errorOperacion = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(fallo, "No se pudo guardar la respuesta.") }
                        ) {
                            cl.duoc.mastermartini.data.repository.ComunicacionesRemotas(database).responder(consulta.id, texto, true, true)
                            mensaje = ""
                            error = false
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = VerdePino, disabledContainerColor = VerdePino),
                shape = RoundedCornerShape(13.dp)
            ) {
                TextoBotonOperacion("Guardar respuesta", operaciones.contains(TipoOperacionGestion.RESPONDER))
            }
            Button(
                enabled = !ocupado,
                onClick = {
                    confirmacionCerrar?.solicitar("cerrar-consulta:${consulta.id}", consulta.asunto) {
                        errorOperacion = ""
                        scope.lanzarOperacionGestion(
                            TipoOperacionGestion.CERRAR,
                            alError = { fallo -> errorOperacion = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(fallo, "No se pudo cerrar la consulta.") }
                        ) {
                            cl.duoc.mastermartini.data.repository.ComunicacionesRemotas(database).cambiarConsulta(consulta.id, true, "Cerrada")
                            scope.launch { confirmacionCerrar?.mostrarAviso("Consulta cerrada correctamente") }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRojo, disabledContainerColor = ErrorRojo),
                shape = RoundedCornerShape(13.dp)
            ) {
                TextoBotonOperacion("Cerrar consulta", operaciones.contains(TipoOperacionGestion.CERRAR))
            }
        }
    }
}
