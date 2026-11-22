package cl.duoc.mastermartini.data.local.datastore

import cl.duoc.mastermartini.data.remote.ErrorServicio
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


private val Context.userDataStore: DataStore<Preferences> by preferencesDataStore(name = "master_martini_preferences")

class PreferenciasUsuario(private val context: Context) {

    private val dataStore: DataStore<Preferences> = context.userDataStore

    companion object {
        val KEY_SESION_ACTIVA_ID = intPreferencesKey("sesion_activa_usuario_id")
        val KEY_SESION_EXPIRA = longPreferencesKey("sesion_expira_en")
        val KEY_SESION_INTERNA = booleanPreferencesKey("sesion_cuenta_interna")
        const val DURACION_SESION = 30 * 60 * 1000L
        val KEY_DATOS_BASE_INICIALIZADOS = booleanPreferencesKey("datos_base_inicializados")
    }

    val datosBaseInicializados: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[KEY_DATOS_BASE_INICIALIZADOS] ?: false
    }

    suspend fun marcarDatosBaseInicializados() {
        dataStore.edit { preferences ->
            preferences[KEY_DATOS_BASE_INICIALIZADOS] = true
        }
    }

    val sesionActivaId: Flow<Int> = dataStore.data.map { preferences ->
        val usuario = preferences[KEY_SESION_ACTIVA_ID] ?: -1
        val vencimiento = preferences[KEY_SESION_EXPIRA] ?: 0L
        val interna = preferences[KEY_SESION_INTERNA] ?: false
        if (usuario > 0 && interna && (vencimiento == 0L || System.currentTimeMillis() >= vencimiento)) -1 else usuario
    }

    suspend fun cerrarSesionSiVencio(): Boolean {
        val preferencias = dataStore.data.first()
        val usuario = preferencias[KEY_SESION_ACTIVA_ID] ?: -1
        val vencimiento = preferencias[KEY_SESION_EXPIRA] ?: 0L
        val interna = preferencias[KEY_SESION_INTERNA] ?: false
        if (usuario > 0 && interna && (vencimiento == 0L || System.currentTimeMillis() >= vencimiento)) {
            guardarSesionActivaId(-1)
            return true
        }
        return false
    }

    suspend fun guardarSesionActivaId(id: Int, tipoCuenta: String? = null) {
        val interna = id > 0 && cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(tipoCuenta)
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            TokenSesion.guardar(context, if (id > 0) cl.duoc.mastermartini.data.remote.RetrofitInstance.token else null)
        }
        dataStore.edit { preferences ->
            preferences[KEY_SESION_ACTIVA_ID] = id
            preferences[KEY_SESION_INTERNA] = interna
            preferences[KEY_SESION_EXPIRA] = if (interna) System.currentTimeMillis() + DURACION_SESION else 0L
        }
    }

    suspend fun verificarRolSesion(id: Int, tipoCuenta: String) {
        val interna = cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(tipoCuenta)
        dataStore.edit { preferences ->
            if (preferences[KEY_SESION_ACTIVA_ID] != id || id <= 0) return@edit
            val reglaAnterior = preferences[KEY_SESION_INTERNA]
            if (reglaAnterior != interna) {
                preferences[KEY_SESION_INTERNA] = interna
                preferences[KEY_SESION_EXPIRA] = if (interna) {
                    (preferences[KEY_SESION_EXPIRA] ?: 0L).takeIf { it > 0L }
                        ?: (System.currentTimeMillis() + DURACION_SESION)
                } else 0L
            }
        }
    }

    suspend fun registrarActividadSesion() {
        val ahora = System.currentTimeMillis()
        dataStore.edit { preferencias ->
            val usuarioId = preferencias[KEY_SESION_ACTIVA_ID] ?: -1
            val vencimiento = preferencias[KEY_SESION_EXPIRA] ?: 0L
            if (usuarioId > 0 && preferencias[KEY_SESION_INTERNA] == true && ahora < vencimiento && vencimiento - ahora < DURACION_SESION - 10_000L) {
                preferencias[KEY_SESION_EXPIRA] = ahora + DURACION_SESION
            }
        }
    }

    fun obtenerEscalaFuente(usuarioId: Int): Flow<Float> = dataStore.data.map { preferences ->
        preferences[floatPreferencesKey("font_scale_$usuarioId")] ?: 1.0f
    }

    suspend fun guardarEscalaFuente(usuarioId: Int, scale: Float) {
        dataStore.edit { preferences ->
            preferences[floatPreferencesKey("font_scale_$usuarioId")] = scale
        }
    }

    fun obtenerAltoContraste(usuarioId: Int): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[booleanPreferencesKey("high_contrast_$usuarioId")] ?: false
    }

    suspend fun guardarAltoContraste(usuarioId: Int, enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[booleanPreferencesKey("high_contrast_$usuarioId")] = enabled
        }
    }

    fun obtenerNotificaciones(usuarioId: Int): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[booleanPreferencesKey("notificaciones_$usuarioId")] ?: true
    }

    suspend fun guardarNotificaciones(usuarioId: Int, enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[booleanPreferencesKey("notificaciones_$usuarioId")] = enabled
        }
    }

    fun obtenerAvisosFavoritos(usuarioId: Int): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[booleanPreferencesKey("notifications_favorites_$usuarioId")] ?: true
    }

    fun obtenerAvisosNovedades(usuarioId: Int): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[booleanPreferencesKey("notifications_news_$usuarioId")] ?: true
    }

    fun obtenerAvisosIntereses(usuarioId: Int): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[booleanPreferencesKey("notifications_interests_$usuarioId")] ?: true
    }

    suspend fun sincronizarAvisos(usuarioId: Int) {
        if (usuarioId <= 0) return
        val correo = cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion.obtener(context)
            .usuarioDao().obtenerPorId(usuarioId)?.email ?: return
        val remoto = cl.duoc.mastermartini.data.repository.RecursosRemotos()
        val registro = remoto.listar("preferencias").firstOrNull {
            it.get("usuarioId")?.takeUnless { valor -> valor.isJsonNull }?.asString.equals(correo, ignoreCase = true)
        }
        dataStore.edit {
            it[booleanPreferencesKey("notifications_favorites_$usuarioId")] = registro?.get("avisosFavoritos")?.takeUnless { valor -> valor.isJsonNull }?.asBoolean ?: true
            it[booleanPreferencesKey("notifications_news_$usuarioId")] = registro?.get("avisosNovedades")?.takeUnless { valor -> valor.isJsonNull }?.asBoolean ?: true
            it[booleanPreferencesKey("notifications_interests_$usuarioId")] = registro?.get("avisosIntereses")?.takeUnless { valor -> valor.isJsonNull }?.asBoolean ?: true
        }
    }

    private suspend fun guardarAvisoRemoto(usuarioId: Int, campo: String, enabled: Boolean) {
        val correo = cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion.obtener(context)
            .usuarioDao().obtenerPorId(usuarioId)?.email ?: throw ErrorServicio("No se encontró el usuario.")
        val remoto = cl.duoc.mastermartini.data.repository.RecursosRemotos()
        val anterior = remoto.listar("preferencias").firstOrNull {
            it.get("usuarioId")?.takeUnless { valor -> valor.isJsonNull }?.asString.equals(correo, ignoreCase = true)
        }
        val datos = com.google.gson.JsonObject().apply {
            addProperty("usuarioId", correo)
            addProperty("avisosFavoritos", anterior?.get("avisosFavoritos")?.takeUnless { valor -> valor.isJsonNull }?.asBoolean ?: true)
            addProperty("avisosNovedades", anterior?.get("avisosNovedades")?.takeUnless { valor -> valor.isJsonNull }?.asBoolean ?: true)
            addProperty("avisosIntereses", anterior?.get("avisosIntereses")?.takeUnless { valor -> valor.isJsonNull }?.asBoolean ?: true)
            addProperty(campo, enabled)
        }
        remoto.guardar("preferencias", datos, anterior?.get("id")?.asString)
    }

    suspend fun guardarAvisosFavoritos(usuarioId: Int, enabled: Boolean) {
        if (usuarioId <= 0) return
        guardarAvisoRemoto(usuarioId, "avisosFavoritos", enabled)
        dataStore.edit { it[booleanPreferencesKey("notifications_favorites_$usuarioId")] = enabled }
    }

    suspend fun guardarAvisosNovedades(usuarioId: Int, enabled: Boolean) {
        if (usuarioId <= 0) return
        guardarAvisoRemoto(usuarioId, "avisosNovedades", enabled)
        dataStore.edit { it[booleanPreferencesKey("notifications_news_$usuarioId")] = enabled }
    }

    suspend fun guardarAvisosIntereses(usuarioId: Int, enabled: Boolean) {
        if (usuarioId <= 0) return
        guardarAvisoRemoto(usuarioId, "avisosIntereses", enabled)
        dataStore.edit { it[booleanPreferencesKey("notifications_interests_$usuarioId")] = enabled }
    }

    fun obtenerVibracion(usuarioId: Int): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[booleanPreferencesKey("vibracion_$usuarioId")] ?: true
    }

    suspend fun guardarVibracion(usuarioId: Int, enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[booleanPreferencesKey("vibracion_$usuarioId")] = enabled
        }
    }

    fun obtenerFotoPerfil(usuarioId: Int): Flow<String> = dataStore.data.map { preferences ->
        preferences[stringPreferencesKey("foto_perfil_$usuarioId")] ?: ""
    }

    suspend fun guardarFotoPerfil(usuarioId: Int, uri: String) {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey("foto_perfil_$usuarioId")] = uri
        }
    }

    suspend fun restablecerAccesibilidad(usuarioId: Int) {
        dataStore.edit { preferences ->
            preferences[floatPreferencesKey("font_scale_$usuarioId")] = 1f
            preferences[booleanPreferencesKey("high_contrast_$usuarioId")] = false
            preferences[booleanPreferencesKey("vibracion_$usuarioId")] = true
        }
    }

    val limitadorAcceso by lazy { cl.duoc.mastermartini.data.repository.LimitadorAccesoLocal(context) }

    val fontScale: Flow<Float> get() = obtenerEscalaFuente(0)
    val altoContraste: Flow<Boolean> get() = obtenerAltoContraste(0)
    val notificaciones: Flow<Boolean> get() = obtenerNotificaciones(0)

    suspend fun guardarEscalaFuente(scale: Float) = guardarEscalaFuente(0, scale)
    suspend fun setAltoContraste(enabled: Boolean) = guardarAltoContraste(0, enabled)
    suspend fun guardarNotificaciones(enabled: Boolean) = guardarNotificaciones(0, enabled)

    suspend fun limpiarCuenta(usuarioId: Int) {
        dataStore.edit { preferencias ->
            preferencias.remove(floatPreferencesKey("font_scale_$usuarioId"))
            preferencias.remove(booleanPreferencesKey("high_contrast_$usuarioId"))
            preferencias.remove(booleanPreferencesKey("notificaciones_$usuarioId"))
            preferencias.remove(booleanPreferencesKey("notifications_favorites_$usuarioId"))
            preferencias.remove(booleanPreferencesKey("notifications_news_$usuarioId"))
            preferencias.remove(booleanPreferencesKey("notifications_interests_$usuarioId"))
            preferencias.remove(booleanPreferencesKey("vibracion_$usuarioId"))
            preferencias.remove(stringPreferencesKey("foto_perfil_$usuarioId"))
        }
    }

    suspend fun limpiarPreferencias() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
