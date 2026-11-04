package cl.duoc.mastermartini.domain.model

import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity


object ResumenValoracionContenido {
    fun promedio(tipo: String, contenidoId: Int, valoraciones: List<ValoracionContenidoEntity>): Float {
        val puntuaciones = valoraciones.filter { it.tipo == tipo && it.contenidoId == contenidoId && it.puntuacion in 1..5 }
        return if (puntuaciones.isEmpty()) 0f else puntuaciones.map { it.puntuacion }.average().toFloat()
    }

    fun cantidad(tipo: String, contenidoId: Int, valoraciones: List<ValoracionContenidoEntity>): Int =
        valoraciones.count { it.tipo == tipo && it.contenidoId == contenidoId && it.puntuacion in 1..5 }

    fun reacciones(videoId: Int, valoraciones: List<ValoracionContenidoEntity>, puntuacion: Int): Int =
        valoraciones.count { it.tipo == "VIDEO" && it.contenidoId == videoId && it.puntuacion == puntuacion }
}
