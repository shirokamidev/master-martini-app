package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.domain.model.RolesCuenta
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.ui.components.EditorDatosPerfil
import cl.duoc.mastermartini.ui.components.EditorFotoPerfil
import cl.duoc.mastermartini.ui.components.ProfilePhotoEditState
import cl.duoc.mastermartini.ui.components.PreferenciasAccesibilidad
import cl.duoc.mastermartini.ui.components.EnlacesSocialesMasterMartini
import cl.duoc.mastermartini.ui.components.SeguridadCuenta
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham


@Composable
internal fun PerfilGestion(
    datos: DatosGestion,
    contenidoViewModel: ContenidoViewModel,
    onCambiarContrasena: () -> Unit,
    onEliminarCuenta: () -> Unit,
    photoEditState: ProfilePhotoEditState
) {
    val cuenta = datos.cuenta
    val escalaFuente by contenidoViewModel.escalaFuente(cuenta.id).collectAsState(initial = 1f)
    val altoContraste by contenidoViewModel.altoContraste(cuenta.id).collectAsState(initial = false)
    val vibracion by contenidoViewModel.vibracion(cuenta.id).collectAsState(initial = true)

    val avisosNovedades by contenidoViewModel.notificationNews(cuenta.id).collectAsState(initial = true)
    val avisosIntereses by contenidoViewModel.notificationInterests(cuenta.id).collectAsState(initial = true)

    TituloGestion("Mi cuenta")
    PanelGestion {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            EditorFotoPerfil(cuenta.id, contenidoViewModel, photoEditState)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                cuenta.nombre,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = EscalaTexto.subtituloGrande,
                fontWeight = FontWeight.Bold,
                fontFamily = Gotham,
                color = TextoPrincipal
            )
            Text(
                cuenta.email,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = EscalaTexto.secundario,
                color = TextoSecundario
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                    .background(VerdePinoContenedor)
                    .padding(horizontal = 14.dp, vertical = 5.dp)
            ) {
                Text(
                    RolesCuenta.nombre(cuenta.tipoCuenta),
                    color = VerdePinoOscuro,
                    fontSize = EscalaTexto.pequeno,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = EscalaEspaciadoLetras.valor0_8
                )
            }
        }
    }

    EditorDatosPerfil(cuenta, contenidoViewModel)

    cl.duoc.mastermartini.presentation.perfil.InteresesPerfil(cuenta, contenidoViewModel)

    cl.duoc.mastermartini.ui.components.PanelPreferenciasNotificaciones(

        novedades = avisosNovedades,
        intereses = avisosIntereses,

        onNovedades = { contenidoViewModel.changeNotificationNews(cuenta.id, it) },
        onIntereses = { contenidoViewModel.changeNotificationInterests(cuenta.id, it) }
    )

    PreferenciasAccesibilidad(
        escalaFuente = escalaFuente,
        altoContraste = altoContraste,
        vibracionActiva = vibracion,
        onCambiarEscala = { contenidoViewModel.actualizarEscalaFuente(cuenta.id, it) },
        onCambiarContraste = { contenidoViewModel.actualizarAltoContraste(cuenta.id, it) },
        onCambiarVibracion = { contenidoViewModel.actualizarVibracion(cuenta.id, it) },
        onRestablecer = { contenidoViewModel.restablecerAccesibilidad(cuenta.id) }
    )
    SeguridadCuenta(onCambiarContrasena, onEliminarCuenta)
    EnlacesSocialesMasterMartini()
}
