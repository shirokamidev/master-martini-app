package cl.duoc.mastermartini.presentation.gestion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity
import cl.duoc.mastermartini.data.repository.CategoriaProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class CategoriasProductoViewModel(private val repository: CategoriaProductoRepository) : ViewModel() {
    val categorias = repository.categorias
    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()

    fun limpiarMensaje() {
        _mensaje.value = ""
    }

    fun guardar(actual: CategoriaProductoEntity?, nombre: String) {
        val normalizado = nombre.trim()
        if (normalizado.length !in 3..70) {
            _mensaje.value = "El nombre de categoría debe tener entre 3 y 70 caracteres."
            return
        }
        if (actual != null && actual.nombre == normalizado) {
            _mensaje.value = MENSAJE_SIN_CAMBIOS
            return
        }
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.GUARDAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            val correcto = if (actual == null) repository.guardar(normalizado)
                else repository.actualizar(actual, normalizado)
            _mensaje.value = if (!correcto) "Ya existe una categoría con ese nombre."
                else if (actual == null) "Categoría creada correctamente." else "Categoría actualizada correctamente."
        }
    }

    fun eliminar(categoria: CategoriaProductoEntity) {
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.ELIMINAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            val correcto = repository.eliminar(categoria)
            _mensaje.value = if (correcto) "Categoría eliminada." else "Esta categoría contiene productos y no se puede eliminar."
        }
    }
}
