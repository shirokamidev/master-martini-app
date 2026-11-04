package cl.duoc.mastermartini.data.repository

import android.content.Context
import cl.duoc.mastermartini.domain.model.UbicacionFavorita
import org.json.JSONArray
import org.json.JSONObject


class PuntoFavoritoRepository(private val context: Context) {
    init {
        context.getSharedPreferences("puntos_venta_favoritos", Context.MODE_PRIVATE)
            .edit().remove("usuario_0").apply()
    }

    private fun preferencias() = context.getSharedPreferences("puntos_venta_favoritos", Context.MODE_PRIVATE)

    fun obtener(usuarioId: Int): List<UbicacionFavorita> {
        if (usuarioId <= 0) return emptyList()
        val guardados = preferencias().getString("usuario_$usuarioId", "[]") ?: "[]"
        return try {
            val datos = JSONArray(guardados)
            (0 until datos.length()).map { indice ->
                val punto = datos.getJSONObject(indice)
                UbicacionFavorita(
                    nombre = punto.getString("nombre"), cadena = punto.getString("cadena"),
                    direccion = punto.getString("direccion"), comuna = punto.getString("comuna"),
                    latitud = punto.getDouble("latitud"), longitud = punto.getDouble("longitud"),
                    telefono = punto.optString("telefono"),
                    horario = punto.optString("horario").ifBlank {
                        cl.duoc.mastermartini.domain.model.HorarioLocalVenta.obtener(punto.optString("direccion"))
                    }
                )
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun cambiar(usuarioId: Int, punto: UbicacionFavorita): List<UbicacionFavorita> {
        if (usuarioId <= 0) return emptyList()
        val anteriores = obtener(usuarioId)
        val actuales = if (anteriores.any { it.clave == punto.clave }) {
            anteriores.filterNot { it.clave == punto.clave }
        } else {
            anteriores + punto
        }
        val json = JSONArray()
        actuales.forEach { local ->
            json.put(JSONObject().apply {
                put("nombre", local.nombre)
                put("cadena", local.cadena)
                put("direccion", local.direccion)
                put("comuna", local.comuna)
                put("latitud", local.latitud)
                put("longitud", local.longitud)
                put("telefono", local.telefono)
                put("horario", local.horario)
            })
        }
        preferencias().edit().putString("usuario_$usuarioId", json.toString()).apply()
        return actuales
    }
}
