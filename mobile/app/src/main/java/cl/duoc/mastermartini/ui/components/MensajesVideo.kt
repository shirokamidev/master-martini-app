package cl.duoc.mastermartini.ui.components

import androidx.media3.common.PlaybackException
import cl.duoc.mastermartini.data.remote.MensajesServicio

fun mensajeErrorVideo(codigo: Int, estadoHttp: Int? = null): String {
    if (estadoHttp != null) {
        return when (estadoHttp) {
            401 -> "Inicia sesión para visualizar este video."
            403 -> "No tienes autorización para visualizar este video."
            404, 410 -> "El video solicitado ya no está disponible."
            416 -> "No se pudo acceder a la posición solicitada del video."
            429 -> "Hay demasiadas solicitudes de video. Inténtalo más tarde."
            502, 503, 504 -> "El servicio de videos no está disponible temporalmente."
            in 500..599 -> "El servidor no pudo entregar el video. Inténtalo más tarde."
            else -> "El servidor rechazó la solicitud del video."
        }
    }
    return when (codigo) {
        PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED -> {
            if (MensajesServicio.sinRed()) {
                "No tienes conexión a la red. Comprueba tu Wi-Fi."
            } else {
                "No se pudo conectar con el servicio de videos. Comprueba la red y el servidor."
            }
        }
        PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT -> "El video está tardando demasiado en cargar. Inténtalo nuevamente."
        PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND -> "El archivo de video ya no está disponible."
        PlaybackException.ERROR_CODE_IO_NO_PERMISSION -> "No tienes permiso para leer este archivo de video."
        PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED -> "La conexión de video necesita una dirección HTTPS permitida."
        PlaybackException.ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE -> "No se pudo acceder a la posición solicitada del video."
        PlaybackException.ERROR_CODE_DECODING_FAILED -> "Tu dispositivo no pudo decodificar el video. Prueba con un archivo MP4 H.264."
        PlaybackException.ERROR_CODE_DECODER_INIT_FAILED, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED -> "No se pudo iniciar el decodificador de video del dispositivo."
        PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED, PlaybackException.ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES,
        PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED -> "El formato o la resolución del video no son compatibles con este dispositivo."
        PlaybackException.ERROR_CODE_PARSING_CONTAINER_MALFORMED -> "El archivo de video está dañado o incompleto."
        PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE -> "El servidor no entregó un archivo de video válido."
        PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS -> "El servidor rechazó la solicitud del video."
        PlaybackException.ERROR_CODE_IO_UNSPECIFIED -> "Se interrumpió la lectura del video. Comprueba la conexión o el archivo."
        PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED -> "No se pudo reproducir el audio del video en este dispositivo."
        else -> "La reproducción se detuvo por un error no identificado. Inténtalo nuevamente."
    }
}
