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
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Store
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import cl.duoc.mastermartini.ui.components.IconoEstadoCampo
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.components.RespuestaHapticaLocal
import cl.duoc.mastermartini.ui.components.SelectorUbicacion
import cl.duoc.mastermartini.ui.components.TerminosRegistro
import cl.duoc.mastermartini.ui.components.campoCumpleFormato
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
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.OscurecedorVerde
import cl.duoc.mastermartini.ui.theme.OscurecedorVerdeIntenso
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import cl.duoc.mastermartini.ui.utils.ajustarAlTeclado


@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RegistroEmpresaScreen(
    viewModel: AutenticacionViewModel,
    onBackClick: () -> Unit,
    onNavigateToPersona: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onRegistroSuccess: () -> Unit
) {
    val state by viewModel.registroEmpresaState.collectAsState()
    val vibracion = RespuestaHapticaLocal.current
    val haptica = LocalHapticFeedback.current
    LaunchedEffect(state.errorGeneral, state.errorTerminos) {
        if (vibracion && (state.errorGeneral != null || state.errorTerminos != null)) {
            haptica.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current

    val rubros = listOf(
        "Panadería Artesanal / Industrial",
        "Pastelería Tradicional & Fina",
        "Chocolatería Gourmet",
        "Gelatería & Heladería Artesanal",
        "Horeca / Cafetería"
    )
    var rubroMenuExpanded by remember { mutableStateOf(false) }
    val opcionesIntereses = cl.duoc.mastermartini.ui.components.recordarInteresesDisponibles()

    Scaffold(
        containerColor = CremaMarfil,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                windowInsets = WindowInsets(0, 0, 0, 0),
                title = { Text("Crear cuenta de empresa", color = VerdePino, fontWeight = FontWeight.Bold) },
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
                        model = "https://images.unsplash.com/photo-1556910103-1c02745aae4d?auto=format&fit=crop&w=600&q=80",
                        contentDescription = "Taller e instalaciones mayoristas",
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
                            text = "ATELIER & RED PROFESIONAL GASTRONÓMICA",
                            fontSize = EscalaTexto.pequeno,
                            fontWeight = FontWeight.Bold,
                            color = DoradoCaramelo,
                            letterSpacing = EscalaEspaciadoLetras.valor1_5
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Master Martini Chile - Empresas",
                            fontSize = EscalaTexto.etiqueta,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Datos de la empresa",
                fontSize = EscalaTexto.tituloPantalla,
                fontWeight = FontWeight.Bold,
                fontFamily = Gotham,
                color = TextoPrincipal,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Únete a la red mayorista y obrador oficial de Master Martini en Chile.",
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
                    modifier = Modifier
                        .weight(1f).height(if (androidx.compose.ui.platform.LocalDensity.current.fontScale >= 1.18f) 198.dp else 151.dp)
                        .clickable(enabled = !state.procesando) { onNavigateToPersona() },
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
                            imageVector = Icons.Default.Person,
                            contentDescription = "Persona Natural",
                            tint = TextoSecundario,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Persona Natural",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = EscalaTexto.secundario,
                            color = TextoPrincipal
                        )
                        Text(
                            text = "Profesional o emprendedor",
                            fontSize = EscalaTexto.pequeno,
                            color = TextoSecundario
                        )
                    }
                }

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
                                imageVector = Icons.Default.Business,
                                contentDescription = "Empresa / Negocio",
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
                            text = "Empresa / Negocio",
                            fontWeight = FontWeight.Bold,
                            fontSize = EscalaTexto.secundario,
                            color = VerdePino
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

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Razón social *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.razonSocial,
                        onValueChange = { viewModel.onRazonSocialEmpresaChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("Ej: Panadería San Camilo SpA") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Store,
                                contentDescription = null,
                                tint = if (state.errorRazonSocial != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            IconoEstadoCampo(state.razonSocial, "Razón social", error = state.errorRazonSocial != null)
                        },
                        isError = state.errorRazonSocial != null,
                        supportingText = if (state.errorRazonSocial != null) {
                            {
                                Text(state.errorRazonSocial.orEmpty(), color = ErrorRojo, fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                            }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorRazonSocial != null) ErrorRojo else if (campoCumpleFormato(state.razonSocial, "Razón social")) VerdePino else BordeLino
                        )
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("RUT de empresa *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.rutEmpresa,
                        onValueChange = { viewModel.onRutEmpresaChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("76.123.456-7") },
                        leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null, tint = VerdePino) },
                        trailingIcon = {
                            IconoEstadoCampo(state.rutEmpresa, "RUT", error = state.errorRutEmpresa != null)
                        },
                        isError = state.errorRutEmpresa != null,
                        supportingText = if (state.errorRutEmpresa != null) {
                            {
                                Text(
                                    text = state.errorRutEmpresa.orEmpty(),
                                    color = ErrorRojo,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = EscalaTexto.detalle
                                )
                            }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorRutEmpresa != null) ErrorRojo else if (campoCumpleFormato(state.rutEmpresa, "RUT")) VerdePino else BordeLino
                        )
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Giro o rubro comercial (Opcional)")
                    cl.duoc.mastermartini.ui.design.atoms.OutlinedButton(
                        onClick = { if (!state.procesando) rubroMenuExpanded = true },
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(Icons.Default.Store, contentDescription = null, tint = VerdePino, modifier = Modifier.size(24.dp))
                            Text(
                                state.rubro.ifBlank { "Elegir rubro" },
                                color = TextoPrincipal,
                                lineHeight = EspaciadoLineasTexto.linea24,
                                modifier = Modifier.weight(1f).padding(start = 12.dp)
                            )
                            Icon(Icons.Default.ChevronRight, contentDescription = "Seleccionar rubro", tint = VerdePino)
                        }
                    }
                    if (rubroMenuExpanded) {
                        cl.duoc.mastermartini.ui.components.SelectorLista(
                            titulo = "Rubro comercial (Opcional)",
                            opciones = rubros,
                            onSeleccionar = {
                                viewModel.onRubroEmpresaChange(it)
                                rubroMenuExpanded = false
                            },
                            onVolver = { rubroMenuExpanded = false }
                        )
                    }

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Correo Electrónico Comercial *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.correoComercial,
                        onValueChange = { viewModel.onCorreoComercialChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        label = null,
                        placeholder = { Text("compras@sancamilo.cl") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = null,
                                tint = if (state.errorCorreoComercial != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            IconoEstadoCampo(state.correoComercial, "Correo electrónico", error = state.errorCorreoComercial != null)
                        },
                        isError = state.errorCorreoComercial != null,
                        supportingText = if (state.errorCorreoComercial != null) {
                            {
                                Text(state.errorCorreoComercial.orEmpty(), color = ErrorRojo, fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                            }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorCorreoComercial != null) ErrorRojo else if (campoCumpleFormato(state.correoComercial, "Correo electrónico")) VerdePino else BordeLino
                        )
                    )

                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Teléfono comercial *")
                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.telefono,
                        onValueChange = { viewModel.onTelefonoEmpresaChange(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusChanged { focusState ->
                                if (focusState.isFocused && state.telefono.isEmpty()) {
                                    viewModel.onTelefonoEmpresaChange("+569")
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
                        onValueChange = { viewModel.onClaveEmpresaChange(it) },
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

                            IconButton(onClick = { viewModel.toggleClaveEmpresaVisible() }, enabled = !state.procesando) {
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
                        onValueChange = { viewModel.onConfirmarClaveEmpresaChange(it) },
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

                            IconButton(onClick = { viewModel.toggleConfirmarClaveEmpresaVisible() }, enabled = !state.procesando) {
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
                        onRegionChange = { viewModel.onRegionEmpresaChange(it) },
                        onComunaChange = { viewModel.onComunaEmpresaChange(it) },
                        errorRegion = state.errorRegion,
                        errorComuna = state.errorComuna
                    )
                    cl.duoc.mastermartini.ui.components.SelectorIntereses(
                        titulo = "Líneas de interés para mayoristas (Opcional)",
                        opciones = opcionesIntereses,
                        seleccionados = state.intereses,
                        onSeleccionar = viewModel::toggleInteresEmpresa
                    )

                    TerminosRegistro(
                        aceptado = state.aceptaTerminos,
                        error = state.errorTerminos,
                        onCambiar = { viewModel.onTerminosEmpresaChange(it) }
                    )

                    if (state.errorGeneral != null) {
                        cl.duoc.mastermartini.ui.components.MensajeFormulario(
                            state.errorGeneral.orEmpty(), correcto = false
                        )
                    }

                    cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                        texto = "CREAR CUENTA EMPRESA",
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.registrarEmpresa(onRegistroSuccess)
                        },
                        procesando = state.procesando
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            cl.duoc.mastermartini.ui.components.AccesoAutenticacion(
                descripcion = "¿Ya tienes cuenta profesional?",
                onIniciarSesion = { if (!state.procesando) onNavigateToLogin() }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
