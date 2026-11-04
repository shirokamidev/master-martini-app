package cl.duoc.mastermartini.ui.navigation

sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Login : Screen("login")

    object RegistroPersona : Screen("registro_persona")

    object RegistroEmpresa : Screen("registro_empresa")

    object Home : Screen("home")

    object Catalogo : Screen("catalogo?categoria={categoria}") {
        fun crearRuta(categoria: String? = null) =
            if (!categoria.isNullOrBlank()) "catalogo?categoria=$categoria" else "catalogo"
    }

    object DetalleProducto : Screen("detalle_producto/{productoId}") {
        fun crearRuta(productoId: Int) = "detalle_producto/$productoId"
    }

    object Recetas : Screen("recetas")

    object DetalleReceta : Screen("detalle_receta/{recetaId}") {
        fun crearRuta(recetaId: Int) = "detalle_receta/$recetaId"
    }

    object Cursos : Screen("cursos")

    object Explorar : Screen("explorar?busqueda={busqueda}") {
        fun crearRuta(busqueda: String = "") = "explorar?busqueda=${android.net.Uri.encode(busqueda)}"
    }

    object Contacto : Screen("contacto?consultaId={consultaId}") {
        fun crearRuta(consultaId: Int? = null): String {
            return if (consultaId != null && consultaId > 0) "contacto?consultaId=$consultaId" else "contacto"
        }
    }

    object Videos : Screen("videos")

    object DetalleContenido : Screen("detalle_contenido/{contenidoId}") {
        fun crearRuta(contenidoId: Int) = "detalle_contenido/$contenidoId"
    }

    object DondeComprar : Screen("donde_comprar")

    object Scanner : Screen("scanner")

    object Favoritos : Screen("favoritos?tab={tab}") {
        fun crearRuta(tab: Int = 0) = "favoritos?tab=$tab"
    }

    object Perfil : Screen("perfil")

    object CambiarContrasena : Screen("cambiar_contrasena")

    object EliminarCuenta : Screen("eliminar_cuenta")

    object Gestion : Screen("gestion?seccion={seccion}") {
        fun crearRuta(seccion: String = "Resumen") = "gestion?seccion=${android.net.Uri.encode(seccion)}"
    }

}
