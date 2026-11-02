package cl.duoc.mastermartini.presentation.dondecomprar

import cl.duoc.mastermartini.domain.model.UbicacionFavorita


internal fun AlmacenProductos.claveFavorito(): String = "$nombre|$direccion|$comuna"

internal fun AlmacenProductos.comoFavorito(): UbicacionFavorita = UbicacionFavorita(
    nombre = nombre,
    cadena = cadena,
    direccion = direccion,
    comuna = comuna,
    latitud = latitud,
    longitud = longitud,
    telefono = telefono,
    horario = horario
)
