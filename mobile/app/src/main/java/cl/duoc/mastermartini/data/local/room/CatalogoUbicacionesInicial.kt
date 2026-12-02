package cl.duoc.mastermartini.data.local.room

import cl.duoc.mastermartini.data.local.room.entity.ComunaEntity
import cl.duoc.mastermartini.data.local.room.entity.RegionEntity
import cl.duoc.mastermartini.domain.model.UbicacionesLocales

object CatalogoUbicacionesInicial {
    fun regiones(): List<RegionEntity> {
        return UbicacionesLocales.regiones.mapIndexed { indice, nombre ->
            RegionEntity(id = indice + 1, nombre = nombre)
        }
    }

    fun comunas(): List<ComunaEntity> {
        val resultado = mutableListOf<ComunaEntity>()
        var idComuna = 1
        UbicacionesLocales.regiones.forEachIndexed { indice, region ->
            UbicacionesLocales.comunasSugeridas(region).forEach { nombre ->
                resultado.add(ComunaEntity(id = idComuna, regionId = indice + 1, nombre = nombre))
                idComuna++
            }
        }
        return resultado
    }
}
