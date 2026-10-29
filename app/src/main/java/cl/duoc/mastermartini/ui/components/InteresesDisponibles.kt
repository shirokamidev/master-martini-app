package cl.duoc.mastermartini.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import cl.duoc.mastermartini.data.repository.InteresesRepository


@Composable
fun recordarInteresesDisponibles(): List<String> {
    val context = LocalContext.current.applicationContext
    val repository = remember(context) { InteresesRepository(context) }
    val disponibles by repository.disponibles.collectAsState(initial = emptyList())
    return disponibles
}
