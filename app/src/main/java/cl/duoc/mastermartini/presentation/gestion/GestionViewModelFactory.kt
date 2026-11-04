package cl.duoc.mastermartini.presentation.gestion

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.repository.GestionRepository


class GestionViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return GestionViewModel(GestionRepository(BaseDatosAplicacion.obtener(context.applicationContext), context.applicationContext)) as T
    }
}
