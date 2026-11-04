package cl.duoc.mastermartini.ui.components

import android.util.Patterns
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import cl.duoc.mastermartini.domain.usecase.validation.ValidadorCodigoBarras
import cl.duoc.mastermartini.domain.usecase.validation.ValidarContrasenaUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarTelefonoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase
import cl.duoc.mastermartini.ui.theme.ErrorRojo
import cl.duoc.mastermartini.ui.theme.VerdePino


fun campoCumpleFormato(valor: String, etiqueta: String): Boolean {
    val texto = valor.trim()
    if (texto.isEmpty()) return false
    val campo = etiqueta.lowercase()
    return when {
        campo.contains("correo") || campo.contains("e-mail") -> Patterns.EMAIL_ADDRESS.matcher(texto).matches()
        campo.contains("teléfono") || campo.contains("telefono") -> ValidarTelefonoUseCase()(texto).esValido
        campo.contains("confirmar") -> false
        campo.contains("contraseña") || campo.contains("clave") -> ValidarContrasenaUseCase()(texto).esValido
        campo.contains("latitud") -> texto.toDoubleOrNull()?.let { it in -90.0..90.0 } == true
        campo.contains("longitud") -> texto.toDoubleOrNull()?.let { it in -180.0..180.0 } == true
        campo.contains("código de consulta") -> texto.length == 24 && texto.all { it in '0'..'9' || it.uppercaseChar() in 'A'..'F' }
        campo.contains("código de barras") -> ValidadorCodigoBarras.esValido(texto)
        campo.contains("código postal") -> texto.length == 7 && texto.all { it.isDigit() }
        campo.contains("rut") -> ValidarRutUseCase()(texto).esValido
        campo.contains("minutos") || campo.contains("duración") -> (texto.toIntOrNull() ?: 0) in 1..1440
        campo.contains("título") || campo.contains("titulo") -> texto.length >= 5
        campo.contains("categoría") || campo.contains("categoria") -> texto.length >= 3
        campo.contains("cantidad") && campo.contains("módulos") -> (texto.toIntOrNull() ?: 0) in 1..12
        campo.contains("cantidad de valoraciones") -> texto.toIntOrNull()?.let { it in 0..100000 } == true
        campo.contains("fluidez") -> (texto.toIntOrNull() ?: -1) in 0..5
        campo.contains("valoración") -> (texto.toDoubleOrNull() ?: 0.0) in 1.0..5.0
        campo.contains("precio referencial") -> (texto.toIntOrNull() ?: -1) >= 0
        campo.contains("porciones") || campo.contains("precio") -> (texto.toDoubleOrNull() ?: 0.0) > 0.0
        campo.contains("descripción") || campo.contains("mensaje") || campo.contains("preparación") -> texto.length >= 10
        else -> texto.length >= 2
    }
}

@Composable
fun IconoEstadoCampo(valor: String, etiqueta: String, error: Boolean = false, valido: Boolean = campoCumpleFormato(valor, etiqueta)) {
    if (error) {
        Icon(Icons.Default.ErrorOutline, contentDescription = "Error en $etiqueta", tint = ErrorRojo)
    } else if (valido) {
        Icon(Icons.Default.CheckCircleOutline, contentDescription = "$etiqueta válido", tint = VerdePino)
    }
}
