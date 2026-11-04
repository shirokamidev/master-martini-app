package cl.duoc.mastermartini.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import cl.duoc.mastermartini.R


val Gotham = FontFamily(
    Font(R.font.gotham_book, FontWeight.Normal),
    Font(R.font.gotham_bold, FontWeight.Bold)
)

val CheapPineSans = FontFamily(
    Font(R.font.cheap_pine_sans, FontWeight.Normal)
)

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = CheapPineSans,
        fontWeight = FontWeight.Normal,
        fontSize = EscalaTexto.portada,
        lineHeight = EspaciadoLineasTexto.linea44
    ),
    displayMedium = TextStyle(
        fontFamily = CheapPineSans,
        fontWeight = FontWeight.Normal,
        fontSize = EscalaTexto.portadaMedia,
        lineHeight = EspaciadoLineasTexto.linea37
    ),
    displaySmall = TextStyle(
        fontFamily = CheapPineSans,
        fontWeight = FontWeight.Normal,
        fontSize = EscalaTexto.encabezado,
        lineHeight = EspaciadoLineasTexto.linea35
    ),
    headlineLarge = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Bold,
        fontSize = EscalaTexto.encabezado,
        lineHeight = EspaciadoLineasTexto.linea35
    ),
    headlineMedium = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.SemiBold,
        fontSize = EscalaTexto.tituloPantalla,
        lineHeight = EspaciadoLineasTexto.linea31
    ),
    headlineSmall = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Bold,
        fontSize = EscalaTexto.tituloTarjeta,
        lineHeight = EspaciadoLineasTexto.linea27
    ),
    titleLarge = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.SemiBold,
        fontSize = EscalaTexto.tituloSeccion,
        lineHeight = EspaciadoLineasTexto.linea28
    ),
    titleMedium = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.SemiBold,
        fontSize = EscalaTexto.subtitulo,
        lineHeight = EspaciadoLineasTexto.linea25
    ),
    titleSmall = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.SemiBold,
        fontSize = EscalaTexto.cuerpo,
        lineHeight = EspaciadoLineasTexto.linea22
    ),
    bodyLarge = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Normal,
        fontSize = EscalaTexto.cuerpo,
        lineHeight = EspaciadoLineasTexto.linea24
    ),
    bodyMedium = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Normal,
        fontSize = EscalaTexto.etiqueta,
        lineHeight = EspaciadoLineasTexto.linea21
    ),
    bodySmall = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Normal,
        fontSize = EscalaTexto.detalle,
        lineHeight = EspaciadoLineasTexto.linea18
    ),
    labelLarge = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.SemiBold,
        fontSize = EscalaTexto.etiqueta,
        lineHeight = EspaciadoLineasTexto.linea19
    ),
    labelMedium = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Medium,
        fontSize = EscalaTexto.detalle,
        lineHeight = EspaciadoLineasTexto.linea17
    ),
    labelSmall = TextStyle(
        fontFamily = Gotham,
        fontWeight = FontWeight.Medium,
        fontSize = EscalaTexto.pequeno,
        lineHeight = EspaciadoLineasTexto.linea15
    )
)
