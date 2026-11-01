package cl.duoc.mastermartini.presentation.contacto

import androidx.compose.foundation.layout.offset
import android.util.Patterns
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import cl.duoc.mastermartini.ui.design.atoms.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextOverflow
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.ui.components.RespuestaHapticaLocal
import cl.duoc.mastermartini.ui.components.SelectorLista
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.components.alinearTextoConCasilla
import cl.duoc.mastermartini.ui.components.campoCumpleFormato
import cl.duoc.mastermartini.ui.design.atoms.BotonAccion
import cl.duoc.mastermartini.ui.theme.RojoEliminar
import cl.duoc.mastermartini.ui.design.atoms.Checkbox
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CheapPineSans
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@Composable
fun ContactoScreen(onVolver: () -> Unit, consultaInicialId: Int? = null, recuperarClave: Boolean = false) {
    val context = LocalContext.current
    val viewModel: ContactoViewModel = viewModel(factory = ContactoViewModelFactory(context.applicationContext))
    LaunchedEffect(Unit) { viewModel.limpiarMensaje() }
    val contenidoViewModel: cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel = viewModel(
        factory = cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory(context.applicationContext)
    )
    val usuarioActual by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuario = if (recuperarClave) null else usuarioActual
    val historial by remember(usuario?.id) { viewModel.historial(usuario?.id ?: 0) }
        .collectAsState(initial = emptyList())
    val mensajeResultado by viewModel.mensaje.collectAsState()
    val codigoGenerado by viewModel.codigo.collectAsState()
    val seguimiento by viewModel.seguimiento.collectAsState()
    val errorSeguimiento by viewModel.errorSeguimiento.collectAsState()
    val errorCodigo by viewModel.errorCodigo.collectAsState()
    val procesando by viewModel.procesando.collectAsState()
    val consultando by viewModel.consultando.collectAsState()
    var codigoConsulta by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf("") }
    val ultimosMensajes by remember(viewModel) { viewModel.ultimosMensajes() }.collectAsState(initial = emptyList())
    val consultaDatabase = remember(context) { cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion.obtener(context.applicationContext) }
    val usuariosContacto by remember(consultaDatabase) { consultaDatabase.usuarioDao().obtenerTodos() }.collectAsState(initial = emptyList())
    val alcanceContacto = rememberCoroutineScope()
    var detalleInvitado by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    var consultaDetalleId by remember(consultaInicialId) { mutableStateOf(consultaInicialId) }
    var enviandoSeguimiento by remember { mutableStateOf(false) }
    var enviosConfirmados by remember { mutableStateOf(0) }
    var ocultandoId by remember { mutableStateOf<Int?>(null) }
    var ocultandoTodo by remember { mutableStateOf(false) }
    var errorOperacion by remember { mutableStateOf("") }
    val haptica = LocalHapticFeedback.current
    val vibracion = RespuestaHapticaLocal.current

    var actividad by remember { mutableStateOf("") }
    var solicitud by remember { mutableStateOf(if (recuperarClave) "Recuperación de contraseña" else "") }
    var nombre by remember { mutableStateOf("") }
    var segundoNombre by remember { mutableStateOf("") }
    var primerApellido by remember { mutableStateOf("") }
    var segundoApellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var razonSocial by remember { mutableStateOf("") }
    var codigoPostal by remember { mutableStateOf("") }
    var region by remember { mutableStateOf("") }
    var contenido by remember { mutableStateOf("") }
    var privacidad by remember { mutableStateOf(false) }
    var comunicaciones by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }
    var intentoEnvio by remember { mutableStateOf(false) }

    val validacion = when {
        actividad.isBlank() || solicitud.isBlank() -> "Selecciona tu actividad y el tipo de consulta."
        !campoCumpleFormato(nombre, "Primer nombre *") || !campoCumpleFormato(primerApellido, "Primer apellido *") -> "Completa tu primer nombre y primer apellido."
        segundoNombre.isNotBlank() && !campoCumpleFormato(segundoNombre, "Segundo nombre (Opcional)") -> "Revisa tu segundo nombre."
        segundoApellido.isNotBlank() && !campoCumpleFormato(segundoApellido, "Segundo apellido (Opcional)") -> "Revisa tu segundo apellido."
        !Patterns.EMAIL_ADDRESS.matcher(correo.trim()).matches() -> "Ingresa un correo electrónico válido."
        !campoCumpleFormato(telefono, "Teléfono") -> "Revisa el teléfono ingresado."
        razonSocial.isNotBlank() && !campoCumpleFormato(razonSocial, "Razón social") -> "Revisa la razón social ingresada."
        codigoPostal.isNotBlank() && !campoCumpleFormato(codigoPostal, "Código postal") -> "Revisa el código postal."
        contenido.trim().length < 10 -> "El mensaje debe tener al menos 10 caracteres."
        !privacidad -> "Autoriza el uso de tus datos para gestionar la consulta."
        else -> ""
    }

    LaunchedEffect(usuario?.id) {
        if (usuario != null) {
            nombre = usuario?.primerNombre?.ifBlank { usuario?.nombre.orEmpty().substringBefore(" ") }.orEmpty()
            segundoNombre = usuario?.segundoNombre.orEmpty()
            primerApellido = usuario?.primerApellido.orEmpty()
            segundoApellido = usuario?.segundoApellido.orEmpty()
            correo = usuario?.email.orEmpty()
            telefono = usuario?.telefono.orEmpty()
            razonSocial = usuario?.razonSocial.orEmpty()
            region = usuario?.region.orEmpty()
        }
    }

    LaunchedEffect(mensajeResultado) {
        if (vibracion && mensajeResultado.isNotBlank()) {
            haptica.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val resultadoInvitado = seguimiento
    if (usuario == null && detalleInvitado && resultadoInvitado != null) {
        androidx.activity.compose.BackHandler { detalleInvitado = false }
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).imePadding().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            cl.duoc.mastermartini.ui.components.DetalleSeguimientoInvitado(resultadoInvitado) {
                detalleInvitado = false
            }
        }
        return
    }

    val consultaDetalle = historial.firstOrNull { it.id == consultaDetalleId }
    val propietario = usuario
    if (consultaDetalle != null && propietario != null) {
        val mensajes by remember(consultaDetalle.id) { viewModel.mensajes(consultaDetalle.id) }
            .collectAsState(initial = emptyList())
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).imePadding().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            cl.duoc.mastermartini.ui.components.ConversacionConsulta(
                consulta = consultaDetalle,
                mensajes = mensajes,
                nombresAutores = usuariosContacto.associate {
                    it.id to if (it.tipoCuenta == "ADMIN") "${it.nombre} - Administrador del Sistema" else it.nombre
                },
                administrador = false,
                onVolver = { consultaDetalleId = null },
                procesandoEnvio = enviandoSeguimiento,
                procesandoOcultar = ocultandoId == consultaDetalle.id,
                esperarConfirmacion = true,
                enviosConfirmados = enviosConfirmados,
                errorOperacion = errorOperacion,
                onEnviar = { texto ->
                    if (!enviandoSeguimiento) {
                        enviandoSeguimiento = true
                        errorOperacion = ""
                        alcanceContacto.launch {
                            try {
                                if (viewModel.guardarSeguimiento(consultaDetalle.id, propietario.id, texto, false)) {
                                    enviosConfirmados += 1
                                    val gestion = cl.duoc.mastermartini.data.repository.GestionRepository(consultaDatabase, context.applicationContext)
                                    usuariosContacto.filter { it.tipoCuenta == "ADMIN" }.forEach { administrador ->
                                        gestion.notificar(administrador.id, "Nuevo seguimiento de consulta", "${propietario.nombre}: ${consultaDetalle.asunto}", cl.duoc.mastermartini.data.notification.TipoNotificacion.RESPUESTA, "gestion?seccion=Consultas")
                                    }
                                } else {
                                    errorOperacion = viewModel.mensaje.value.ifBlank { "La consulta no admite más mensajes." }
                                }
                            } finally {
                                enviandoSeguimiento = false
                            }
                        }
                    }
                },
                onOcultar = {
                    if (ocultandoId == null) {
                        ocultandoId = consultaDetalle.id
                        errorOperacion = ""
                        alcanceContacto.launch {
                            try {
                                viewModel.ocultarDelHistorial(consultaDetalle.id, propietario.id)
                                consultaDetalleId = null
                            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                throw cancelacion
                            } catch (error: Exception) {
                                errorOperacion = "No se pudo quitar la consulta de tu historial."
                            } finally {
                                ocultandoId = null
                            }
                        }
                    }
                }
            )
        }
        return
    }

    val usuarioHistorialId = usuario?.id ?: 0
    LazyColumn(
        modifier = Modifier.fillMaxSize().imePadding(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
    ) {
        item {
            Row(verticalAlignment = Alignment.Top) {
                IconButton(onClick = onVolver, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = VerdePino)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("SOLICITUD DE INFORMACIÓN", color = VerdePino, fontFamily = CheapPineSans,
                        style = androidx.compose.material3.MaterialTheme.typography.displaySmall)
                    Text("Contacta a Master Martini Chile", color = TextoSecundario)
                }
            }
            if (recuperarClave) {
                Text(
                    "Solicita ayuda al administrador. No incluyas contraseñas. La identidad se verificará antes de restablecer la clave.",
                    color = TextoSecundario,
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 4.dp)
                )
            }
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(1.dp, BordeLino),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
            ) {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth().padding(14.dp)) {
                    val dosColumnas = maxWidth >= 660.dp &&
                        androidx.compose.ui.platform.LocalDensity.current.fontScale < 1.20f
                    val anchoCampo = if (dosColumnas) 0.48f else 1f
                    Column(verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
                        ) {
                            Box(modifier = Modifier.fillMaxWidth(anchoCampo)) {
                                SelectorContacto(
                                    "Tipo de actividad *", actividad,
                                    listOf("Panadería", "Pastelería", "Chocolatería", "Heladería", "Restauración", "Emprendimiento"),
                                    intentoEnvio, habilitado = !procesando
                                ) { actividad = it }
                            }
                            Box(modifier = Modifier.fillMaxWidth(anchoCampo)) {
                                if (recuperarClave) {
                                    Text("Tipo de solicitud: Recuperación de contraseña", color = VerdePino)
                                } else {
                                SelectorContacto(
                                    "Tipo de solicitud *", solicitud,
                                    listOf("Información de productos", "Cursos y capacitaciones", "Recetas", "Distribución", "Otra consulta"),
                                    intentoEnvio, habilitado = !procesando
                                ) { solicitud = it }
                                }
                            }
                            CampoContacto("Primer nombre *", nombre, { nombre = it.take(40); error = "" }, Icons.Default.Person, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Segundo nombre (Opcional)", segundoNombre, { segundoNombre = it.take(40); error = "" }, Icons.Default.Person, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Primer apellido *", primerApellido, { primerApellido = it.take(40); error = "" }, Icons.Default.Person, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Segundo apellido (Opcional)", segundoApellido, { segundoApellido = it.take(40); error = "" }, Icons.Default.Person, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Correo electrónico *", correo, { correo = it.take(100) ; error = "" }, Icons.Default.Email, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Teléfono *", telefono, { telefono = it.filter { caracter -> caracter.isDigit() || caracter == '+' }.take(12); error = "" }, Icons.Default.Phone, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Razón social (Opcional)", razonSocial, { razonSocial = it.take(80) ; error = "" }, Icons.Default.Business, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            CampoContacto("Código postal (Opcional)", codigoPostal, { codigoPostal = it.filter { caracter -> caracter.isDigit() }.take(7); error = "" }, Icons.Default.Place, anchoCampo, mostrarValidacion = intentoEnvio, habilitado = !procesando)
                            Box(modifier = Modifier.fillMaxWidth(anchoCampo)) {
                                SelectorContacto("Región (Opcional)", region, cl.duoc.mastermartini.domain.model.UbicacionesLocales.regiones, false, habilitado = !procesando) { region = it }
                            }
                        }
                        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Mensaje *")
                        OutlinedTextField(
                            enabled = !procesando,
                            value = contenido,
                            onValueChange = { contenido = it.take(400); error = "" },
                            placeholder = { Text("Escribe tu consulta") },
                            supportingText = if (intentoEnvio && contenido.trim().length < 10) {
                                { Text("El mensaje debe tener al menos 10 caracteres.", color = ErrorRojo, fontWeight = FontWeight.Bold) }
                            } else if (contenido.isNotBlank()) {
                                { Text("${contenido.length} de 400 caracteres") }
                            } else null,
                            isError = intentoEnvio && contenido.trim().length < 10,
                            minLines = 4,
                            modifier = Modifier.fillMaxWidth()
                        )
                        ConsentimientoContacto(
                            privacidad, { privacidad = it },
                            "Autorizo el uso de mis datos para gestionar esta consulta. *",
                            if (intentoEnvio && !privacidad) "Debes autorizar el tratamiento de datos." else null,
                            habilitado = !procesando
                        )
                        ConsentimientoContacto(
                            comunicaciones, { comunicaciones = it },
                            "Deseo recibir información sobre productos, recetas, cursos y novedades. (Opcional)",
                            habilitado = !procesando
                        )
                        if (codigoGenerado.isNotBlank()) {
                            Text("Código de consulta", color = VerdePino, fontWeight = FontWeight.Bold)
                            androidx.compose.foundation.text.selection.SelectionContainer {
                                Text(codigoGenerado, color = VerdePino)
                            }
                            Text("Guarda este código para consultar el estado y las respuestas de tu solicitud.", color = TextoSecundario)
                        }
                        if (intentoEnvio && validacion.isNotBlank()) {
                            cl.duoc.mastermartini.ui.components.MensajeFormulario(
                                cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES,
                                correcto = false
                            )
                        }
                        AnimatedVisibility(mensajeResultado.isNotBlank()) {
                            cl.duoc.mastermartini.ui.components.MensajeFormulario(mensajeResultado, correcto = cl.duoc.mastermartini.ui.components.esMensajeCorrecto(mensajeResultado))
                        }
                        BotonAccion("Enviar consulta", procesando = procesando && !consultando, habilitado = !procesando, onClick = {
                            if (procesando) return@BotonAccion
                            viewModel.limpiarMensaje()
                            intentoEnvio = true
                            error = validacion
                            if (error.isNotBlank()) {
                                if (vibracion) haptica.performHapticFeedback(HapticFeedbackType.LongPress)
                            } else {
                                val completarEnvio = {
                                    contenido = ""
                                    intentoEnvio = false
                                    if (vibracion) haptica.performHapticFeedback(HapticFeedbackType.LongPress)
                                }
                                val cuenta = usuario
                                if (cuenta != null) {
                                    viewModel.enviar(cuenta.id, solicitud, contenido.trim(), actividad, completarEnvio)
                                } else {
                                    viewModel.enviarInvitado(
                                        ContactoInvitadoEntity(
                                            primerNombre = nombre.trim(), segundoNombre = segundoNombre.trim(),
                                            primerApellido = primerApellido.trim(), segundoApellido = segundoApellido.trim(),
                                            correo = correo.trim(), telefono = telefono.trim(),
                                            razonSocial = razonSocial.trim(), codigoPostal = codigoPostal.trim(),
                                            region = region, comunicaciones = comunicaciones
                                        ), solicitud, actividad, contenido.trim(), completarEnvio
                                    )
                                }
                            }
                        })
                    }
                }
            }
        }
        if (usuario == null) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    border = BorderStroke(1.dp, BordeLino),
                    colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Consultar solicitud", color = VerdePino, fontWeight = FontWeight.Bold)
                        Text("Ingresa tu código para revisar el estado y las respuestas de tu consulta.", color = TextoSecundario)
                        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            OutlinedTextField(
                                value = codigoConsulta,
                                onValueChange = {
                                    codigoConsulta = it.uppercase().take(24)
                                    viewModel.limpiarSeguimiento()
                                },
                                label = { Text("Código de consulta *") },
                                placeholder = { Text("Ingresa tu código") },
                                isError = errorCodigo.isNotBlank(),
                                trailingIcon = {
                                    if (errorCodigo.isNotBlank()) {
                                        Icon(Icons.Default.ErrorOutline, contentDescription = "Código inválido", tint = ErrorRojo)
                                    } else if (codigoConsulta.matches(Regex("[A-F0-9]{24}"))) {
                                        Icon(Icons.Default.CheckCircleOutline, contentDescription = "Formato válido", tint = VerdePino)
                                    }
                                },
                                colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                                    error = errorCodigo.isNotBlank(),
                                    valido = errorCodigo.isBlank() && codigoConsulta.matches(Regex("[A-F0-9]{24}"))
                                ),
                                minLines = 1,
                                maxLines = 3,
                                modifier = Modifier.fillMaxWidth(),
                                enabled = !procesando
                            )
                            if (errorCodigo.isNotBlank()) {
                                cl.duoc.mastermartini.ui.components.TextoErrorCampo(errorCodigo)
                            }
                        }
                        if (errorCodigo.isNotBlank() && !codigoConsulta.trim().matches(Regex("[A-F0-9]{24}"))) {
                            cl.duoc.mastermartini.ui.components.MensajeFormulario(
                                cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES,
                                correcto = false
                            )
                        }
                        if (errorSeguimiento.isNotBlank()) {
                            cl.duoc.mastermartini.ui.components.MensajeFormulario(errorSeguimiento, correcto = false)
                        }
                        BotonAccion("Consultar código", procesando = consultando, habilitado = !procesando, onClick = { viewModel.consultarCodigo(codigoConsulta) })
                        if (resultadoInvitado != null) {
                            androidx.compose.material3.HorizontalDivider(color = BordeLino)
                            val ultimaRespuesta = resultadoInvitado.respuestas.lastOrNull()
                            val texto = ultimaRespuesta?.texto ?: resultadoInvitado.respuesta.orEmpty().ifBlank { resultadoInvitado.mensaje }
                            val autor = ultimaRespuesta?.nombreAutor ?: if (!resultadoInvitado.respuesta.isNullOrBlank()) {
                                "Administrador (nombre no registrado)"
                            } else {
                                resultadoInvitado.nombreCompleto
                            }
                            val dato = if (ultimaRespuesta != null || !resultadoInvitado.respuesta.isNullOrBlank()) {
                                "Administrador del Sistema"
                            } else {
                                resultadoInvitado.correo.orEmpty()
                            }
                            val fecha = ultimaRespuesta?.fecha ?: resultadoInvitado.fecha
                            Text(resultadoInvitado.asunto, color = VerdePino, fontWeight = FontWeight.Bold,
                                maxLines = 2, lineHeight = EspaciadoLineasTexto.linea20,
                                overflow = TextOverflow.Ellipsis)
                            Text(texto.substringBefore("\n\nActividad:").replace('\n', ' '),
                                minLines = 2, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                                Text(autor, color = TextoSecundario, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                Text(dato, color = TextoSecundario)
                                Text(fecha?.let { SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL")).format(Date(it)) }
                                    ?: "Fecha no registrada", color = TextoSecundario)
                            }
                            Text("Estado: ${resultadoInvitado.estado}", color = TextoSecundario)
                            BotonAccion("Ver detalle y seguimiento", habilitado = !procesando, onClick = { detalleInvitado = true })
                        }
                    }
                }
            }
        }
        if (usuario != null) {
        item {
            Text("Historial de consultas", color = VerdePino,
                style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
        }
        if (historial.isEmpty()) {
            item { Text("Todavía no tienes consultas guardadas.", color = TextoSecundario) }
        } else {
            items(historial, key = { it.id }) { registro ->
                val ultimo = ultimosMensajes.firstOrNull { it.consultaId == registro.id }
                val ultimoTexto = ultimo?.texto ?: registro.respuesta.ifBlank { registro.mensaje }
                val ultimaFecha = ultimo?.fecha ?: registro.fecha
                val autorRegistro = usuariosContacto.firstOrNull { it.id == (ultimo?.autorUsuarioId ?: registro.usuarioId) }
                val autorUltimo = if (ultimo == null && registro.respuesta.isNotBlank()) {
                    "Equipo Master Martini"
                } else {
                    autorRegistro?.nombre ?: "Equipo Master Martini"
                }
                val datoUltimo = if (ultimo == null && registro.respuesta.isNotBlank()) {
                    "Administrador del Sistema"
                } else if (autorRegistro?.tipoCuenta == "ADMIN") {
                    "Administrador del Sistema"
                } else {
                    autorRegistro?.email.orEmpty()
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { consultaDetalleId = registro.id },
                    colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                    border = BorderStroke(1.dp, BordeLino)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(registro.asunto, color = VerdePino, fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f), maxLines = 2,
                                lineHeight = EspaciadoLineasTexto.linea20, overflow = TextOverflow.Ellipsis)
                            if (usuarioHistorialId > 0) {
                                IconButton(
                                    enabled = ocultandoId == null && !ocultandoTodo,
                                    onClick = {
                                        ocultandoId = registro.id
                                        errorOperacion = ""
                                        alcanceContacto.launch {
                                            try {
                                                viewModel.ocultarDelHistorial(registro.id, usuarioHistorialId)
                                            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                                throw cancelacion
                                            } catch (error: Exception) {
                                                errorOperacion = "No se pudo quitar la consulta de tu historial."
                                            } finally {
                                                ocultandoId = null
                                            }
                                        }
                                    },
                                    modifier = Modifier.size(36.dp).offset(y = (-7).dp)
                                ) {
                                    if (ocultandoId == registro.id) {
                                        androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(20.dp), color = RojoEliminar, strokeWidth = 2.dp)
                                    } else {
                                        Icon(Icons.Default.DeleteOutline,
                                            contentDescription = "Quitar de mi historial: ${registro.asunto}",
                                            tint = RojoEliminar, modifier = Modifier.size(22.dp))
                                    }
                                }
                            }
                        }
                        Text(ultimoTexto.substringBefore("\n\nActividad:").replace('\n', ' '),
                            minLines = 2, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                            Text(autorUltimo, color = TextoSecundario,
                                maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
                            Text(datoUltimo, color = TextoSecundario,
                                maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
                            Text(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.forLanguageTag("es-CL"))
                                .format(Date(ultimaFecha)), color = TextoSecundario,
                                maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
                        }
                        Text("Estado: ${registro.estado}", color = TextoSecundario)
                        cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                            "Ver detalle y seguimiento", onClick = { consultaDetalleId = registro.id }
                        )

                    }
                }
            }
            if (usuarioHistorialId > 0) {
                item {
                    if (errorOperacion.isNotBlank()) {
                        cl.duoc.mastermartini.ui.components.MensajeFormulario(errorOperacion, correcto = false)
                    }
                    Button(
                        enabled = !ocultandoTodo && ocultandoId == null,
                        onClick = {
                            ocultandoTodo = true
                            errorOperacion = ""
                            alcanceContacto.launch {
                                try {
                                    viewModel.ocultarTodoHistorial(usuarioHistorialId)
                                } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                                    throw cancelacion
                                } catch (error: Exception) {
                                    errorOperacion = "No se pudo quitar todo el historial."
                                } finally {
                                    ocultandoTodo = false
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = RojoEliminar),
                        shape = RoundedCornerShape(13.dp)
                    ) {
                        cl.duoc.mastermartini.ui.components.TextoBotonOperacion("Eliminar todo mi historial", ocultandoTodo)
                    }
                }
            }
        }
        }
    }
}

