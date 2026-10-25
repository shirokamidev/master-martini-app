package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun BotonReproducirVideo(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier.size(56.dp).background(Color.White, CircleShape)
    ) {
        Icon(
            imageVector = Icons.Default.PlayArrow,
            contentDescription = "Reproducir video",
            tint = VerdePino,
            modifier = Modifier.size(34.dp)
        )
    }
}
