package cl.duoc.mastermartini.domain.model

object HorarioLocalVenta {
    private val horarios = mapOf(
        "Av. Manuel Montt 80" to "Lun a Sáb: 08:00 - 21:30, Dom: 08:00 - 21:00",
        "Av. Nueva Providencia 2249" to "Lun a Vie: 07:30 - 21:30, Sáb: 08:00 - 21:30, Dom: 08:30 - 21:00",
        "Portugal 112" to "Lun a Vie: 08:30 - 20:00, Sáb y Dom: 09:00 - 20:00",
        "Av. Vicuña Mackenna 1048" to "Lun a Sáb: 08:30 - 21:00, Dom: 09:00 - 21:00",
        "Av. Manuel Montt 1097" to "Lun a Sáb: 08:30 - 21:30, Dom: 09:00 - 21:30",
        "Av. Portugal 56" to "Lun a Sáb: 08:30 - 21:00, Dom: 10:00 - 19:00",
        "Av. Américo Vespucio 1385, Módulo 3" to "Lun a Vie: 09:00 - 18:00",
        "Av. Manuel Montt 088" to "Lun a Vie: 10:00 - 19:00, Sáb: 10:00 - 14:00",
        "Av. Cerrillos 4030, Local 219" to "Lun a Sáb: 07:00 - 15:00"
    )

    fun obtener(direccion: String): String = horarios[direccion] ?: "Consultar horario al local"
}
