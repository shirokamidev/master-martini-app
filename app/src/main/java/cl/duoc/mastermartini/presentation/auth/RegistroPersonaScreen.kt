package cl.duoc.mastermartini.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase
import cl.duoc.mastermartini.ui.components.CampoNombreRegistro
import cl.duoc.mastermartini.ui.components.IconoEstadoCampo
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.RespuestaHapticaLocal
import cl.duoc.mastermartini.ui.components.SelectorUbicacion
import cl.duoc.mastermartini.ui.components.TerminosRegistro
import cl.duoc.mastermartini.ui.components.campoCumpleFormato
import cl.duoc.mastermartini.ui.design.atoms.CampoEntradaTexto
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.OscurecedorVerde
import cl.duoc.mastermartini.ui.theme.OscurecedorVerdeIntenso
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import cl.duoc.mastermartini.ui.utils.ajustarAlTeclado


@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RegistroPersonaScreen(
    viewModel: AutenticacionViewModel,
    onBackClick: () -> Unit,
    onNavigateToEmpresa: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onRegistroSuccess: () -> Unit
) {
    val state by viewModel.registroPersonaState.collectAsState()
    val vibracion = RespuestaHapticaLocal.current
    val haptica = LocalHapticFeedback.current
    LaunchedEffect(state.errorGeneral, state.errorTerminos) {
        if (vibracion && (state.errorGeneral != null || state.errorTerminos != null)) {
            haptica.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current



    val opcionesIntereses = cl.duoc.mastermartini.ui.components.recordarInteresesDisponibles()

    Scaffold(
        containerColor = CremaMarfil,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                windowInsets = WindowInsets(0, 0, 0, 0),
                title = { Text("Crear cuenta", color = VerdePino, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick, enabled = !state.procesando) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = VerdePino
                        )
                    }
                },
                actions = {},
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CremaMarfil)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState)
                .imePadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(165.dp),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioContenido),
                colors = CardDefaults.cardColors(containerColor = VerdePinoOscuro)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    ImagenEnCarga(
                        model = "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&w=1200&q=85",
                        contentDescription = "Mesón de harina y masa",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        OscurecedorVerde,
                                        OscurecedorVerdeIntenso
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp)
                            .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioFiltro))
                            .background(VerdePinoOscuro.copy(alpha = 0.94f))
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                    ) {
                        Text(
                            text = "BIENVENIDO MAESTRO",
                            fontSize = EscalaTexto.pequeno,
                            fontWeight = FontWeight.Bold,
                            color = DoradoCaramelo,
                            letterSpacing = EscalaEspaciadoLetras.valor1_5
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Atelier & Red Profesional Gastronómica",
                            fontSize = EscalaTexto.etiqueta,
                            fontWeight = FontWeight.Bold,
                            maxLines = 3,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Datos personales",
                fontSize = EscalaTexto.tituloPantalla,
                fontWeight = FontWeight.Bold,
                fontFamily = Gotham,
                color = TextoPrincipal,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Únete a la comunidad oficial de maestros y pasteleros de Chile.",
                fontSize = EscalaTexto.secundario,
                color = TextoSecundario,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Card(
                    modifier = Modifier.weight(1f).height(if (androidx.compose.ui.platform.LocalDensity.current.fontScale >= 1.18f) 198.dp else 151.dp),
                    shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                    colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                    border = androidx.compose.foundation.BorderStroke(2.dp, VerdePino)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Persona Natural",
                                tint = VerdePino,
                                modifier = Modifier.size(20.dp)
                            )
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Activo",
                                tint = VerdePino,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Persona Natural",
                            fontWeight = FontWeight.Bold,
                            fontSize = EscalaTexto.secundario,
                            color = VerdePino
                        )
                        Text(
                            text = "Profesional o emprendedor",
                            fontSize = EscalaTexto.pequeno,
                            color = TextoSecundario
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f).height(if (androidx.compose.ui.platform.LocalDensity.current.fontScale >= 1.18f) 198.dp else 151.dp)
                        .clickable(enabled = !state.procesando) { onNavigateToEmpresa() },
                    shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                    colors = CardDefaults.cardColors(containerColor = CremaCampo),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BordeLino)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Business,
                            contentDescription = "Empresa",
                            tint = TextoSecundario,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Empresa / Negocio",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = EscalaTexto.secundario,
                            color = TextoPrincipal
                        )
                        Text(
                            text = "Perfil comercial",
                            fontSize = EscalaTexto.pequeno,
                            color = TextoSecundario
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                border = androidx.compose.foundation.BorderStroke(1.dp, BordeLino)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
                ) {

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Primer nombre *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.nombre,
                        onValueChange = { viewModel.onNombrePersonaChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("Escribe tu primer nombre") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = if (state.errorNombre != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            IconoEstadoCampo(state.nombre, "Primer nombre", error = state.errorNombre != null)
                        },
                        isError = state.errorNombre != null,
                        supportingText = if (state.errorNombre != null) {
                            {
                                Text(state.errorNombre.orEmpty(), color = ErrorRojo, fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                            }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorNombre != null) ErrorRojo else if (campoCumpleFormato(state.nombre, "Primer nombre")) VerdePino else BordeLino
                        )
                    )

                    CampoNombreRegistro(
                        etiqueta = "Segundo nombre (Opcional)",
                        valor = state.segundoNombre,
                        onValorChange = viewModel::onSegundoNombrePersonaChange
                    )

                    CampoNombreRegistro(
                        etiqueta = "Primer apellido *",
                        valor = state.primerApellido,
                        onValorChange = viewModel::onPrimerApellidoPersonaChange,
                        error = state.errorPrimerApellido
                    )

                    CampoNombreRegistro(
                        etiqueta = "Segundo apellido (Opcional)",
                        valor = state.segundoApellido,
                        onValorChange = viewModel::onSegundoApellidoPersonaChange
                    )

                    CampoEntradaTexto(
                        etiqueta = "RUT *",
                        valor = state.rut,
                        onCambiar = viewModel::onRutPersonaChange,
                        maximo = 12,
                        error = state.errorRut,
                        valido = ValidarRutUseCase()(state.rut).esValido,
                        iconoInicio = Icons.Default.Badge
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Correo electrónico *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.correo,
                        onValueChange = { viewModel.onCorreoPersonaChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("nombre.apellido@miempresa.cl") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = if (state.errorCorreo != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            IconoEstadoCampo(state.correo, "Correo electrónico", error = state.errorCorreo != null)
                        },
                        isError = state.errorCorreo != null,
                        supportingText = if (state.errorCorreo != null) {
                            {
                                Text(state.errorCorreo.orEmpty(), color = ErrorRojo, fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                            }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorCorreo != null) ErrorRojo else if (campoCumpleFormato(state.correo, "Correo electrónico")) VerdePino else BordeLino
                        )
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Teléfono de contacto *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.telefono,
                        onValueChange = { viewModel.onTelefonoPersonaChange(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusChanged { focusState ->
                                if (focusState.isFocused && state.telefono.isEmpty()) {
                                    viewModel.onTelefonoPersonaChange("+569")
                                }
                            },
                        label = null,
                        placeholder = { Text("+56912345678") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = null,
                                tint = if (state.errorTelefono != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            IconoEstadoCampo(state.telefono, "Teléfono", error = state.errorTelefono != null)
                        },
                        supportingText = if (state.errorTelefono != null) {
                            {
                                Text(
                                    text = state.errorTelefono.orEmpty(),
                                    color = ErrorRojo,
                                    fontSize = EscalaTexto.detalle,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else null,
                        isError = state.errorTelefono != null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Phone,
                            imeAction = ImeAction.Done
                        ),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorTelefono != null) ErrorRojo else if (campoCumpleFormato(state.telefono, "Teléfono")) VerdePino else BordeLino
                        )
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Contraseña *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.clave,
                        onValueChange = { viewModel.onClavePersonaChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("••••••••") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (state.errorClave != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconoEstadoCampo(state.clave, "Contraseña", error = state.errorClave != null)

                            IconButton(onClick = { viewModel.toggleClavePersonaVisible() }, enabled = !state.procesando) {
                                Icon(
                                    imageVector = if (state.claveVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = if (state.claveVisible) "Ocultar contraseña" else "Mostrar contraseña",
                                    tint = TextoSecundario
                                )
                            }
                        
                            }
                        },
                        isError = state.errorClave != null,
                        supportingText = if (state.errorClave != null) {
                            {
                                Text(state.errorClave.orEmpty(), color = ErrorRojo, fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                            }
                        } else null,
                        singleLine = true,
                        textStyle = TextStyle(fontFamily = Gotham),
                        visualTransformation = if (state.claveVisible) VisualTransformation.None else PasswordVisualTransformation(mask = '•'),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Next
                        ),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorClave != null) ErrorRojo else if (campoCumpleFormato(state.clave, "Contraseña")) VerdePino else BordeLino
                        )
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Confirmar contraseña *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.confirmarClave,
                        onValueChange = { viewModel.onConfirmarClavePersonaChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("••••••••") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (state.errorConfirmarClave != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconoEstadoCampo(state.confirmarClave, "Confirmar contraseña", error = state.errorConfirmarClave != null, valido = state.confirmarClave.isNotBlank() && state.confirmarClave == state.clave && campoCumpleFormato(state.confirmarClave, "Contraseña"))

                            IconButton(onClick = { viewModel.toggleConfirmarClavePersonaVisible() }, enabled = !state.procesando) {
                                Icon(
                                    imageVector = if (state.confirmarClaveVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                    contentDescription = if (state.confirmarClaveVisible) "Ocultar contraseña" else "Mostrar contraseña",
                                    tint = TextoSecundario
                                )
                            }
                        
                            }
                        },
                        isError = state.errorConfirmarClave != null,
                        supportingText = if (state.errorConfirmarClave != null) {
                            {
                                Text(state.errorConfirmarClave.orEmpty(), color = ErrorRojo, fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                            }
                        } else null,
                        singleLine = true,
                        textStyle = TextStyle(fontFamily = Gotham),
                        visualTransformation = if (state.confirmarClaveVisible) VisualTransformation.None else PasswordVisualTransformation(mask = '•'),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Next
                        ),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorConfirmarClave != null) ErrorRojo else if (state.confirmarClave.isNotBlank() && state.confirmarClave == state.clave && campoCumpleFormato(state.confirmarClave, "Contraseña")) VerdePino else BordeLino
                        )
                    )

                    SelectorUbicacion(
                        region = state.region,
                        comuna = state.comuna,
                        onRegionChange = { viewModel.onRegionPersonaChange(it) },
                        onComunaChange = { viewModel.onComunaPersonaChange(it) },
                        errorRegion = state.errorRegion,
                        errorComuna = state.errorComuna
                    )
                    cl.duoc.mastermartini.ui.components.SelectorIntereses(
                        titulo = "¿Qué preparas en tu obrador? (Opcional)",
                        opciones = opcionesIntereses,
                        seleccionados = state.intereses,
                        onSeleccionar = viewModel::toggleInteresPersona
                    )

                    TerminosRegistro(
                        aceptado = state.aceptaTerminos,
                        error = state.errorTerminos,
                        onCambiar = { viewModel.onTerminosPersonaChange(it) }
                    )

                    if (state.errorGeneral != null) {
                        cl.duoc.mastermartini.ui.components.MensajeFormulario(
                            state.errorGeneral.orEmpty(), correcto = false
                        )
                    }

                    cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                        texto = "CREAR MI CUENTA",
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.registrarPersona(onRegistroSuccess)
                        },
                        procesando = state.procesando
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            cl.duoc.mastermartini.ui.components.AccesoAutenticacion(
                descripcion = "¿Ya tienes cuenta?",
                onIniciarSesion = { if (!state.procesando) onNavigateToLogin() }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
