package cl.duoc.mastermartini.data.remote

import com.google.gson.Gson
import com.google.gson.JsonParseException
import retrofit2.Response

data class ErrorRespuesta(val error: String?)

fun Response<*>.mensajeError(mensajePredeterminado: String): String {
    val estado = code()
    val cuerpo = errorBody()?.string()
    var mensaje: String? = null
    if (!cuerpo.isNullOrBlank()) {
        try {
            mensaje = Gson().fromJson(cuerpo, ErrorRespuesta::class.java)?.error
        } catch (error: JsonParseException) {
            MensajesServicio.registrar("Respuesta de error sin formato reconocido: HTTP $estado")
        }
    }
    val mensajeSeguro = mensaje?.takeIf { it.isNotBlank() && it.length <= 300 }
    return when (estado) {
        401 -> "Tu sesión ha expirado o necesitas iniciar sesión nuevamente."
        403 -> mensajeSeguro?.takeIf { it.startsWith("Tu cuenta") } ?: "No tienes permisos para realizar esta operación."
        400, 404, 409, 413, 415, 422 -> {
            if (mensajeSeguro != null && mensajeSeguro !in listOf("Bad Request", "Not Found", "Conflict", "Payload Too Large", "Unsupported Media Type", "Unprocessable Entity", "Unprocessable Content")) {
                mensajeSeguro
            } else when (estado) {
                400 -> "Los datos de la solicitud no son válidos."
                404 -> "No se encontró la información solicitada."
                409 -> "La operación genera un conflicto con los datos existentes."
                413 -> "El archivo supera el tamaño permitido."
                415 -> "El formato del archivo no está permitido."
                else -> "Revisa los datos ingresados."
            }
        }
        429 -> "Demasiados intentos. Inténtalo nuevamente más tarde."
        502, 503 -> "El servicio no está disponible temporalmente."
        504 -> "El servicio tardó demasiado en responder."
        in 500..599 -> "No se pudo completar la operación por un error del servidor."
        else -> mensajePredeterminado
    }
}
