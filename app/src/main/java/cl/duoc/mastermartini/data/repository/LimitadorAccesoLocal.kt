package cl.duoc.mastermartini.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.security.MessageDigest
import kotlinx.coroutines.flow.first


private val Context.loginAttemptStore by preferencesDataStore(name = "login_attempts")

class LimitadorAccesoLocal(context: Context) {
    private val almacen = context.applicationContext.loginAttemptStore

    private fun identificador(correo: String): String {
        val resumen = MessageDigest.getInstance("SHA-256")
            .digest(correo.trim().lowercase().toByteArray(Charsets.UTF_8))
        return resumen.joinToString("") { "%02x".format(it) }
    }

    suspend fun puedeIntentar(correo: String): Boolean {
        val identificador = identificador(correo)
        val hasta = almacen.data.first()[longPreferencesKey("bloqueado_$identificador")] ?: 0L
        return System.currentTimeMillis() >= hasta
    }

    suspend fun fallo(correo: String) {
        val identificador = identificador(correo)
        almacen.edit { valores ->
            val intentos = intPreferencesKey("intentos_$identificador")
            val hasta = longPreferencesKey("bloqueado_$identificador")
            val actuales = (valores[intentos] ?: 0) + 1
            if (actuales >= 5) {
                valores[hasta] = System.currentTimeMillis() + 10 * 60 * 1000L
                valores[intentos] = 0
            } else {
                valores[intentos] = actuales
            }
        }
    }

    suspend fun exito(correo: String) {
        val identificador = identificador(correo)
        almacen.edit { valores ->
            valores.remove(intPreferencesKey("intentos_$identificador"))
            valores.remove(longPreferencesKey("bloqueado_$identificador"))
        }
    }
}
