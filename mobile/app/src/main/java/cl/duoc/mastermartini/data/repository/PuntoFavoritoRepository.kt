package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import android.content.Context
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.domain.model.HorarioLocalVenta
import cl.duoc.mastermartini.domain.model.UbicacionFavorita
import com.google.gson.JsonObject
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class PuntoFavoritoRepository(context: Context, private val remoto: RecursosRemotos = RecursosRemotos()) {
    private val usuarios = BaseDatosAplicacion.obtener(context.applicationContext).usuarioDao()

    suspend fun obtener(usuarioId: Int): List<UbicacionFavorita> = mutex.withLock {
        if (usuarioId <= 0) return@withLock emptyList()
        val correo = usuarios.obtenerPorId(usuarioId)?.email ?: return@withLock emptyList()
        cargar(correo)
    }

    suspend fun cambiar(usuarioId: Int, punto: UbicacionFavorita): List<UbicacionFavorita> = mutex.withLock {
        if (usuarioId <= 0) return@withLock emptyList()
        val correo = usuarios.obtenerPorId(usuarioId)?.email ?: throw ErrorServicio("No se encontró el usuario.")
        val registro = remoto.listar("puntos-venta").firstOrNull {
            it.texto("nombre") == punto.nombre && it.texto("direccion") == punto.direccion
        } ?: throw ErrorServicio("No se encontró el punto de venta en el servidor.")
        val id = registro.idMongo()
        val anterior = favoritos(correo).firstOrNull { it.texto("contenidoId") == id }

        if (anterior == null) {
            val datos = JsonObject().apply {
                addProperty("usuarioId", correo)
                addProperty("tipo", "PUNTO_VENTA")
                addProperty("contenidoId", id)
            }
            remoto.guardar("favoritos", datos)
        } else {
            remoto.eliminar("favoritos", anterior.idMongo())
        }

        cargar(correo)
    }

    private suspend fun favoritos(correo: String): List<JsonObject> {
        return remoto.listar("favoritos").filter {
            it.texto("usuarioId").equals(correo, ignoreCase = true) &&
                it.texto("tipo") in listOf("PUNTO", "PUNTO_VENTA")
        }
    }

    private suspend fun cargar(correo: String): List<UbicacionFavorita> {
        val ids = favoritos(correo).map { it.texto("contenidoId") }.toSet()
        val puntos = remoto.listar("puntos-venta")
        return puntos.filter { it.idMongo() in ids }.map { punto ->
            val nombre = punto.texto("nombre")
            val direccion = punto.texto("direccion")
            UbicacionFavorita(
                nombre = nombre,
                cadena = cadena(nombre),
                direccion = direccion,
                comuna = punto.texto("comuna"),
                latitud = punto.texto("latitud").toDouble(),
                longitud = punto.texto("longitud").toDouble(),
                telefono = punto.texto("telefono"),
                horario = HorarioLocalVenta.obtener(direccion)
            )
        }
    }

    private fun cadena(nombre: String): String {
        return when {
            nombre.startsWith("Express de Líder") -> "Supermercado Líder"
            nombre.startsWith("Supermercado Santa Isabel") -> "Supermercado Santa Isabel"
            nombre.startsWith("Supermercado Unimarc") -> "Supermercado Unimarc"
            nombre.startsWith("Master Martini Chile") -> "Distribuidor Central"
            nombre.startsWith("Cherry Chile") -> "Distribuidor Oficial"
            nombre.startsWith("Comercial Castro") -> "Distribuidor Mayorista"
            else -> "Punto de venta"
        }
    }

    companion object {
        private val mutex = Mutex()
    }
}
