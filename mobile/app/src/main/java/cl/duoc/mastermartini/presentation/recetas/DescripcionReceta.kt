package cl.duoc.mastermartini.presentation.recetas

import cl.duoc.mastermartini.data.local.room.DescripcionesRecetasIniciales
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity


object DescripcionReceta {
    fun obtener(receta: RecetaEntity): String {
        if (receta.descripcion.isNotBlank()) return receta.descripcion
        return DescripcionesRecetasIniciales.porTitulo[receta.titulo]
            ?: "La descripción de esta receta aún no está disponible."
    }
}
