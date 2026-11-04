package cl.duoc.mastermartini.ui.utils

import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import kotlinx.coroutines.launch


@Composable
fun Modifier.ajustarAlTeclado(): Modifier {
    val vistaCampo = remember { BringIntoViewRequester() }
    val coroutineScope = rememberCoroutineScope()
    return this
        .bringIntoViewRequester(vistaCampo)
        .onFocusChanged { estado ->
            if (estado.isFocused) {
                coroutineScope.launch { vistaCampo.bringIntoView() }
            }
        }
}
