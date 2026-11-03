package cl.duoc.mastermartini.ui.navigation

class RouteGuard {
    fun initialRoute(idSesion: Int, tipoCuenta: String?): String {
        if (idSesion < 0) return Screen.Login.route
        if (idSesion == 0) return Screen.Home.route
        if (cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(tipoCuenta)) {
            return Screen.Gestion.crearRuta()
        }
        return Screen.Home.route
    }
}
