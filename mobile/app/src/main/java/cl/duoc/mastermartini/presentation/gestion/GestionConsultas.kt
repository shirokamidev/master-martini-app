package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import cl.duoc.mastermartini.ui.design.atoms.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaInvitadoEntity
import cl.duoc.mastermartini.data.notification.TipoNotificacion
import cl.duoc.mastermartini.data.repository.GestionRepository
import cl.duoc.mastermartini.presentation.contacto.ContactoViewModel
import cl.duoc.mastermartini.presentation.contacto.ContactoViewModelFactory
import cl.duoc.mastermartini.ui.components.ConversacionConsulta
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.launch

private data class ConsultaListado(
    val fecha: Long,
    val registrada: ConsultaContactoEntity? = null,
    val invitada: ConsultaInvitadoEntity? = null
)

@Composable
internal fun GestionConsultas() {
    val contexto = LocalContext.current.applicationContext
    val viewModel: ContactoViewModel = viewModel(factory = ContactoViewModelFactory(contexto))
    val consultas by viewModel.todas().collectAsState(initial = emptyList())
    val ultimosMensajes by remember(viewModel) { viewModel.ultimosMensajes() }.collectAsState(initial = emptyList())
    val invitadas by remember(viewModel) { viewModel.consultasInvitados() }.collectAsState(initial = emptyList())
    val contactos by remember(viewModel) { viewModel.contactosInvitados() }.collectAsState(initial = emptyList())
    val respuestasInvitados by remember(viewModel) { viewModel.respuestasInvitados() }.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    val confirmacionCerrar = LocalConfirmacionEliminacionGestion.current
    val base = remember(contexto) { BaseDatosAplicacion.obtener(contexto) }
    val usuarios by remember(base) { base.usuarioDao().obtenerTodos() }.collectAsState(initial = emptyList())
    val usuarioActual by remember(base) { base.usuarioDao().obtenerUsuario() }.collectAsState(initial = null)
    var seleccionadaId by remember { mutableStateOf<Int?>(null) }
    var invitadaSeleccionadaId by remember { mutableStateOf<Int?>(null) }
    var busqueda by remember { mutableStateOf("") }
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    var errorOperacion by remember(seleccionadaId) { mutableStateOf("") }
    var enviosConfirmados by remember(seleccionadaId) { mutableStateOf(0) }
    val mensajeContacto by viewModel.mensaje.collectAsState()
    androidx.compose.runtime.LaunchedEffect(seleccionadaId) {
        viewModel.limpiarMensaje()
    }
    val seleccionada = consultas.firstOrNull { it.id == seleccionadaId }
    val invitadaSeleccionada = invitadas.firstOrNull { it.id == invitadaSeleccionadaId }
    if (invitadaSeleccionada != null) {
        RegistrarVolverGestion(onVolver = { invitadaSeleccionadaId = null })
        val contacto = contactos.firstOrNull { it.id == invitadaSeleccionada.contactoId }
        if (contacto != null) {
            GuestInquiryConversation(
                consulta = invitadaSeleccionada, contacto = contacto,
                respuestas = respuestasInvitados.filter { it.consultaId == invitadaSeleccionada.id },
                usuarios = usuarios, cuenta = usuarioActual, database = base,
                onVolver = { invitadaSeleccionadaId = null }
            )
        }
        return
    }

    if (seleccionada != null) {
        RegistrarVolverGestion(onVolver = { seleccionadaId = null })
        val mensajes by remember(seleccionada.id) { viewModel.mensajes(seleccionada.id) }
            .collectAsState(initial = emptyList())
        val remitenteDetalle = usuarios.firstOrNull { it.id == seleccionada.usuarioId }
        val detallesRemitente = listOf(
            "Primer nombre" to remitenteDetalle?.primerNombre.orEmpty(),
            "Segundo nombre" to remitenteDetalle?.segundoNombre.orEmpty(),
            "Primer apellido" to remitenteDetalle?.primerApellido.orEmpty(),
            "Segundo apellido" to remitenteDetalle?.segundoApellido.orEmpty(),
            "Razón social" to remitenteDetalle?.razonSocial.orEmpty(),
            "Correo electrónico" to remitenteDetalle?.email.orEmpty(),
            "Teléfono" to remitenteDetalle?.telefono.orEmpty(),
            "Código postal" to "",
            "Región" to remitenteDetalle?.region.orEmpty(),
            "Comuna" to remitenteDetalle?.comuna.orEmpty(),
            "Recibir información y novedades" to "",
            "Tipo de usuario" to when (remitenteDetalle?.tipoCuenta) {
                "PERSONA" -> "Persona natural"
                "EMPRESA" -> "Empresa"
                "ADMIN" -> "Administrador del Sistema"
                "CHEF_INTERNO" -> "Chef asesor"
                "MARKETING" -> "Marketing"
                else -> ""
            }
        ).joinToString("\n") { (campo, valor) -> "$campo: $valor" }
        ConversacionConsulta(
            consulta = seleccionada,
            detalleAdministrativo = detallesRemitente,
            mensajes = mensajes,
            nombresAutores = usuarios.associate {
                it.id to if (it.tipoCuenta == "ADMIN") "${it.nombre} - Administrador del Sistema" else it.nombre
            },
            administrador = true,
            mostrarVolver = false,
            procesandoEnvio = operaciones.contains(TipoOperacionGestion.RESPONDER),
            procesandoCierre = operaciones.contains(TipoOperacionGestion.CERRAR),
            esperarConfirmacion = true,
            enviosConfirmados = enviosConfirmados,
            errorOperacion = errorOperacion.ifBlank { mensajeContacto },
            onVolver = { seleccionadaId = null },
            onEnviar = { texto ->
                val adminId = usuarioActual?.id
                if (adminId != null && adminId > 0 && EstadoOperacionesGestion.operaciones.value.isEmpty()) {
                    errorOperacion = ""
                    viewModel.limpiarMensaje()
                    scope.lanzarOperacionGestion(
                        TipoOperacionGestion.RESPONDER,
                        alError = { fallo -> errorOperacion = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(fallo, "No se pudo enviar la respuesta.") }
                    ) {
                        if (viewModel.guardarSeguimiento(seleccionada.id, adminId, texto, true)) {
                            enviosConfirmados++
                            try {
                                GestionRepository(base, contexto).notificar(
                                seleccionada.usuarioId,
                                "Respuesta a tu consulta",
                                "${seleccionada.asunto}: $texto",
                                TipoNotificacion.RESPUESTA,
                                cl.duoc.mastermartini.ui.navigation.Screen.Contacto.crearRuta(seleccionada.id)
                                )
                            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                throw cancelacion
                            } catch (fallo: Exception) {
                                errorOperacion = "La respuesta se guardó, pero no se pudo enviar la notificación."
                            }
                        } else {
                            errorOperacion = viewModel.mensaje.value.ifBlank {
                                "La consulta ya no está disponible para responder. Actualiza el listado y comprueba su estado."
                            }
                        }
                    }
                }
            },
            onCerrar = {
                confirmacionCerrar?.solicitar("cerrar-consulta:${seleccionada.id}", seleccionada.asunto) {
                errorOperacion = ""
                scope.lanzarOperacionGestion(
                    TipoOperacionGestion.CERRAR,
                    alError = { fallo -> errorOperacion = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(fallo, "No se pudo cerrar la consulta.") }
                ) {
                    viewModel.cerrar(seleccionada.id)
                    try {
                        GestionRepository(base, contexto).notificar(
                        seleccionada.usuarioId,
                        "Consulta cerrada",
                        "La consulta «${seleccionada.asunto}» se ha cerrado. Puedes consultar el historial.",
                        TipoNotificacion.RESPUESTA,
                        cl.duoc.mastermartini.ui.navigation.Screen.Contacto.crearRuta(seleccionada.id)
                        )
                        scope.launch { confirmacionCerrar?.mostrarAviso("Consulta cerrada correctamente") }
                    } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                        throw cancelacion
                    } catch (fallo: Exception) {
                        scope.launch { confirmacionCerrar?.mostrarAviso("Consulta cerrada. No se pudo enviar la notificación.") }
                    }
                }
                }
            }
        )
        return
    }

    TituloGestion("Consultas de clientes")
    Text("Revisa los mensajes recibidos, responde solicitudes y cierra las conversaciones atendidas.",
        color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
    BusquedaGestion(busqueda, { busqueda = it }, "consultas, clientes o correos")
    val invitadasFiltradas = invitadas.filter { consulta ->
        val contacto = contactos.firstOrNull { it.id == consulta.contactoId }
        val respuesta = respuestasInvitados.lastOrNull { it.consultaId == consulta.id }
        listOf(consulta.asunto, consulta.mensaje, consulta.estado,
            contacto?.nombreCompleto.orEmpty(), contacto?.correo.orEmpty(),
            respuesta?.texto.orEmpty()).any { it.contains(busqueda.trim(), ignoreCase = true) }
    }
    val filtradas = consultas.filter { consulta ->
        val remitente = usuarios.firstOrNull { it.id == consulta.usuarioId }
        val ultimo = ultimosMensajes.firstOrNull { it.consultaId == consulta.id }
        listOf(
            consulta.asunto, consulta.mensaje, consulta.estado,
            remitente?.nombre.orEmpty(), remitente?.email.orEmpty(),
            ultimo?.texto.orEmpty()
        ).any { it.contains(busqueda.trim(), ignoreCase = true) }
    }
    val resultados = (
        filtradas.map { consulta ->
            val mensaje = ultimosMensajes.firstOrNull { it.consultaId == consulta.id }
            ConsultaListado(mensaje?.fecha ?: consulta.fecha, registrada = consulta)
        } + invitadasFiltradas.map { consulta ->
            val respuesta = respuestasInvitados.lastOrNull { it.consultaId == consulta.id }
            ConsultaListado(respuesta?.fecha ?: consulta.fecha, invitada = consulta)
        }
    ).sortedByDescending { it.fecha }

    if (resultados.isEmpty()) {
        Text(if (busqueda.isBlank()) "Todavía no hay consultas." else
            "No se encontraron consultas para la búsqueda.", color = TextoSecundario)
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            resultados.forEach { registro ->
                val consultaInvitada = registro.invitada
                if (consultaInvitada != null) {
                    val contacto = contactos.firstOrNull { it.id == consultaInvitada.contactoId }
                    val respuesta = respuestasInvitados.lastOrNull { it.consultaId == consultaInvitada.id }
                    val autorRespuesta = usuarios.firstOrNull { it.id == respuesta?.administradorId }
                    PanelGestion {
                        EncabezadoRegistroGestion(
                            title = consultaInvitada.asunto,
                            category = consultaInvitada.estado,
                            showDetails = true,
                            details = contacto?.nombreCompleto ?: "Invitado",
                            extraDetail = "INVITADO",
                            extraDetailColor = TextoSecundario,
                            reserveTwoTitleLines = true,
                            inquiryHeader = true,
                            detailsSpacing = 0.dp
                        )
                        Text(respuesta?.texto ?: consultaInvitada.mensaje, minLines = 2,
                            maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            Text(autorRespuesta?.nombre ?: contacto?.nombreCompleto.orEmpty(),
                                color = TextoSecundario, maxLines = 1, softWrap = false,
                                overflow = TextOverflow.Ellipsis)
                            Text(if (autorRespuesta != null) "Administrador del Sistema" else contacto?.correo.orEmpty(),
                                color = TextoSecundario, maxLines = 1, softWrap = false,
                                overflow = TextOverflow.Ellipsis)
                            Text(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL"))
                                .format(Date(respuesta?.fecha ?: consultaInvitada.fecha)),
                                color = TextoSecundario, maxLines = 1, softWrap = false,
                                overflow = TextOverflow.Ellipsis)
                        }
                        Button(onClick = { invitadaSeleccionadaId = consultaInvitada.id },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VerdePino),
                            shape = RoundedCornerShape(13.dp)) {
                            Text("Ver detalle y responder", color = androidx.compose.ui.graphics.Color.White)
                        }
                    }
                }
                val consulta = registro.registrada
                if (consulta != null) {
                    val ultimo = ultimosMensajes.firstOrNull { it.consultaId == consulta.id }
                    val remitente = usuarios.firstOrNull { it.id == consulta.usuarioId }
                    val fechaUltima = ultimo?.fecha ?: consulta.fecha
                    val autorUltimo = usuarios.firstOrNull { it.id == (ultimo?.autorUsuarioId ?: consulta.usuarioId) }
                    val rolRemitente = when (remitente?.tipoCuenta) {
                        "PERSONA" -> "PERSONA NATURAL"
                        "EMPRESA" -> "EMPRESA"
                        "ADMIN" -> "ADMINISTRADOR DEL SISTEMA"
                        "MARKETING" -> "MARKETING"
                        "CHEF_INTERNO" -> "CHEF ASESOR"
                        else -> "CLIENTE"
                    }
                    PanelGestion {
                        EncabezadoRegistroGestion(
                            title = consulta.asunto,
                            category = consulta.estado,
                            showDetails = true,
                            details = remitente?.nombre ?: "Cliente",
                            extraDetail = rolRemitente,
                            extraDetailColor = TextoSecundario,
                            reserveTwoTitleLines = true,
                            inquiryHeader = true,
                            detailsSpacing = 0.dp
                        )
                        Text((ultimo?.texto ?: consulta.respuesta.ifBlank { consulta.mensaje })
                            .substringBefore("\n\nActividad:").replace('\n', ' '),
                            minLines = 2, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            Text(autorUltimo?.nombre ?: remitente?.nombre ?: "Equipo Master Martini",
                                color = TextoSecundario, maxLines = 1, softWrap = false,
                                overflow = TextOverflow.Ellipsis)
                            Text(if (autorUltimo?.tipoCuenta == "ADMIN") "Administrador del Sistema"
                                else autorUltimo?.email ?: remitente?.email.orEmpty(),
                                color = TextoSecundario, maxLines = 1, softWrap = false,
                                overflow = TextOverflow.Ellipsis)
                            Text(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL"))
                                .format(Date(fechaUltima)), color = TextoSecundario,
                                maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
                        }
                        Button(onClick = { seleccionadaId = consulta.id },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VerdePino),
                            shape = RoundedCornerShape(13.dp)) {
                            Text("Ver detalle y responder", color = androidx.compose.ui.graphics.Color.White)
                        }
                    }
                }
            }
        }
    }
}
