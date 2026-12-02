package cl.duoc.mastermartini.data.remote

import android.content.Context
import android.net.ConnectivityManager
import android.util.Log
import java.io.IOException
import java.net.ConnectException
import java.net.NoRouteToHostException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLException
import retrofit2.HttpException

object MensajesServicio {
    private var contexto: Context? = null

    fun iniciar(context: Context) {
        contexto = context.applicationContext
    }

    fun sinRed(): Boolean {
        val aplicacion = contexto ?: return false
        val conexion = aplicacion.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        return conexion != null && conexion.activeNetwork == null
    }

    fun registrar(mensaje: String) {
        runCatching { Log.w("MasterMartiniRed", mensaje) }
    }
}

fun mensajeParaUsuario(error: Throwable, predeterminado: String): String {
    MensajesServicio.registrar("Operación fallida: ${error.javaClass.simpleName}")
    return when (error) {
        is ErrorServicio -> error.mensajeUsuario
        is HttpException -> error.response()?.mensajeError(predeterminado) ?: predeterminado
        is SSLException -> "No se pudo establecer una conexión segura con el servidor."
        is IOException -> {
            if (MensajesServicio.sinRed()) {
                "No tienes conexión a la red. Comprueba tu Wi-Fi."
            } else when (error) {
                is SocketTimeoutException -> "Se agotó el tiempo de espera. Comprueba la conexión e inténtalo nuevamente."
                is ConnectException, is NoRouteToHostException -> "No se pudo conectar con el servidor. Comprueba que esté disponible."
                is UnknownHostException -> "No se pudo localizar el servidor. Comprueba la dirección y la conexión."
                else -> predeterminado
            }
        }
        else -> predeterminado
    }
}
