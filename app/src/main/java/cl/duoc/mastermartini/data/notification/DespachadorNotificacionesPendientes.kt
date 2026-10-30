package cl.duoc.mastermartini.data.notification

import android.content.Context
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

class DespachadorNotificacionesPendientes(context: Context) {
    private val appContext = context.applicationContext
    private val database = BaseDatosAplicacion.obtener(appContext)
    private val preferences = PreferenciasUsuario(appContext)
    private val sender = EmisorNotificacionesLocales(appContext)

    suspend fun deliverForSession(usuarioId: Int) {
        if (usuarioId <= 0 || !sender.canShow()) return
        if (preferences.sesionActivaId.first() != usuarioId) return
        val pendientes = database.notificacionDao().pendientesSistema(usuarioId)
        val habilitados = mutableListOf<cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity>()
        for (aviso in pendientes) {
            val activada = when (aviso.tipo) {
                TipoNotificacion.INTERESES -> preferences.obtenerAvisosIntereses(usuarioId).first()
                TipoNotificacion.NOVEDADES -> preferences.obtenerAvisosNovedades(usuarioId).first()
                else -> true
            }
            if (activada) habilitados.add(aviso)
        }
        if (preferences.sesionActivaId.first() != usuarioId) return
        val avisosDeEstaSesion = database.notificacionDao().reservarNotificaciones(usuarioId, habilitados)
        for (aviso in avisosDeEstaSesion) {
            if (preferences.sesionActivaId.first() != usuarioId) return
            if (!sender.show(aviso.id, aviso.titulo, aviso.descripcion)) return
            delay(2300)
        }
    }
}
