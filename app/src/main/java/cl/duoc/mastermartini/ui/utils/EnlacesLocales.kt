package cl.duoc.mastermartini.ui.utils

import android.net.Uri
import java.util.Locale


object EnlacesLocales {

    private val referencias = mapOf(
        "express de líder manuel montt" to ReferenciaUbicacion("manuel montt 80", "ChIJH-V7z2LPYpYRyIgMsdjNlvg"),
        "express de líder nueva providencia" to ReferenciaUbicacion("nueva providencia 2249", "ChIJGW3kA1fPYpYRLKtn26FNpgM"),
        "supermercado santa isabel portugal" to ReferenciaUbicacion("portugal 112", "ChIJjbNHop7FYpYRspy1h7VW6RI"),
        "supermercado santa isabel bustamante" to ReferenciaUbicacion("vicuña mackenna 1048", "ChIJo7ir6GTFYpYRd05n2G5RPKE"),
        "supermercado unimarc manuel montt" to ReferenciaUbicacion("manuel montt 1097", "ChIJy4iR1X7PYpYRRzlP4tViKB4"),
        "supermercado unimarc diego portales" to ReferenciaUbicacion("portugal 56", "ChIJF6aStr_FYpYRlDe_eeN_zas"),
        "master martini chile (casa matriz)" to ReferenciaUbicacion("américo vespucio 1385", "ChIJ1xXDnDnBYpYR5HJMNr3Iwc8"),
        "cherry chile productos gastronómicos" to ReferenciaUbicacion("manuel montt 088", "ChIJK5pKz2LPYpYRYNDNvajBLlE")
    )

    private fun referencia(nombre: String, direccion: String): String? {
        val identificador = referencias[nombre.trim().lowercase(Locale.ROOT)] ?: return null
        val calle = direccion.trim().lowercase(Locale.ROOT)
        return if (calle.contains(identificador.direccion)) identificador.identificadorLugar else null
    }

    private fun direccionValidada(nombre: String, direccion: String, comuna: String): String {
        if (nombre == "Comercial Castro Mayorista" && direccion == "San Pablo 2800") {
            return "Comercial Castro Lo Valledor Local 219, Av. Cerrillos 4030, Cerrillos, Chile"
        }
        if (nombre == "Supermercado Santa Isabel Bustamante" && direccion == "Av. Santa Isabel 0354") {
            return "$nombre, Av. Vicuña Mackenna 1048, Ñuñoa, Chile"
        }
        if (nombre == "Supermercado Unimarc Manuel Montt" && direccion == "Av. Manuel Montt 1079") {
            return "$nombre, Av. Manuel Montt 1097, Providencia, Chile"
        }
        return "$nombre, $direccion, $comuna, Chile"
    }

    fun ruta(nombre: String, direccion: String, comuna: String): Uri {
        val destino = Uri.encode(direccionValidada(nombre, direccion, comuna))
        val lugar = referencia(nombre, direccion)
        val identificador = if (lugar == null) "" else "&destination_place_id=$lugar"
        return Uri.parse("https://www.google.com/maps/dir/?api=1&destination=$destino$identificador&travelmode=driving")
    }

    fun punto(nombre: String, direccion: String, comuna: String): Uri {
        val consulta = Uri.encode(direccionValidada(nombre, direccion, comuna))
        val lugar = referencia(nombre, direccion)
        val identificador = if (lugar == null) "" else "&query_place_id=$lugar"
        return Uri.parse("https://www.google.com/maps/search/?api=1&query=$consulta$identificador")
    }
}
