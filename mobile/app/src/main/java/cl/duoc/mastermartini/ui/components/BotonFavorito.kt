package cl.duoc.mastermartini.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun BotonFavorito(
    esFavorito: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val escala by animateFloatAsState(
        targetValue = if (esFavorito) 1.08f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "Animación de favorito"
    )
    val gate = LocalFavoriteAuthGate.current
    val haptica = LocalHapticFeedback.current
    val vibracion = RespuestaHapticaLocal.current
    Box(
        modifier = modifier
            .size(44.dp)
            .clickable {
                if (gate()) return@clickable
                if (vibracion) haptica.performHapticFeedback(HapticFeedbackType.LongPress)
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.size(32.dp).clip(CircleShape).background(VerdePino),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = if (esFavorito) "Quitar de favoritos" else "Guardar en favoritos",
                tint = if (esFavorito) DoradoCaramelo else Color.White,
                modifier = Modifier.size(19.dp).graphicsLayer {
                    scaleX = escala
                    scaleY = escala
                }
            )
        }
    }
}
