package cl.duoc.mastermartini.presentation.gestion

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion


class CategoriasContenidoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return CategoriasContenidoViewModel(BaseDatosAplicacion.obtener(context)) as T
    }
}
