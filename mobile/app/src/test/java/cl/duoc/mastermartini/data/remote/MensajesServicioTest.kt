package cl.duoc.mastermartini.data.remote

import java.net.ConnectException
import java.net.SocketTimeoutException
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import retrofit2.Response

class MensajesServicioTest {
    @Test
    fun distingueConexionDeTiempoDeEspera() {
        assertTrue(mensajeParaUsuario(ConnectException(), "Error").contains("conectar"))
        assertTrue(mensajeParaUsuario(SocketTimeoutException(), "Error").contains("tiempo de espera"))
    }

    @Test
    fun conservaValidacionDelServidor() {
        val respuesta = Response.error<Unit>(422, "{\"error\":\"El correo no es válido\"}".toResponseBody())
        assertEquals("El correo no es válido", respuesta.mensajeError("Error"))
    }

    @Test
    fun noMuestraDetallesInternosDeServidor() {
        val respuesta = Response.error<Unit>(500, "{\"error\":\"Error técnico\"}".toResponseBody())
        assertEquals("No se pudo completar la operación por un error del servidor.", respuesta.mensajeError("Error"))
    }
}
