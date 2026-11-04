package cl.duoc.mastermartini.presentation.gestion

internal object HorarioPuntoVenta {
    fun forName(nombre: String): String = when (nombre) {
        "Express de Líder Manuel Montt" -> "Lun a Sáb: 08:00 - 21:30, Dom: 08:00 - 21:00"
        "Express de Líder Nueva Providencia" -> "Lun a Vie: 07:30 - 21:30, Sáb: 08:00 - 21:30, Dom: 08:30 - 21:00"
        "Supermercado Santa Isabel Portugal" -> "Lun a Vie: 08:30 - 20:00, Sáb y Dom: 09:00 - 20:00"
        "Supermercado Santa Isabel Bustamante" -> "Lun a Sáb: 08:30 - 21:00, Dom: 09:00 - 21:00"
        "Supermercado Unimarc Manuel Montt" -> "Lun a Sáb: 08:30 - 21:30, Dom: 09:00 - 21:30"
        "Supermercado Unimarc Diego Portales" -> "Lun a Sáb: 08:30 - 21:00, Dom: 10:00 - 19:00"
        "Master Martini Chile (Casa Matriz)" -> "Lun a Vie: 09:00 - 18:00"
        "Cherry Chile Productos Gastronómicos" -> "Lun a Vie: 10:00 - 19:00, Sáb: 10:00 - 14:00"
        "Comercial Castro Lo Valledor Local 219" -> "Lun a Sáb: 07:00 - 15:00"
        else -> "Consultar al local"
    }
}