@Composable
private fun CampoContacto(
    pista: String,
    valor: String,
    alCambiar: (String) -> Unit,
    icono: ImageVector?,
    ancho: Float,
    mostrarValidacion: Boolean = false,
    habilitado: Boolean = true
) {
    val esObligatorio = pista.endsWith(" *")
    val completo = campoCumpleFormato(valor, pista)
    val invalido = mostrarValidacion && !completo && (esObligatorio || valor.isNotBlank())
    Column(modifier = Modifier.fillMaxWidth(ancho), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario(pista)
        OutlinedTextField(
            enabled = habilitado,
            value = valor,
            onValueChange = alCambiar,
            placeholder = { Text(cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario(pista)) },
            leadingIcon = if (icono != null) {
                { Icon(icono, contentDescription = null, tint = if (invalido) ErrorRojo else VerdePino) }
            } else null,
            trailingIcon = {
                if (invalido) {
                    Icon(Icons.Default.ErrorOutline, contentDescription = "Campo obligatorio o inválido", tint = ErrorRojo)
                } else if (completo) {
                    Icon(Icons.Default.CheckCircleOutline, contentDescription = "Campo válido", tint = VerdePino)
                }
            },
            isError = invalido,
            supportingText = if (invalido) {
                { Text(
                    when {
                        valor.isBlank() && pista.contains("nombre", ignoreCase = true) -> "Ingresa tu nombre."
                        valor.isBlank() && pista.contains("apellido", ignoreCase = true) -> "Ingresa tu primer apellido."
                        valor.isBlank() && pista.contains("correo", ignoreCase = true) -> "Ingresa tu correo electrónico."
                        valor.isBlank() && pista.contains("teléfono", ignoreCase = true) -> "Ingresa un teléfono de contacto."
                        valor.isBlank() -> "Completa ${pista.removeSuffix(" *").lowercase()} para continuar."
                        pista.contains("nombre", ignoreCase = true) -> "El nombre debe tener al menos dos caracteres."
                        pista.contains("apellido", ignoreCase = true) -> "Ingresa un apellido válido."
                        pista.contains("correo", ignoreCase = true) -> "Ingresa un correo electrónico válido."
                        pista.contains("teléfono", ignoreCase = true) -> "Ingresa un teléfono chileno válido."
                        else -> "Comprueba el valor ingresado en ${pista.removeSuffix(" *").lowercase()}."
                    },
                    color = ErrorRojo,
                    fontWeight = FontWeight.Bold
                ) }
            } else null,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                error = invalido,
                valido = completo
            )
        )
    }
}

