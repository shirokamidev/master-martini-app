package cl.duoc.mastermartini.presentation.auth

import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.repository.UsuarioRepository
import cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
import io.mockk.coVerify
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test

class AutenticacionViewModelTest {
    @Test
    fun validaElCorreoAntesDeBuscarEnLaBase() {
        val repositorio = mockk<UsuarioRepository>()
        val preferencias = mockk<PreferenciasUsuario>()
        val vista = AutenticacionViewModel(repositorio, preferencias)
        vista.onLoginCorreoChange("correo-invalido")
        vista.onLoginClaveChange("una-clave")
        var ingresoCorrecto = false
        vista.iniciarSesion { ingresoCorrecto = true }
        assertEquals(MENSAJE_CAMPOS_PENDIENTES, vista.loginState.value.errorGeneral)
        assertFalse(ingresoCorrecto)
        coVerify(exactly = 0) { repositorio.buscarPorEmail(any()) }
    }

    @Test
    fun exigeContrasenaAntesDeIngresar() {
        val repositorio = mockk<UsuarioRepository>()
        val preferencias = mockk<PreferenciasUsuario>()
        val vista = AutenticacionViewModel(repositorio, preferencias)
        vista.onLoginCorreoChange("cliente@ejemplo.cl")
        vista.onLoginClaveChange("")
        vista.iniciarSesion { }
        assertEquals("Ingresa tu contraseña para continuar.", vista.loginState.value.errorClave)
        coVerify(exactly = 0) { repositorio.buscarPorEmail(any()) }
    }
}
