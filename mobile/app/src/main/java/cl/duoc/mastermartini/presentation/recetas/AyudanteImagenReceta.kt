package cl.duoc.mastermartini.presentation.recetas

import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity


object AyudanteImagenReceta {
    const val URL_CROISSANT = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1400&q=85"
    const val URL_SELVA_NEGRA = "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1400&q=85"
    const val URL_BOMBONES = "https://images.unsplash.com/photo-1548907040-4baa42d10919?w=1400&q=85"
    const val URL_GELATO = "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1400&q=85"

    fun obtenerImagenReceta(receta: RecetaEntity): String {
        if (receta.imagenUri.isNotBlank()) return receta.imagenUri
        return when {
            receta.id == 1 ||
            receta.titulo.contains("Croissant", ignoreCase = true) ||
            receta.categoria.contains("Hojaldre", ignoreCase = true) ||
            receta.categoria.contains("Panader", ignoreCase = true) -> URL_CROISSANT

            receta.id == 2 ||
            receta.titulo.contains("Selva Negra", ignoreCase = true) ||
            receta.titulo.contains("Torta", ignoreCase = true) ||
            receta.categoria.contains("Pasteler", ignoreCase = true) -> URL_SELVA_NEGRA

            receta.id == 3 ||
            receta.titulo.contains("Bombones", ignoreCase = true) ||
            receta.titulo.contains("Ganache", ignoreCase = true) ||
            receta.categoria.contains("Chocolate", ignoreCase = true) -> URL_BOMBONES

            receta.id == 4 ||
            receta.titulo.contains("Gelato", ignoreCase = true) ||
            receta.titulo.contains("Helado", ignoreCase = true) ||
            receta.categoria.contains("Gelat", ignoreCase = true) -> URL_GELATO

            else -> URL_CROISSANT
        }
    }
}
