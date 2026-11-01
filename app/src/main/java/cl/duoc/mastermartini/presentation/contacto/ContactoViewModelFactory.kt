package cl.duoc.mastermartini.presentation.contacto

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.repository.ContactoRepository


class ContactoViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val database = BaseDatosAplicacion.obtener(context)
        return ContactoViewModel(ContactoRepository(database.consultaContactoDao(), database.consultaInvitadoDao(), database.usuarioDao())) as T
    }
}
