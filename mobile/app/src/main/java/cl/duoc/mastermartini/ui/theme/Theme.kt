package cl.duoc.mastermartini.ui.theme

import android.os.Build
import androidx.activity.compose.LocalActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat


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

private val HighContrastColorScheme = lightColorScheme(
    primary = Color(0xFF002B24),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE8F9EE),
    onPrimaryContainer = Color.Black,
    secondary = Color(0xFF493000),
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF5F5F5),
    onSurfaceVariant = Color.Black,
    outline = Color.Black,
    error = Color(0xFF9F0000),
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
    highContrast: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        highContrast -> HighContrastColorScheme
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    val actividad = LocalActivity.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = actividad?.window
            window?.let {
                WindowCompat.getInsetsController(it, view).isAppearanceLightStatusBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = Shapes,
        typography = Typography,
        content = {
            ProvideTextStyle(value = Typography.bodyLarge) {
                content()
            }
        }
    )
}
