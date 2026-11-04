package cl.duoc.mastermartini.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.IconoEstadoCampo
import cl.duoc.mastermartini.ui.components.RespuestaHapticaLocal
import cl.duoc.mastermartini.ui.components.campoCumpleFormato
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.atoms.TextButton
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
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.utils.ajustarAlTeclado


@Composable
fun InicioSesionScreen(
    viewModel: AutenticacionViewModel,
    onLoginSuccess: (String) -> Unit,
    onGuestLogin: () -> Unit,
    onNavigateToRegistroPersona: () -> Unit
) {
    val state by viewModel.loginState.collectAsState()
    val vibracion = RespuestaHapticaLocal.current
    val haptica = LocalHapticFeedback.current
    LaunchedEffect(state.errorCorreo, state.errorClave) {
        if (vibracion && (state.errorCorreo != null || state.errorClave != null)) {
            haptica.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    var mostrarRecuperacion by remember { mutableStateOf(false) }
    var solicitarRecuperacion by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    if (solicitarRecuperacion) {
        androidx.activity.compose.BackHandler { solicitarRecuperacion = false }
        cl.duoc.mastermartini.presentation.contacto.ContactoScreen(
            onVolver = { solicitarRecuperacion = false }, recuperarClave = true
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaMarfil)
            .verticalScroll(scrollState)
            .imePadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "ECCELLENZA PASTICCERA ITALIANA",
            fontSize = EscalaTexto.pequeno,
            fontWeight = FontWeight.Bold,
            color = DoradoCaramelo,
            letterSpacing = EscalaEspaciadoLetras.valor1,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        MasterMartiniCentralLogo()

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "El catálogo y recetario oficial de los maestros gastronómicos",
            fontSize = EscalaTexto.tituloTarjetaAmplio,
            fontWeight = FontWeight.Bold,
            fontFamily = Gotham,
            color = TextoPrincipal,
            textAlign = TextAlign.Center,
            lineHeight = EspaciadoLineasTexto.linea28
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Productos italianos de pastelería, chocolatería y panadería profesional en Chile.",
            fontSize = EscalaTexto.secundario,
            color = TextoSecundario,
            textAlign = TextAlign.Center,
            lineHeight = EspaciadoLineasTexto.linea18
        )

        Spacer(modifier = Modifier.height(20.dp))

        GaleriaGastronomica()

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
            colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, BordeLino)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular)
            ) {
                Text(
                    text = "Acceso a tu Cuenta Profesional",
                    fontSize = EscalaTexto.cuerpo,
                    fontWeight = FontWeight.Bold,
                    color = VerdePino
                )

                cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Correo electrónico *")
                OutlinedTextField(
                    enabled = !state.procesando,
                    value = state.correo,
                    onValueChange = { viewModel.onLoginCorreoChange(it) },
                    modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                    label = null,
                    placeholder = { Text("Correo electrónico") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Correo",
                            tint = if (state.errorCorreo != null) ErrorRojo else VerdePino
                        )
                    },
                    trailingIcon = {
                        IconoEstadoCampo(state.correo, "Correo electrónico", error = state.errorCorreo != null)
                    },
                    isError = state.errorCorreo != null,
                    supportingText = if (state.errorCorreo != null) {
                        {
                            Text(
                                text = state.errorCorreo.orEmpty(),
                                color = ErrorRojo,
                                fontSize = EscalaTexto.detalle,
                                fontWeight = FontWeight.Bold
                            )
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

                Column {
                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Contraseña *")

                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        enabled = !state.procesando,
                        value = state.clave,
                        onValueChange = { viewModel.onLoginClaveChange(it) },
                        modifier = Modifier.fillMaxWidth().ajustarAlTeclado(),
                        placeholder = { Text("••••••••") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Clave",
                                tint = if (state.errorClave != null) ErrorRojo else VerdePino
                            )
                        },
                        trailingIcon = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconoEstadoCampo(state.clave, "Contraseña", error = state.errorClave != null)

                            IconButton(onClick = { viewModel.toggleClaveVisible() }, enabled = !state.procesando) {
                                Icon(
                                    imageVector = if (state.claveVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = "Ver contraseña",
                                    tint = TextoSecundario
                                )
                            }
                        
                            }
                        },
                        textStyle = TextStyle(fontFamily = Gotham),
                        visualTransformation = if (state.claveVisible) VisualTransformation.None else PasswordVisualTransformation(mask = '•'),
                        isError = state.errorClave != null,
                        supportingText = if (state.errorClave != null) {
                            {
                                Text(
                                    text = state.errorClave.orEmpty(),
                                    color = ErrorRojo,
                                    fontSize = EscalaTexto.detalle,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                viewModel.iniciarSesion(onLoginSuccess)
                            }
                        ),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (state.errorClave != null) ErrorRojo else if (campoCumpleFormato(state.clave, "Contraseña")) VerdePino else BordeLino
                        )
                    )
                }

                if (state.errorGeneral != null) {
                    cl.duoc.mastermartini.ui.components.MensajeFormulario(
                        state.errorGeneral.orEmpty(), correcto = false
                    )
                }

                cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                    texto = "INICIAR SESIÓN",
                    onClick = {
                        focusManager.clearFocus()
                        viewModel.iniciarSesion(onLoginSuccess)
                    },
                    procesando = state.procesando
                )

                Text(
                    "¿Olvidaste tu contraseña?",
                    modifier = Modifier.fillMaxWidth().clickable(enabled = !state.procesando) { mostrarRecuperacion = true }
                        .padding(vertical = 7.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    color = DoradoCaramelo
                )

                Button(
                    onClick = {
                        viewModel.iniciarSesionComoInvitado(onGuestLogin)
                    },
                    enabled = !state.procesando,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = Dimensiones.altoBotonMinimo),
                    shape = RoundedCornerShape(Dimensiones.radioBoton),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CremaCampo,
                        contentColor = TextoPrincipal
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BordeLino)
                ) {
                    Text(
                        text = "Explorar catálogo y recetas como invitado",
                        fontSize = EscalaTexto.secundario,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text("¿Nuevo en Master Martini?", color = TextoSecundario,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            Text("Regístrate aquí", fontWeight = FontWeight.Bold, color = VerdePino,
                textDecoration = TextDecoration.Underline,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.clickable(enabled = !state.procesando) { onNavigateToRegistroPersona() })
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "✓ LÍDERES EN MATERIAS PRIMAS GASTRONÓMICAS",
            fontSize = EscalaTexto.pequeno,
            fontWeight = FontWeight.Bold,
            color = DoradoCaramelo,
            letterSpacing = EscalaEspaciadoLetras.valor1,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
    if (mostrarRecuperacion) {
        AlertDialog(
            properties = cl.duoc.mastermartini.ui.components.propiedadesDialogoAdaptable(),
            modifier = cl.duoc.mastermartini.ui.components.anchoDialogoAdaptable(
                Modifier.fillMaxWidth().padding(horizontal = 12.dp)
            ),
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
            onDismissRequest = { mostrarRecuperacion = false },
            title = { Text("Recuperación de contraseña") },
            text = { Text("Envía una solicitud como invitado al administrador. Guarda el código para consultar la respuesta en este dispositivo. Por seguridad, no incluyas tu contraseña.") },
            confirmButton = {
                TextButton(onClick = { mostrarRecuperacion = false; solicitarRecuperacion = true }) {
                    Text("Enviar solicitud", color = VerdePino)
                }
            },
            containerColor = CremaMarfil
        )
    }

}
