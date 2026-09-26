package cl.duoc.mastermartini.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext


private val LightColorScheme = lightColorScheme(
    primary = VerdePino,
    onPrimary = CremaTarjeta,
    primaryContainer = VerdePinoContenedor,
    onPrimaryContainer = VerdePinoOscuro,
    secondary = DoradoCaramelo,
    onSecondary = CremaTarjeta,
    secondaryContainer = CremaCampo,
    onSecondaryContainer = TextoPrincipal,
    tertiary = DoradoOcre,
    background = CremaMarfil,
    onBackground = TextoPrincipal,
    surface = CremaCampo,
    onSurface = TextoPrincipal,
    surfaceVariant = CremaCampo,
    onSurfaceVariant = TextoSecundario,
    outline = BordeLino,
    error = ErrorRojo,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = VerdePinoContenedor,
    onPrimary = VerdePinoOscuro,
    primaryContainer = VerdePino,
    onPrimaryContainer = VerdePinoContenedor,
    secondary = DoradoCaramelo,
    onSecondary = VerdePinoOscuro,
    background = VerdePinoOscuro,
    onBackground = CremaMarfil,
    surface = VerdePino,
    onSurface = CremaMarfil,
    surfaceVariant = VerdePinoOscuro,
    onSurfaceVariant = BordeLino,
    outline = VerdePino,
    error = ErrorRojo,
    onError = Color.White
)

@Composable
fun MasterMartiniAppTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
