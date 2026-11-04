package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.ImagenEnCarga
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.RojoEliminar

@Composable
internal fun EncabezadoRegistroGestion(
    title: String,
    category: String,
    imageUri: String? = null,
    details: String = "",
    placeholderIcon: ImageVector = Icons.Default.Person,
    showDetails: Boolean = false,
    extraDetail: String = "",
    extraDetailColor: Color = TextoPrincipal,
    detailsSpacing: androidx.compose.ui.unit.Dp = 0.dp,
    expandedTitle: Boolean = false,
    onTitleOverflow: ((Boolean) -> Unit)? = null,
    onEliminar: (() -> Unit)? = null,
    reserveTwoTitleLines: Boolean = true,
    recordKey: String = title,
    inquiryHeader: Boolean = false
) {
    val estadoAviso = LocalEstadoAvisoGuardadoGestion.current
    val vistaRegistro = remember(recordKey) { BringIntoViewRequester() }
    val usarDesplazamientoExterno = LocalDesplazamientoGestion.current != null
    LaunchedEffect(estadoAviso?.mensaje, estadoAviso?.registroEditado, estadoAviso?.registroCreado, recordKey) {
        if (!usarDesplazamientoExterno && estadoAviso?.mensaje?.isNotBlank() == true &&
            ((estadoAviso.tipo == TipoAvisoGestion.EDICION && estadoAviso.registroEditado == recordKey) ||
                (estadoAviso.tipo == TipoAvisoGestion.ALTA && estadoAviso.registroCreado == recordKey))) {
            vistaRegistro.bringIntoView()
        }
    }
    val escalaFuente = LocalDensity.current.fontScale
    val imageSize = ((if (inquiryHeader) 122f else 96f) * escalaFuente.coerceAtMost(1.45f)).dp
    val selectionState = LocalManagementDeleteSelection.current
    val selectionKey = "$category:$recordKey"
    var localSelection by remember(title, category) { mutableStateOf(false) }
    var imageBounds by remember { mutableStateOf(Rect.Zero) }
    val eliminacionActivada = if (selectionState != null) {
        selectionState.estaSeleccionado(selectionKey)
    } else localSelection
    val imagenModificador = if (onEliminar != null) {
        Modifier.size(imageSize).clip(RoundedCornerShape(12.dp))
            .background(if (eliminacionActivada) RojoEliminar else CremaCampo)
            .border(1.dp, BordeLino, RoundedCornerShape(12.dp))
            .onGloballyPositioned { coordinates ->
                imageBounds = coordinates.boundsInWindow()
            }
            .clickable {
                if (eliminacionActivada) {
                    selectionState?.clear()
                    localSelection = false
                    estadoAviso?.prepararEliminacion(recordKey)
                    onEliminar()
                } else {
                    if (selectionState != null) {
                        selectionState.seleccionar(selectionKey, title, null, onEliminar)
                    } else localSelection = true
                }
            }
    } else {
        Modifier.size(imageSize).clip(RoundedCornerShape(12.dp))
            .background(CremaCampo).border(1.dp, BordeLino, RoundedCornerShape(12.dp))
    }
    Row(modifier = Modifier.fillMaxWidth().heightIn(min = imageSize).bringIntoViewRequester(vistaRegistro),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = imagenModificador,
            contentAlignment = Alignment.Center
        ) {
            if (eliminacionActivada && onEliminar != null) {
                Icon(Icons.Default.DeleteOutline, contentDescription = "Confirmar eliminación de $title",
                    tint = Color.White, modifier = Modifier.size(32.dp))
            } else if (imageUri.isNullOrBlank()) {
                Icon(placeholderIcon, contentDescription = null, tint = VerdePino, modifier = Modifier.size(30.dp))
            } else {
                ImagenEnCarga(model = imageUri, contentDescription = title, modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop)
            }
        }
        Column(modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(if (inquiryHeader) 0.dp else 2.dp)) {
            Text(category.uppercase(), color = DoradoCaramelo, fontSize = EscalaTexto.minimo,
                fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(title, color = TextoPrincipal, fontSize = EscalaTexto.secundario,
                lineHeight = EspaciadoLineasTexto.linea20, fontWeight = FontWeight.Bold,
                minLines = if (inquiryHeader) 1 else if (reserveTwoTitleLines && !expandedTitle) 2 else 1,
                maxLines = if (expandedTitle) Int.MAX_VALUE else 2,
                overflow = TextOverflow.Ellipsis,
                onTextLayout = { result ->
                    if (!expandedTitle) onTitleOverflow?.invoke(result.hasVisualOverflow)
                })
            if (showDetails && details.isNotBlank()) {
                Text(details, color = TextoSecundario, modifier = Modifier.padding(top = detailsSpacing),
                    fontSize = EscalaTexto.pequeno, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
            }
            if (extraDetail.isNotBlank()) {
                Text(extraDetail, color = extraDetailColor,
                    fontSize = EscalaTexto.pequeno, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

private fun truncarTextoPorPalabras(textoVisible: String, limiteVisible: Int): String {
    val limite = limiteVisible.coerceIn(0, textoVisible.length)
    val fragmento = textoVisible.take(limite).removeSuffix("…").trimEnd()
    val siguiente = textoVisible.getOrNull(limite)
    val terminaPalabra = siguiente == null || siguiente.isWhitespace()
    val corte = if (terminaPalabra && !textoVisible.endsWith("…")) fragmento else {
        val separador = fragmento.indexOfLast { it.isWhitespace() }
        if (separador < 0) "" else fragmento.take(separador).trimEnd()
    }
    return if (corte.isBlank()) "…" else "$corte…"
}

@Composable
internal fun DescripcionLimitadaGestion(
    texto: String,
    lineas: Int = 2,
    minLineas: Int = 1,
    expandido: Boolean = false,
    color: Color = TextoSecundario,
    alTruncar: (Boolean) -> Unit = {}
) {
    val original = texto.trimEnd()
    val escala = LocalDensity.current.fontScale
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        var visible by remember(original, lineas, maxWidth, escala, expandido) {
            mutableStateOf(original)
        }
        Text(
            text = if (expandido) original else visible,
            modifier = Modifier.fillMaxWidth(),
            color = color,
            fontSize = EscalaTexto.detalle,
            lineHeight = EspaciadoLineasTexto.linea20,
            minLines = minLineas,
            maxLines = if (expandido) Int.MAX_VALUE else lineas,
            overflow = TextOverflow.Clip,
            onTextLayout = { resultado ->
                if (!expandido && resultado.hasVisualOverflow && resultado.lineCount > 0) {
                    alTruncar(true)
                    val indice = resultado.getLineEnd(resultado.lineCount - 1, visibleEnd = true)
                    val nuevo = truncarTextoPorPalabras(visible, indice)
                    if (nuevo != visible) visible = nuevo
                } else if (!expandido) {
                    alTruncar(visible != original)
                }
            }
        )
    }
}

@Composable
internal fun ManagementRecordDescription(description: String, lineas: Int = 2) {
    if (description.isNotBlank()) {
        DescripcionLimitadaGestion(texto = description, lineas = lineas, minLineas = lineas)
    }
}
