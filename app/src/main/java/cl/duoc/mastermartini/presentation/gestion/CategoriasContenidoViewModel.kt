package cl.duoc.mastermartini.presentation.gestion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.CategoriaContenidoEntity
import cl.duoc.mastermartini.data.repository.SincronizadorCategoriasSeguidas
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first


class CategoriasContenidoViewModel(private val baseDatos: BaseDatosAplicacion) : ViewModel() {
    val categorias = baseDatos.categoriaContenidoDao().observar()
    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()

    fun limpiarMensaje() {
        _mensaje.value = ""
    }

    fun guardar(tipo: String, anterior: CategoriaContenidoEntity?, nombre: String) {
        val limpio = nombre.trim()
        if (limpio.length !in 3..70) {
            _mensaje.value = "La categoría debe tener entre 3 y 70 caracteres."
            return
        }
        if (anterior != null && anterior.nombre == limpio) {
            _mensaje.value = MENSAJE_SIN_CAMBIOS
            return
        }
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.GUARDAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            val otras = categorias.first()
            if (otras.any { it.tipo == tipo && it.nombre.equals(limpio, true) && it.id != anterior?.id }) {
                _mensaje.value = "Ya existe una categoría con ese nombre."
                return@lanzarOperacionGestion
            }
            val existeContenidoConNombre = baseDatos.contenidoTecnicoDao().contarPorCategoria(tipo, limpio) > 0
            if (existeContenidoConNombre && (anterior == null || !anterior.nombre.equals(limpio, true))) {
                _mensaje.value = "Ya existe una categoría con ese nombre."
                return@lanzarOperacionGestion
            }
            baseDatos.withTransaction {
                if (anterior == null || anterior.id == 0) {
                    val resultado = baseDatos.categoriaContenidoDao().insertar(
                        CategoriaContenidoEntity(tipo = tipo, nombre = limpio)
                    )
                    if (resultado == -1L) {
                        _mensaje.value = "Ya existe una categoría con ese nombre."
                        return@withTransaction
                    }
                } else {
                    baseDatos.categoriaContenidoDao().actualizar(anterior.copy(nombre = limpio))
                }
                if (anterior != null && anterior.nombre != limpio) {
                    baseDatos.contenidoTecnicoDao().renombrarCategoria(tipo, anterior.nombre, limpio)
                }
                _mensaje.value = if (anterior == null || anterior.id == 0)
                    "Categoría creada correctamente." else "Categoría actualizada correctamente."
            }
            if (_mensaje.value in listOf("Categoría creada correctamente.", "Categoría actualizada correctamente.")) {
                SincronizadorCategoriasSeguidas.sincronizar(baseDatos, anterior?.nombre.orEmpty(), limpio)
            }
        }
    }

    fun eliminar(categoria: CategoriaContenidoEntity, cantidadContenidos: Int) {
        if (cantidadContenidos > 0) {
            _mensaje.value = "Esta categoría tiene contenidos. Cámbialos de categoría antes de eliminarla."
            return
        }
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.ELIMINAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            if (categoria.id > 0) {
                baseDatos.categoriaContenidoDao().eliminar(categoria)
                SincronizadorCategoriasSeguidas.sincronizar(baseDatos)
            }
            _mensaje.value = "Categoría eliminada."
        }
    }
}
