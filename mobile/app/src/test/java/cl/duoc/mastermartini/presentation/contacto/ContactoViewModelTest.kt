package cl.duoc.mastermartini.presentation.contacto

import cl.duoc.mastermartini.data.repository.ContactoRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.Runs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ContactoViewModelTest {
    @Test
    fun validaElCodigoAntesDeConsultar() {
        val repositorio = mockk<ContactoRepository>()
        val vista = ContactoViewModel(repositorio)

        vista.consultarCodigo("")
        assertEquals("Ingresa tu código de consulta.", vista.errorCodigo.value)
        vista.consultarCodigo("ABC")
        assertTrue(vista.errorCodigo.value.isNotBlank())
        assertEquals("", vista.errorSeguimiento.value)
        coVerify(exactly = 0) { repositorio.consultarCodigo(any()) }

        vista.limpiarSeguimiento()
        assertEquals("", vista.errorCodigo.value)
    }

    @Test
    fun noEnviaConsultasSinUnaCuentaActiva() = runTest {
        val repositorio = mockk<ContactoRepository>()
        val vista = ContactoViewModel(repositorio)
        var solicitudEnviada = false

        vista.enviar(0, "Consulta válida", "Necesito información sobre productos.", "Pastelería") {
            solicitudEnviada = true
        }

        assertEquals("Inicia sesión para guardar la consulta en tu historial.", vista.mensaje.value)
        assertFalse(solicitudEnviada)
        coVerify(exactly = 0) { repositorio.guardar(any(), any(), any(), any()) }
    }

    @Test
    fun validaLosDatosAntesDeEnviarUnaConsulta() = runTest {
        val repositorio = mockk<ContactoRepository>()
        val vista = ContactoViewModel(repositorio)

        vista.enviar(15, "Hola", "Necesito información sobre productos.", "Pastelería") {}
        assertEquals("El asunto debe tener entre 5 y 80 caracteres.", vista.mensaje.value)

        vista.enviar(15, "Consulta de productos", "Corto", "Pastelería") {}
        assertEquals("La consulta debe tener entre 10 y 600 caracteres.", vista.mensaje.value)
        coVerify(exactly = 0) { repositorio.guardar(any(), any(), any(), any()) }
    }

    @Test
    fun guardaUnaConsultaValidaConCorrutinas() = runTest {
        val repositorio = mockk<ContactoRepository>()
        coEvery {
            repositorio.guardar(15, "Consulta de productos", "Necesito información sobre productos.", "Pastelería")
        } just Runs
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))

        try {
            val vista = ContactoViewModel(repositorio)
            var solicitudEnviada = false

            vista.enviar(15, "  Consulta de productos  ", "Necesito información sobre productos.", "Pastelería") {
                solicitudEnviada = true
            }
            advanceUntilIdle()

            assertEquals("Tu consulta quedó guardada.", vista.mensaje.value)
            assertTrue(solicitudEnviada)
            coVerify(exactly = 1) {
                repositorio.guardar(15, "Consulta de productos", "Necesito información sobre productos.", "Pastelería")
            }
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun incorrectaNoConfirmaUnaConsultaCuandoLaApiFalla() = runTest {
        val repositorio = mockk<ContactoRepository>()
        coEvery { repositorio.guardar(any(), any(), any(), any()) } throws java.io.IOException("Sin conexión")
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))

        try {
            val vista = ContactoViewModel(repositorio)
            var guardado = false
            vista.enviar(15, "Consulta de productos", "Necesito información sobre productos.", "Pastelería") {
                guardado = true
            }
            advanceUntilIdle()

            assertFalse(guardado)
            assertEquals("No se pudo enviar la consulta. Inténtalo nuevamente.", vista.mensaje.value)
        } finally {
            Dispatchers.resetMain()
        }
    }
}
