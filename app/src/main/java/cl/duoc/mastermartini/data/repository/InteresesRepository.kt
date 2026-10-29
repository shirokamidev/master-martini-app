package cl.duoc.mastermartini.data.repository

import android.content.Context
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class InteresesRepository(context: Context) {
    private val dao = BaseDatosAplicacion.obtener(context.applicationContext).interesesDao()

    val disponibles: Flow<List<String>> = dao.observarDisponibles().map { intereses ->
        intereses.map { it.nombre }.distinctBy { it.lowercase() }.sortedBy { it.lowercase() }
    }
}
