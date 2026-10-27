package cl.duoc.mastermartini.ui.theme

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color


object EstadoContraste {
    val activado = mutableStateOf(false)
}

val VerdePino get() = if (EstadoContraste.activado.value) Color(0xFF00261F) else Color(0xFF00473E)
val VerdePinoSuave get() = if (EstadoContraste.activado.value) Color(0xFF003D30) else Color(0xFF0C5A4F)
val VerdePinoOscuro get() = if (EstadoContraste.activado.value) Color(0xFF001D17) else Color(0xFF00332C)
val VerdePinoContenedor get() = if (EstadoContraste.activado.value) Color(0xFFE1F4EC) else Color(0xFFD1E7DD)

val CremaMarfil get() = if (EstadoContraste.activado.value) Color.White else Color(0xFFFAF7F2)
val CremaTarjeta get() = Color.White
val CremaCampo get() = if (EstadoContraste.activado.value) Color(0xFFF0F2F1) else Color(0xFFF3EFEA)

val DoradoCaramelo get() = if (EstadoContraste.activado.value) Color(0xFF604200) else Color(0xFFBDA150)
val DoradoOcre get() = if (EstadoContraste.activado.value) Color(0xFF523500) else Color(0xFFAD8C37)

val TextoPrincipal get() = if (EstadoContraste.activado.value) Color.Black else Color(0xFF1F1B16)
val TextoSecundario get() = if (EstadoContraste.activado.value) Color(0xFF222222) else Color(0xFF635C52)
val BordeLino get() = if (EstadoContraste.activado.value) Color.Black else Color(0xFFE8E1D5)
val ErrorRojo get() = if (EstadoContraste.activado.value) Color(0xFF910000) else Color(0xFFBA1A1A)

val MensajeExitoFondo = Color(0xFFE5F5E9)
val MensajeErrorFondo = Color(0xFFFFEFF0)
val AzulInformativo = Color(0xFF1976D2)
val RojoInformativo = Color(0xFFD32F2F)
val RojoEliminar = Color(0xFFB42318)
val VerdeWhatsapp = Color(0xFF25D366)
val DoradoReceta = Color(0xFFC88A35)
val DoradoBoton get() = DoradoCaramelo
val ChocolateOscuro = Color(0xFF3E2723)
val CremaChocolate = Color(0xFFFFF8E1)
val AmarilloMiel = Color(0xFFFFE082)
val OscurecedorVerde = Color(0x9900332C)
val OscurecedorVerdeIntenso = Color(0xA600332C)
