package cl.duoc.mastermartini.presentation.contenido

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.repository.ContenidoTecnicoRepository
import cl.duoc.mastermartini.data.repository.ModuloCursoRepository


class ContenidoTecnicoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val base = BaseDatosAplicacion.obtener(context.applicationContext)
        return ContenidoTecnicoViewModel(ContenidoTecnicoRepository(base.contenidoTecnicoDao(), ModuloCursoRepository(base.moduloCursoDao(), cl.duoc.mastermartini.data.repository.ActividadRemota(base)), base.moduloCursoDao(), cl.duoc.mastermartini.data.repository.GestionRemota(base, context = context.applicationContext)), cl.duoc.mastermartini.data.repository.GestionRepository(base, context.applicationContext)) as T
    }
}
