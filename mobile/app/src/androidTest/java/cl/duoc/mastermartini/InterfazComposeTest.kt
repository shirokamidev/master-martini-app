package cl.duoc.mastermartini

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performTextClearance
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import cl.duoc.mastermartini.ui.components.*
import cl.duoc.mastermartini.ui.design.atoms.BotonAccion
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import org.junit.Assert.assertFalse
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.runtime.mutableStateOf
import cl.duoc.mastermartini.ui.components.BotonPrincipal
import cl.duoc.mastermartini.ui.components.MensajeFormulario
import cl.duoc.mastermartini.ui.design.atoms.CampoEntradaTexto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class InterfazComposeTest {
    @get:Rule
    val regla = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun botonPrincipalRespondeAlToque() {
        var pulsado = false
        regla.setContent { BotonPrincipal("Guardar cambios", { pulsado = true }) }

        regla.onNodeWithText("Guardar cambios").assertIsDisplayed().performClick()
        regla.runOnIdle { assertTrue(pulsado) }
    }

    @Test
    fun elCampoDeTextoRespetaLaLongitudMaxima() {
        val contenido = mutableStateOf("")
        regla.setContent {
            CampoEntradaTexto(
                etiqueta = "Título",
                valor = contenido.value,
                onCambiar = { contenido.value = it },
                maximo = 10
            )
        }

        regla.onNode(hasSetTextAction()).performTextInput("Preparacion extensa")
        regla.runOnIdle { assertEquals("Preparacio", contenido.value) }
    }

    @Test
    fun elMensajeDeValidacionSeMuestraEnLaInterfaz() {
        regla.setContent {
            MensajeFormulario(
                texto = "Revisa los campos señalados antes de continuar.",
                correcto = false
            )
        }

        regla.onNodeWithText("Revisa los campos señalados antes de continuar.").assertIsDisplayed()
    }

    @Test
    fun botonGuardarHabilitadoEjecutaUnaVez() {
        var pulsaciones = 0
        regla.setContent { BotonAccion("Guardar cambios", { pulsaciones++ }) }
        regla.onNodeWithText("Guardar cambios").assertIsEnabled().performClick()
        regla.runOnIdle { assertEquals(1, pulsaciones) }
    }

    @Test
    fun botonPublicarEnCargaSeDeshabilita() {
        regla.setContent { BotonAccion("Publicar contenido", {}, procesando = true) }
        regla.onNodeWithText("Publicar contenido").assertIsNotEnabled()
    }

    @Test
    fun botonSinPermisoNoSeHabilita() {
        regla.setContent { BotonAccion("Guardar", {}, habilitado = false) }
        regla.onNodeWithText("Guardar").assertIsNotEnabled()
    }

    @Test
    fun botonRecuperaEstadoAlFinalizar() {
        val carga = mutableStateOf(true)
        regla.setContent { BotonAccion("Guardar", {}, procesando = carga.value) }
        regla.onNodeWithText("Guardar").assertIsNotEnabled()
        regla.runOnIdle { carga.value = false }
        regla.onNodeWithText("Guardar").assertIsEnabled()
    }

    @Test
    fun operacionImpideDobleEnvio() {
        val carga = mutableStateOf(false)
        var pulsaciones = 0
        regla.setContent { BotonAccion("Publicar", { pulsaciones++; carga.value = true }, procesando = carga.value) }
        regla.onNodeWithText("Publicar").performClick().assertIsNotEnabled()
        regla.runOnIdle { assertEquals(1, pulsaciones) }
    }

    @Test
    fun cargaConservaEtiquetaAlCambiarEstado() {
        val carga = mutableStateOf(false)
        regla.setContent { BotonAccion("Crear cuenta", {}, procesando = carga.value) }
        regla.runOnIdle { carga.value = true }
        regla.onNodeWithText("Crear cuenta").assertIsDisplayed().assertIsNotEnabled()
    }

    @Test
    fun accionesSecundariasBloqueadasDuranteGuardado() {
        val carga = mutableStateOf(false)
        regla.setContent { Column {
            BotonAccion("Guardar", { carga.value = true }, procesando = carga.value)
            BotonAccion("Quitar imagen", {}, habilitado = !carga.value)
        } }
        regla.onNodeWithText("Guardar").performClick()
        regla.onNodeWithText("Quitar imagen").assertIsNotEnabled()
    }

    @Test
    fun codigoRespeta24Caracteres() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Código de consulta", valor.value, { valor.value = it }, 24) }
        regla.onNode(hasSetTextAction()).performTextInput("ABCDEF1234567890ABCDEF123456")
        regla.runOnIdle { assertEquals("ABCDEF1234567890ABCDEF12", valor.value) }
    }

    @Test
    fun tituloRespeta70Caracteres() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Título", valor.value, { valor.value = it }, 70) }
        regla.onNode(hasSetTextAction()).performTextInput("A".repeat(75))
        regla.runOnIdle { assertEquals("A".repeat(70), valor.value) }
    }

    @Test
    fun mensajeRespeta600Caracteres() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Mensaje", valor.value, { valor.value = it }, 600) }
        regla.onNode(hasSetTextAction()).performTextInput("A".repeat(605))
        regla.runOnIdle { assertEquals("A".repeat(600), valor.value) }
    }

    @Test
    fun correoConservaArrobaYDominio() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Correo electrónico", valor.value, { valor.value = it }, 254) }
        regla.onNode(hasSetTextAction()).performTextInput("persona@ejemplo.cl")
        regla.runOnIdle { assertEquals("persona@ejemplo.cl", valor.value) }
    }

    @Test
    fun textoConservaAcentos() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Nombre", valor.value, { valor.value = it }, 60) }
        regla.onNode(hasSetTextAction()).performTextInput("Benjamín")
        regla.runOnIdle { assertEquals("Benjamín", valor.value) }
    }

    @Test
    fun telefonoConservaPrefijo() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Teléfono", valor.value, { valor.value = it }, 12) }
        regla.onNode(hasSetTextAction()).performTextInput("+56912345678")
        regla.runOnIdle { assertEquals("+56912345678", valor.value) }
    }

    @Test
    fun asuntoConservaEspaciosInternos() {
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Asunto", valor.value, { valor.value = it }, 80) }
        regla.onNode(hasSetTextAction()).performTextInput("Consulta de productos")
        regla.runOnIdle { assertEquals("Consulta de productos", valor.value) }
    }

    @Test
    fun campoPermiteBorrarTexto() {
        val valor = mutableStateOf("Texto previo")
        regla.setContent { CampoEntradaTexto("Título", valor.value, { valor.value = it }, 70) }
        regla.onNode(hasSetTextAction()).performTextClearance()
        regla.runOnIdle { assertEquals("", valor.value) }
    }

    @Test
    fun campoMuestraValidacionEspecifica() {
        regla.setContent { CampoEntradaTexto("Código", "", {}, 24, "Ingresa tu código de consulta.") }
        regla.onNodeWithText("Ingresa tu código de consulta.").assertIsDisplayed()
    }

    @Test
    fun campoQuitaErrorAlCorregir() {
        val error = mutableStateOf<String?>("Ingresa un título.")
        val valor = mutableStateOf("")
        regla.setContent { CampoEntradaTexto("Título", valor.value, { valor.value = it; error.value = null }, 70, error.value) }
        regla.onNodeWithText("Ingresa un título.").assertIsDisplayed()
        regla.onNode(hasSetTextAction()).performTextInput("Título correcto")
        regla.onNodeWithText("Ingresa un título.").assertDoesNotExist()
    }

    @Test
    fun campoSoloLecturaNoModificaValor() {
        val valor = mutableStateOf("Código original")
        regla.setContent { OutlinedTextField(valor.value, { valor.value = it }, readOnly = true) }
        regla.onNodeWithText("Código original").assertIsDisplayed()
        regla.runOnIdle { assertEquals("Código original", valor.value) }
    }

    @Test
    fun campoDeshabilitadoNoAceptaInteraccion() {
        regla.setContent { OutlinedTextField("En proceso", {}, enabled = false) }
        regla.onNodeWithText("En proceso").assertIsNotEnabled()
    }

    @Test
    fun errorVisibleConFuenteGrande() {
        regla.setContent { val densidad = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(densidad.density, 1.5f)) {
                CampoEntradaTexto("Correo", "", {}, 254, "Correo obligatorio.")
            }
        }
        regla.onNodeWithText("Correo obligatorio.").assertIsDisplayed()
    }

    @Test
    fun avisoExitoTieneSemanticaConfirmacion() {
        regla.setContent { MensajeFormulario("Guardado correctamente.", true) }
        regla.onNodeWithText("Guardado correctamente.").assertIsDisplayed()
        regla.onNodeWithContentDescription("Confirmación").assertExists()
    }

    @Test
    fun avisoErrorTieneSemanticaError() {
        regla.setContent { MensajeFormulario("No se pudo guardar el registro.", false) }
        regla.onNodeWithText("No se pudo guardar el registro.").assertIsDisplayed()
        regla.onNodeWithContentDescription("Error").assertExists()
    }

    @Test
    fun avisoRedNoSeConfundeConCampos() {
        regla.setContent { MensajeFormulario("No tienes conexión a la red.", false) }
        regla.onNodeWithText("No tienes conexión a la red.").assertIsDisplayed()
        regla.onNodeWithContentDescription("Error").assertExists()
    }

    @Test
    fun avisoTiempoAgotadoVisible() {
        regla.setContent { MensajeFormulario("Se agotó el tiempo de espera.", false) }
        regla.onNodeWithText("Se agotó el tiempo de espera.").assertIsDisplayed()
        regla.onNodeWithContentDescription("Error").assertExists()
    }

    @Test
    fun avisoVacioNoRenderizaError() {
        regla.setContent { MensajeFormulario("", false) }
        regla.onNodeWithContentDescription("Error").assertDoesNotExist()
    }

    @Test
    fun avisoSeActualizaDeErrorAExito() {
        val error = mutableStateOf(true)
        regla.setContent { MensajeFormulario(if (error.value) "No se pudo guardar." else "Guardado correctamente.", !error.value) }
        regla.onNodeWithContentDescription("Error").assertExists()
        regla.runOnIdle { error.value = false }
        regla.onNodeWithContentDescription("Confirmación").assertExists()
        regla.onNodeWithContentDescription("Error").assertDoesNotExist()
    }

    @Test
    fun favoritoInvitadoBloqueaCambio() {
        var pulsado = false
        regla.setContent { CompositionLocalProvider(LocalFavoriteAuthGate provides { true }) { BotonFavorito(false, { pulsado = true }) } }
        regla.onNodeWithContentDescription("Guardar en favoritos").performClick()
        regla.runOnIdle { assertFalse(pulsado) }
    }

    @Test
    fun favoritoAutenticadoPermiteCambio() {
        var pulsado = false
        regla.setContent { CompositionLocalProvider(LocalFavoriteAuthGate provides { false }) { BotonFavorito(false, { pulsado = true }) } }
        regla.onNodeWithContentDescription("Guardar en favoritos").performClick()
        regla.runOnIdle { assertTrue(pulsado) }
    }

    @Test
    fun favoritoCambiaDescripcionAccesible() {
        val favorito = mutableStateOf(false)
        regla.setContent { BotonFavorito(favorito.value, { favorito.value = !favorito.value }) }
        regla.onNodeWithContentDescription("Guardar en favoritos").performClick()
        regla.onNodeWithContentDescription("Quitar de favoritos").assertExists()
    }

    @Test
    fun favoritoPermiteQuitar() {
        val favorito = mutableStateOf(true)
        regla.setContent { BotonFavorito(favorito.value, { favorito.value = false }) }
        regla.onNodeWithContentDescription("Quitar de favoritos").performClick()
        regla.onNodeWithContentDescription("Guardar en favoritos").assertExists()
    }

    @Test
    fun filtroSeleccionadoExponeEstado() {
        regla.setContent { OpcionFiltro("Todos", true, {}) }
        regla.onNodeWithText("Todos").assertIsSelected()
    }

    @Test
    fun filtroNoSeleccionadoExponeEstado() {
        regla.setContent { OpcionFiltro("Videos", false, {}) }
        regla.onNodeWithText("Videos").assertIsNotSelected()
    }

    @Test
    fun filtroCambiaSeleccionAlPulsar() {
        val seleccionado = mutableStateOf(false)
        regla.setContent { OpcionFiltro("Cursos", seleccionado.value, { seleccionado.value = true }) }
        regla.onNodeWithText("Cursos").performClick().assertIsSelected()
    }

    @Test
    fun botonVideoAbreReproduccion() {
        var abierto = false
        regla.setContent { BotonReproducirVideo({ abierto = true }) }
        regla.onNodeWithContentDescription("Reproducir video").performClick()
        regla.runOnIdle { assertTrue(abierto) }
    }

    @Test
    fun botonPerfilEjecutaNavegacion() {
        var abierto = false
        regla.setContent { BotonPerfil("Editar perfil", { abierto = true }) }
        regla.onNodeWithText("Editar perfil").performClick()
        regla.runOnIdle { assertTrue(abierto) }
    }

    @Test
    fun invitadoPuedeSolicitarInicioDeSesion() {
        var ingreso = false
        regla.setContent { GuestLoginRequiredDialog({ ingreso = true }, {}) }
        regla.onNodeWithText("Iniciar sesión").performClick()
        regla.runOnIdle { assertTrue(ingreso) }
    }

    @Test
    fun invitadoPuedeCerrarDialogo() {
        var cerrado = false
        regla.setContent { GuestLoginRequiredDialog({}, { cerrado = true }) }
        regla.onNodeWithText("Continuar explorando").performClick()
        regla.runOnIdle { assertTrue(cerrado) }
    }

    @Test
    fun invitadoVeExplicacionDeNotificaciones() {
        regla.setContent { GuestLoginRequiredDialog({}, {}, GuestAccessReason.NOTIFICACIONES) }
        regla.onNodeWithText("Inicia sesión para ver tus notificaciones").assertIsDisplayed()
    }

    @Test
    fun avisoConexionPresentaCausaYAccion() {
        regla.setContent { AvisoConexion("Comprueba tu Wi-Fi.", false, {}) }
        regla.onNodeWithText("No se pudo obtener la información actualizada.").assertIsDisplayed()
        regla.onNodeWithText("Comprueba tu Wi-Fi.").assertIsDisplayed()
        regla.onNodeWithText("Reintentar").assertIsEnabled()
    }

    @Test
    fun reintentarEjecutaUnaSolicitud() {
        var solicitudes = 0
        regla.setContent { AvisoConexion("Servidor inaccesible.", false, { solicitudes++ }) }
        regla.onNodeWithText("Reintentar").performClick()
        regla.runOnIdle { assertEquals(1, solicitudes) }
    }

    @Test
    fun reintentarUsaTodoElAnchoDisponible() {
        regla.setContent {
            Box(Modifier.width(260.dp).testTag("contenedor")) {
                AvisoConexion("Comprueba tu Wi-Fi.", false, {})
            }
        }
        val anchoContenedor = regla.onNodeWithTag("contenedor").fetchSemanticsNode().boundsInRoot.width
        val anchoBoton = regla.onNodeWithText("Reintentar").fetchSemanticsNode().boundsInRoot.width
        assertEquals(anchoContenedor, anchoBoton, 2f)
    }

    @Test
    fun reintentarBloqueadoMuestraProgreso() {
        regla.setContent { AvisoConexion("Servidor inaccesible.", true, {}) }
        regla.onNodeWithText("Reintentar").assertIsNotEnabled()
        regla.onNode(SemanticsMatcher.keyIsDefined(SemanticsProperties.ProgressBarRangeInfo), useUnmergedTree = true).assertExists()
    }

    @Test
    fun reintentarRecuperaAccionTrasFallo() {
        val carga = mutableStateOf(true)
        regla.setContent { AvisoConexion("Tiempo agotado.", carga.value, {}) }
        regla.onNodeWithText("Reintentar").assertIsNotEnabled()
        regla.runOnIdle { carga.value = false }
        regla.onNodeWithText("Reintentar").assertIsEnabled()
    }

    @Test
    fun avisoCacheNoPresentaDatosComoActualizados() {
        regla.setContent { AvisoConexion("Sin red.", false, {}, informacionPrevia = true) }
        regla.onNodeWithText("Información sin actualizar.").assertIsDisplayed()
        regla.onNodeWithText("No se pudo obtener la información actualizada.").assertDoesNotExist()
    }

    @Test
    fun avisoConexionVisibleConFuenteGrande() {
        regla.setContent {
            val densidad = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(densidad.density, 1.5f)) {
                AvisoConexion("Comprueba tu Wi-Fi.", false, {})
            }
        }
        regla.onNodeWithText("Reintentar").assertIsDisplayed()
        regla.onNodeWithText("Comprueba tu Wi-Fi.").assertIsDisplayed()
    }

    @Test
    fun validacionCodigoNoMarcaFormatoIncompletoComoValido() {
        regla.setContent { CampoEntradaTexto("Código de consulta", "ABC123", {}, 24) }
        regla.onNodeWithContentDescription("Código de consulta válido", useUnmergedTree = true).assertDoesNotExist()
    }

    @Test
    fun validacionCodigoMarcaHexadecimalCompleto() {
        regla.setContent { CampoEntradaTexto("Código de consulta", "D3A0B2C4E6F819203A4B5C6D", {}, 24) }
        regla.onNodeWithContentDescription("Código de consulta válido", useUnmergedTree = true).assertExists()
    }

    @Test
    fun validacionCodigoRechazaCaracteresFueraDeHexadecimal() {
        regla.setContent { CampoEntradaTexto("Código de consulta", "Z".repeat(24), {}, 24) }
        regla.onNodeWithContentDescription("Código de consulta válido", useUnmergedTree = true).assertDoesNotExist()
    }

    @Test
    fun errorCampoTienePrioridadSobreIconoValido() {
        regla.setContent { CampoEntradaTexto("Título", "Título válido", {}, 70, "Ya existe un título.", valido = true) }
        regla.onNodeWithContentDescription("Error en Título", useUnmergedTree = true).assertExists()
        regla.onNodeWithContentDescription("Título válido", useUnmergedTree = true).assertDoesNotExist()
    }

    @Test
    fun textoValidacionAlineadoConCampo() {
        regla.setContent { CampoEntradaTexto("Título", "", {}, 70, "Ingresa un título.") }
        val campo = regla.onNode(hasSetTextAction()).fetchSemanticsNode().boundsInRoot
        val mensaje = regla.onNodeWithText("Ingresa un título.").fetchSemanticsNode().boundsInRoot
        assertEquals(campo.left, mensaje.left, 2f)
        assertTrue(mensaje.top >= campo.bottom - 2f)
    }

    @Test
    fun avisoRedNoMuestraConfirmacion() {
        regla.setContent { MensajeFormulario("No se pudo conectar con el servidor.", false) }
        regla.onNodeWithContentDescription("Confirmación", useUnmergedTree = true).assertDoesNotExist()
        regla.onNodeWithContentDescription("Error", useUnmergedTree = true).assertExists()
    }

    @Test
    fun operacionFallidaPermiteNuevoIntentoSinDuplicar() {
        val carga = mutableStateOf(false)
        var envios = 0
        regla.setContent { BotonAccion("Guardar", { envios++; carga.value = true }, procesando = carga.value) }
        regla.onNodeWithText("Guardar").performClick().assertIsNotEnabled()
        regla.runOnIdle { carga.value = false }
        regla.onNodeWithText("Guardar").performClick().assertIsNotEnabled()
        regla.runOnIdle { assertEquals(2, envios) }
    }

    @Test
    fun accionSecundariaSeRestableceDespuesDeGuardar() {
        val carga = mutableStateOf(true)
        regla.setContent { BotonAccion("Elegir video", {}, habilitado = !carga.value) }
        regla.onNodeWithText("Elegir video").assertIsNotEnabled()
        regla.runOnIdle { carga.value = false }
        regla.onNodeWithText("Elegir video").assertIsEnabled()
    }

    @Test
    fun preferenciasNotificacionesNoOfrecenAvisosDeFavoritos() {
        regla.setContent { PanelPreferenciasNotificaciones(true, true, {}, {}) }
        regla.onNodeWithText("Novedades del Atelier").assertIsDisplayed()
        regla.onNodeWithText("Contenido de mis intereses").assertIsDisplayed()
        regla.onNodeWithText("Favoritos", substring = true).assertDoesNotExist()
    }

    @Test
    fun invitadoVeMotivoDeValoracion() {
        regla.setContent { GuestLoginRequiredDialog({}, {}, GuestAccessReason.VALORACIONES) }
        regla.onNodeWithText("Inicia sesión para valorar contenido").assertIsDisplayed()
    }

    @Test
    fun invitadoVeMotivoDeFavoritos() {
        regla.setContent { GuestLoginRequiredDialog({}, {}, GuestAccessReason.FAVORITOS) }
        regla.onNodeWithText("Inicia sesión para guardar favoritos").assertIsDisplayed()
    }

    @Test
    fun accesoAutenticacionEjecutaRutaDeIngreso() {
        var ingreso = false
        regla.setContent { AccesoAutenticacion("Necesitas una cuenta.") { ingreso = true } }
        regla.onNodeWithText("Inicia sesión").performClick()
        regla.runOnIdle { assertTrue(ingreso) }
    }
}
