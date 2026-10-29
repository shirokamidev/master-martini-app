package cl.duoc.mastermartini.presentation.auth

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.repository.UsuarioRepository
import cl.duoc.mastermartini.domain.usecase.validation.ValidarCorreoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarContrasenaUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarTelefonoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase


class AutenticacionViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val database = BaseDatosAplicacion.obtener(context)
        val repository = UsuarioRepository(database.usuarioDao(), database.interesesDao())
        val preferences = PreferenciasUsuario(context.applicationContext)
        return AutenticacionViewModel(
            usuarioRepository = repository,
            userPreferences = preferences,
            validateRutUseCase = ValidarRutUseCase(),
            validateEmailUseCase = ValidarCorreoUseCase(),
            validatePasswordUseCase = ValidarContrasenaUseCase(),
            validatePhoneUseCase = ValidarTelefonoUseCase()
        ) as T
    }
}
