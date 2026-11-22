package cl.duoc.mastermartini.data.local.room

import android.content.Context
import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.entity.RolEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal object InicializadorDatos {

    private val mutex = Mutex()

    suspend fun cargar(database: BaseDatosAplicacion, context: Context) {
        mutex.withLock {
            val preferencias = PreferenciasUsuario(context.applicationContext)
            if (preferencias.datosBaseInicializados.first()) {
                return@withLock
            }
            database.withTransaction {
                val ubicacionesDao = database.ubicacionesDao()
                if (ubicacionesDao.contarRegiones() < 16 || ubicacionesDao.contarComunas() < 346) {
                    ubicacionesDao.guardarRegiones(CatalogoUbicacionesInicial.regiones())
                    ubicacionesDao.guardarComunas(CatalogoUbicacionesInicial.comunas())
                }
                database.rolesDao().insertar(
                    listOf(
                        RolEntity(1, "ADMIN", "Administrador"),
                        RolEntity(2, "MARKETING", "Marketing"),
                        RolEntity(3, "CHEF_INTERNO", "Chef interno"),
                        RolEntity(4, "PERSONA", "Persona natural"),
                        RolEntity(5, "EMPRESA", "Empresa")
                    )
                )
            }
            preferencias.marcarDatosBaseInicializados()
        }
    }
}
