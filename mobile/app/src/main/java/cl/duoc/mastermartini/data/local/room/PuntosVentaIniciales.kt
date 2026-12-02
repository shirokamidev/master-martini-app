package cl.duoc.mastermartini.data.local.room

import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import cl.duoc.mastermartini.domain.model.UbicacionesLocales


object PuntosVentaIniciales {
    fun obtener(): List<PuntoVentaEntity> {
        return listOf(
            PuntoVentaEntity(
                id = 1, empresaId = null, nombre = "Express de Líder Manuel Montt",
                direccion = "Av. Manuel Montt 80", comunaId = UbicacionesLocales.idComuna("Providencia"),
                latitud = -33.42935, longitud = -70.61973, telefono = "600 600 9191"
            ),
            PuntoVentaEntity(
                id = 2, empresaId = null, nombre = "Express de Líder Nueva Providencia",
                direccion = "Av. Nueva Providencia 2249", comunaId = UbicacionesLocales.idComuna("Providencia"),
                latitud = -33.42282, longitud = -70.60853, telefono = "600 600 9191"
            ),
            PuntoVentaEntity(
                id = 3, empresaId = null, nombre = "Supermercado Santa Isabel Portugal",
                direccion = "Portugal 112", comunaId = UbicacionesLocales.idComuna("Santiago"),
                latitud = -33.4435, longitud = -70.6385, telefono = "600 400 3000"
            ),
            PuntoVentaEntity(
                id = 4, empresaId = null, nombre = "Supermercado Santa Isabel Bustamante",
                direccion = "Av. Vicuña Mackenna 1048", comunaId = UbicacionesLocales.idComuna("Ñuñoa"),
                latitud = -33.4551439, longitud = -70.6297232, telefono = "600 400 3000"
            ),
            PuntoVentaEntity(
                id = 5, empresaId = null, nombre = "Supermercado Unimarc Manuel Montt",
                direccion = "Av. Manuel Montt 1097", comunaId = UbicacionesLocales.idComuna("Providencia"),
                latitud = -33.4379894, longitud = -70.6159936, telefono = "600 600 0025"
            ),
            PuntoVentaEntity(
                id = 6, empresaId = null, nombre = "Supermercado Unimarc Diego Portales",
                direccion = "Av. Portugal 56", comunaId = UbicacionesLocales.idComuna("Santiago"),
                latitud = -33.44093, longitud = -70.63964, telefono = "600 600 0025"
            ),
            PuntoVentaEntity(
                id = 7, empresaId = null, nombre = "Master Martini Chile (Casa Matriz)",
                direccion = "Av. Américo Vespucio 1385, Módulo 3", comunaId = UbicacionesLocales.idComuna("Quilicura"),
                latitud = -33.3921, longitud = -70.7380, telefono = "+56 2 26611700"
            ),
            PuntoVentaEntity(
                id = 8, empresaId = null, nombre = "Cherry Chile Productos Gastronómicos",
                direccion = "Av. Manuel Montt 088", comunaId = UbicacionesLocales.idComuna("Providencia"),
                latitud = -33.4295, longitud = -70.6198, telefono = "+56 9 9818 5589"
            ),
            PuntoVentaEntity(
                id = 9, empresaId = null, nombre = "Comercial Castro Lo Valledor Local 219",
                direccion = "Av. Cerrillos 4030, Local 219", comunaId = UbicacionesLocales.idComuna("Cerrillos"),
                latitud = -33.4896771, longitud = -70.6888858, telefono = "+56 2 2355 6000"
            )
        )
    }
}
