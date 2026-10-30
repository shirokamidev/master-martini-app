package cl.duoc.mastermartini.ui.navigation

internal fun tiempoRelativoNotificacion(fecha: Long, ahora: Long = System.currentTimeMillis()): String {
    val transcurrido = (ahora - fecha).coerceAtLeast(0L)
    val minutos = transcurrido / 60000L
    val horas = transcurrido / 3600000L
    val dias = transcurrido / 86400000L
    val meses = dias / 30L
    val anios = dias / 365L
    return when {
        minutos < 1L -> "Hace un momento"
        minutos == 1L -> "Hace 1 minuto"
        minutos < 60L -> "Hace $minutos minutos"
        horas == 1L -> "Hace 1 hora"
        horas < 24L -> "Hace $horas horas"
        dias == 1L -> "Hace 1 día"
        dias < 30L -> "Hace $dias días"
        meses == 1L -> "Hace 1 mes"
        dias < 365L -> "Hace $meses meses"
        anios == 1L -> "Hace 1 año"
        else -> "Hace $anios años"
    }
}
