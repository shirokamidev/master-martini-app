package cl.duoc.mastermartini.ui.design.atoms

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.Checkbox as MaterialCheckbox
import androidx.compose.material3.CheckboxColors
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones


@Composable
fun Checkbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckboxDefaults.colors(),
    interactionSource: MutableInteractionSource? = null
) {
    MaterialCheckbox(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier.sizeIn(
            minWidth = Dimensiones.altoCasillaMinimo,
            minHeight = Dimensiones.altoCasillaMinimo
        ),
        enabled = enabled,
        colors = colors,
        interactionSource = interactionSource
    )
}
