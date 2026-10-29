package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.domain.model.DistanciaRuta
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale
import kotlin.math.roundToInt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject


class DistanciasRutaRepository {
    suspend fun calcularDistancias(
        latitudOrigen: Double,
        longitudOrigen: Double,
        destinos: List<Pair<Double, Double>>
    ): Map<Int, DistanciaRuta> = withContext(Dispatchers.IO) {
        if (destinos.isEmpty()) return@withContext emptyMap()
        val coordenadas = (listOf(Pair(latitudOrigen, longitudOrigen)) + destinos)
            .joinToString(";") { coordenada ->
                String.format(Locale.US, "%.6f,%.6f", coordenada.second, coordenada.first)
            }
        val direccion = "https://router.project-osrm.org/table/v1/driving/" +
            coordenadas + "?sources=0&annotations=distance,duration"
        var conexion: HttpURLConnection? = null
        try {
            conexion = URL(direccion).openConnection() as HttpURLConnection
            conexion.requestMethod = "GET"
            conexion.connectTimeout = 6000
            conexion.readTimeout = 6000
            conexion.setRequestProperty("User-Agent", "MasterMartiniChile/1.0 (educational-app)")
            if (conexion.responseCode != HttpURLConnection.HTTP_OK) return@withContext emptyMap()
            val respuesta = conexion.inputStream.bufferedReader().use { it.readText() }
            val resultado = JSONObject(respuesta)
            if (resultado.optString("code") != "Ok") return@withContext emptyMap()
            val distancias = resultado.optJSONArray("distances")?.optJSONArray(0)
                ?: return@withContext emptyMap()
            val duraciones = resultado.optJSONArray("durations")?.optJSONArray(0)
                ?: return@withContext emptyMap()
            val rutas = mutableMapOf<Int, DistanciaRuta>()
            destinos.indices.forEach { indice ->
                val posicion = indice + 1
                if (!distancias.isNull(posicion) && !duraciones.isNull(posicion)) {
                    val metros = distancias.optDouble(posicion, -1.0)
                    val segundos = duraciones.optDouble(posicion, -1.0)
                    if (metros >= 0 && segundos >= 0) {
                        rutas[indice] = DistanciaRuta(
                            kilometros = metros / 1000.0,
                            minutos = (segundos / 60.0).roundToInt().coerceAtLeast(1)
                        )
                    }
                }
            }
            rutas
        } catch (excepcion: Exception) {
            emptyMap()
        } finally {
            conexion?.disconnect()
        }
    }
}
