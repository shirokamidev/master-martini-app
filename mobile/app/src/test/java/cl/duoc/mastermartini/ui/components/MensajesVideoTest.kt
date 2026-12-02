package cl.duoc.mastermartini.ui.components

import androidx.media3.common.PlaybackException
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MensajesVideoTest {
    @Test
    fun diferenciaDecodificacionDeConexion() {
        assertTrue(mensajeErrorVideo(PlaybackException.ERROR_CODE_DECODING_FAILED).contains("decodificar"))
        assertTrue(mensajeErrorVideo(PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT).contains("tardando"))
    }

    @Test
    fun diferenciaErroresHttp() {
        assertTrue(mensajeErrorVideo(PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, 404).contains("ya no está disponible"))
        assertTrue(mensajeErrorVideo(PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, 403).contains("autorización"))
        assertTrue(mensajeErrorVideo(PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, 503).contains("temporalmente"))
    }
}
