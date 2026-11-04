package cl.duoc.mastermartini.domain.model

object PermisosCuenta {
    fun tienePanel(tipoCuenta: String?): Boolean = tipoCuenta in listOf("ADMIN", "CHEF_INTERNO", "MARKETING")

    fun administraTodo(tipoCuenta: String?): Boolean = tipoCuenta == "ADMIN"

    fun editaRecetas(tipoCuenta: String?): Boolean = tienePanel(tipoCuenta)

    fun publicaNovedades(tipoCuenta: String?): Boolean = tipoCuenta in listOf("ADMIN", "MARKETING")

    fun administraCursos(tipoCuenta: String?): Boolean = tipoCuenta in listOf("ADMIN", "MARKETING", "CHEF_INTERNO")

    fun puedeEditarContenido(tipoCuenta: String?, autorId: Int?, idUsuario: Int): Boolean {
        if (tipoCuenta == "ADMIN" || tipoCuenta == "MARKETING") return true
        return tipoCuenta == "CHEF_INTERNO" && (autorId == idUsuario || autorId == null)
    }

    fun puedeEditarReceta(tipoCuenta: String?, autorId: Int?, idUsuario: Int): Boolean {
        if (tipoCuenta == "ADMIN" || tipoCuenta == "MARKETING") return true
        return tipoCuenta == "CHEF_INTERNO" && (autorId == idUsuario || autorId == null)
    }
}
