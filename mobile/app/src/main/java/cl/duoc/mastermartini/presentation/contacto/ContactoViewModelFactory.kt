package cl.duoc.mastermartini.presentation.contacto

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.repository.ContactoRepository


class ContactoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val base = BaseDatosAplicacion.obtener(context)
        val repositorio = ContactoRepository(base.consultaContactoDao(), base.consultaInvitadoDao(), base.usuarioDao(), comunicaciones = cl.duoc.mastermartini.data.repository.ComunicacionesRemotas(base))
        return ContactoViewModel(repositorio) as T
    }
}
