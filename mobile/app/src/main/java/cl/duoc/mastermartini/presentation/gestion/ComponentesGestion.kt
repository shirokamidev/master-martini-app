package cl.duoc.mastermartini.presentation.gestion

import cl.duoc.mastermartini.ui.components.TextoBotonOperacion
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.domain.usecase.validation.LimitesEntrada
import cl.duoc.mastermartini.ui.components.IconoEstadoCampo
import cl.duoc.mastermartini.ui.components.campoCumpleFormato
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import kotlinx.coroutines.launch


internal val LocalTarjetaFilaGestion = compositionLocalOf<androidx.compose.ui.unit.Dp?> { null }
internal val LocalRegistrarAlturaTarjetaGestion = compositionLocalOf<((Int) -> Unit)?> { null }

internal val LocalErroresGestion = compositionLocalOf<Map<String, String>> { emptyMap() }
internal val LocalLimpiarErrorGestion = compositionLocalOf<(String) -> Unit> { {} }
internal val LocalMensajeGestion = compositionLocalOf { "" }


@Composable
internal fun PanelGestion(modifier: Modifier = Modifier, contenido: @Composable ColumnScope.() -> Unit) {
    val registrarAltura = LocalRegistrarAlturaTarjetaGestion.current
    val densidad = LocalDensity.current
    val paddingPx = with(densidad) { 36.dp.roundToPx() }
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (LocalTarjetaSeleccionadaGestion.current) Color(0xFFE3F3E9) else CremaTarjeta
        ),
        shape = RoundedCornerShape(Dimensiones.radioPanel),
        border = BorderStroke(if (LocalTarjetaSeleccionadaGestion.current) 2.dp else 1.dp,
            if (LocalTarjetaSeleccionadaGestion.current) VerdePino else BordeLino),
        modifier = modifier.fillMaxWidth().let { base ->
            LocalTarjetaFilaGestion.current?.let { base.heightIn(min = it) } ?: base
        },
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Column(
                modifier = Modifier.fillMaxWidth().onSizeChanged {
                    registrarAltura?.invoke(it.height + paddingPx)
                },
                verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioRegular),
                content = contenido
            )
        }
    }
}

@Composable
internal fun TituloGestion(titulo: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(titulo, color = VerdePino, fontSize = EscalaTexto.subtituloGrande, fontWeight = FontWeight.Bold)
        androidx.compose.material3.HorizontalDivider(color = BordeLino)
    }
}

@Composable
internal fun CampoGestion(titulo: String, valor: String, lineas: Int = 1, errorExplicito: String? = null, cambiar: (String) -> Unit) {
    val error = errorExplicito ?: LocalErroresGestion.current[titulo]
    val limpiarError = LocalLimpiarErrorGestion.current
    val vistaCampo = remember { BringIntoViewRequester() }
    val coroutineScope = rememberCoroutineScope()
    Column(verticalArrangement = Arrangement.spacedBy(Dimensiones.espacioError)) {
        cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario(titulo)
        OutlinedTextField(
            value = valor,
            onValueChange = { texto ->
                val valorLimitado = when {
                    titulo.contains("Teléfono", ignoreCase = true) -> LimitesEntrada.telefono(texto)
                    titulo.contains("RUT", ignoreCase = true) -> LimitesEntrada.rut(texto)
                    titulo.contains("Correo", ignoreCase = true) -> LimitesEntrada.texto(texto, LimitesEntrada.MAXIMO_CORREO)
                    titulo.contains("Contraseña", ignoreCase = true) -> LimitesEntrada.texto(texto, LimitesEntrada.MAXIMO_CLAVE)
                    titulo.contains("razón social", ignoreCase = true) -> LimitesEntrada.texto(texto, 100)
                    titulo.contains("Nombre", ignoreCase = true) -> LimitesEntrada.texto(texto, 100)
                    titulo.contains("Dirección", ignoreCase = true) -> LimitesEntrada.texto(texto, 150)
                    else -> LimitesEntrada.texto(texto, 4000)
                }
                cambiar(valorLimitado)
                limpiarError(titulo)
            },
            placeholder = {
                Text(
                    cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario(titulo),
                    color = TextoSecundario
                )
            },
            isError = error != null,
            trailingIcon = if (lineas > 1) null else {
                { IconoEstadoCampo(valor, titulo, error = error != null) }
            },
            supportingText = if (error != null) {
                { Text(error, color = ErrorRojo, fontWeight = FontWeight.Bold) }
            } else null,
            singleLine = lineas == 1,
            minLines = lineas,
            maxLines = if (lineas == 1) 1 else lineas + 2,
            visualTransformation = if (titulo.contains("Contraseña", ignoreCase = true)) {
                PasswordVisualTransformation(mask = '•')
            } else {
                VisualTransformation.None
            },
            modifier = Modifier
                .fillMaxWidth()
                .bringIntoViewRequester(vistaCampo)
                .onFocusChanged { estado ->
                    if (estado.isFocused) {
                        coroutineScope.launch { vistaCampo.bringIntoView() }
                    }
                },
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun),
            colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                error = error != null,
                valido = campoCumpleFormato(valor, titulo)
            )
        )
    }
}

@Composable
internal fun BotonGestion(
    titulo: String,
    mostrarMensaje: Boolean = true,
    mensajeErrorLocal: Boolean = false,
    accion: () -> Unit
) {
    val mensaje = LocalMensajeGestion.current
    val operaciones by EstadoOperacionesGestion.operaciones.collectAsState()
    val ocupado = operaciones.isNotEmpty()
    var iniciado by remember { mutableStateOf(false) }
    LaunchedEffect(ocupado) {
        if (!ocupado) {
            iniciado = false
        }
    }
    val procesando = ocupado && iniciado
    val esFormulario = listOf("Guardar", "Crear", "Publicar", "Agregar producto", "Agregar punto", "Guardar oferta", "Asociar").any {
        titulo.startsWith(it, ignoreCase = true)
    }
    val aviso = mensajeFormularioGestion(mensajeErrorLocal || LocalErroresGestion.current.isNotEmpty(), mensaje)
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (mostrarMensaje && esFormulario && aviso.isNotBlank()) {
            cl.duoc.mastermartini.ui.components.MensajeFormulario(aviso, correcto = false)
        }
        Button(
            onClick = {
                if (EstadoOperacionesGestion.operaciones.value.isEmpty()) {
                    accion()
                    iniciado = EstadoOperacionesGestion.operaciones.value.isNotEmpty()
                }
            },
            enabled = !ocupado,
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePino,
                disabledContainerColor = if (procesando) VerdePino else VerdePino.copy(alpha = 0.45f)
            ),
            modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
            shape = RoundedCornerShape(Dimensiones.radioBoton)
        ) {
            TextoBotonOperacion(titulo, procesando)
        }
    }
}