@Composable
private fun SelectorContacto(
    pista: String,
    valor: String,
    opciones: List<String>,
    mostrarValidacion: Boolean = false,
    habilitado: Boolean = true,
    alSeleccionar: (String) -> Unit
) {
    val invalido = mostrarValidacion && pista.endsWith(" *") && valor.isBlank()
    var mostrarSelector by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario(pista)
        Surface(
            modifier = Modifier.fillMaxWidth().clickable(enabled = habilitado) { mostrarSelector = true },
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
            color = CremaTarjeta,
            border = BorderStroke(
                1.dp,
                if (invalido) ErrorRojo else if (valor.isNotBlank()) VerdePino else BordeLino
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .heightIn(min = Dimensiones.altoSelectorMinimo)
                    .padding(horizontal = 14.dp, vertical = 15.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = if (valor.isBlank()) "Seleccionar ${pista.removeSuffix(" *").lowercase()}" else valor,
                    modifier = Modifier.weight(1f),
                    color = TextoPrincipal
                )
                if (valor.isNotBlank()) {
                    Icon(
                        imageVector = Icons.Default.CheckCircleOutline,
                        contentDescription = "Selección válida",
                        tint = VerdePino,
                        modifier = Modifier.size(20.dp).alinearPrimeraLinea(24.sp, 20.dp)
                    )
                } else if (invalido) {
                    Icon(
                        imageVector = Icons.Default.ErrorOutline,
                        contentDescription = "Selección obligatoria",
                        tint = ErrorRojo,
                        modifier = Modifier.size(20.dp).alinearPrimeraLinea(24.sp, 20.dp)
                    )
                }
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Elegir ${pista.removeSuffix(" *")}",
                    tint = VerdePino,
                    modifier = Modifier.size(22.dp).alinearPrimeraLinea(24.sp, 22.dp)
                )
            }
        }
        if (invalido) {
            cl.duoc.mastermartini.ui.components.TextoErrorCampo(
                "Selecciona ${pista.removeSuffix(" *").lowercase()}."
            )
        }
    }

    if (mostrarSelector) {
        SelectorLista(
            titulo = pista.removeSuffix(" *"),
            opciones = opciones,
            onSeleccionar = {
                alSeleccionar(it)
                mostrarSelector = false
            },
            onVolver = { mostrarSelector = false }
        )
    }
}

@Composable
private fun ConsentimientoContacto(
    valor: Boolean,
    alCambiar: (Boolean) -> Unit,
    texto: String,
    error: String? = null,
    habilitado: Boolean = true
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Checkbox(
                checked = valor,
                enabled = habilitado,
                onCheckedChange = alCambiar,
                modifier = Modifier.size(Dimensiones.altoCasillaMinimo)
            )
            Text(
                texto,
                modifier = Modifier.weight(1f)
                    .alinearTextoConCasilla(24.sp, Dimensiones.altoCasillaMinimo)
                    .clickable(enabled = habilitado) { alCambiar(!valor) },
                lineHeight = EspaciadoLineasTexto.linea24
            )
        }
        if (error != null) {
            cl.duoc.mastermartini.ui.components.TextoErrorCampo(error)
        }
    }
}
