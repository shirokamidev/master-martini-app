package cl.duoc.mastermartini.presentation.contenido

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.repository.FavoritoRepository
import cl.duoc.mastermartini.data.repository.GestionRepository
import cl.duoc.mastermartini.data.repository.ProductoRepository
import cl.duoc.mastermartini.data.repository.RecetaRepository
import cl.duoc.mastermartini.data.repository.UsuarioRepository


class ContenidoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val base = BaseDatosAplicacion.obtener(context.applicationContext)
        return ContenidoViewModel(
            UsuarioRepository(base.usuarioDao(), base.interesesDao()),
            ProductoRepository(base.productoDao()),
            RecetaRepository(base.recetaDao()),
            FavoritoRepository(base.favoritoDao(), cl.duoc.mastermartini.data.repository.ActividadRemota(base)),
            PreferenciasUsuario(context.applicationContext),
            GestionRepository(base, context.applicationContext),
            base.valoracionProductoDao(),
            base.valoracionContenidoDao(),
            cl.duoc.mastermartini.data.repository.ActividadRemota(base)
        ) as T
    }
}
