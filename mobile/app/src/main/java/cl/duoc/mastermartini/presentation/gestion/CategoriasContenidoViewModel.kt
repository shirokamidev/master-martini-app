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
    private val remoto = cl.duoc.mastermartini.data.repository.GestionRemota(baseDatos)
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
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar el guardado.")
            }
        ) {
            _mensaje.value = ""
            val otras = categorias.first()
            val tipoCategoria = anterior?.tipo ?: tipo
            if (otras.any { (it.tipo == tipoCategoria || it.tipo.isBlank() || tipoCategoria.isBlank()) && it.nombre.equals(limpio, true) && it.id != anterior?.id }) {
                _mensaje.value = "Ya existe una categoría con ese nombre."
                return@lanzarOperacionGestion
            }
            val existeContenidoConNombre = baseDatos.contenidoTecnicoDao().contarPorCategoria(tipo, limpio) > 0
            if (existeContenidoConNombre && (anterior == null || !anterior.nombre.equals(limpio, true))) {
                _mensaje.value = "Ya existe una categoría con ese nombre."
                return@lanzarOperacionGestion
            }
            try {
                remoto.categoria("categorias-contenidos", limpio, anterior?.nombre, tipoCategoria)
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar la categoría.")
                return@lanzarOperacionGestion
            }
            baseDatos.withTransaction {
                if (anterior == null || anterior.id == 0) {
                    val resultado = baseDatos.categoriaContenidoDao().insertar(
                        CategoriaContenidoEntity(tipo = tipoCategoria, nombre = limpio)
                    )
                    if (resultado == -1L) {
                        _mensaje.value = "Ya existe una categoría con ese nombre."
                        return@withTransaction
                    }
                } else {
                    baseDatos.categoriaContenidoDao().actualizar(anterior.copy(nombre = limpio))
                }
                if (anterior != null && anterior.nombre != limpio) {
                    if (tipoCategoria.isBlank()) {
                        baseDatos.contenidoTecnicoDao().renombrarCategoria("CURSO", anterior.nombre, limpio)
                        baseDatos.contenidoTecnicoDao().renombrarCategoria("VIDEO", anterior.nombre, limpio)
                    } else {
                        baseDatos.contenidoTecnicoDao().renombrarCategoria(tipoCategoria, anterior.nombre, limpio)
                    }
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
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "la categoría")
            }
        ) {
            _mensaje.value = ""
            if (categoria.id > 0) {
                try {
                    remoto.eliminarCategoria("categorias-contenidos", categoria.nombre, categoria.tipo)
                } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                    throw cancelacion
                } catch (error: Exception) {
                    _mensaje.value = mensajeErrorEliminacion(error, "la categoría")
                    return@lanzarOperacionGestion
                }
                baseDatos.categoriaContenidoDao().eliminar(categoria)
                SincronizadorCategoriasSeguidas.sincronizar(baseDatos)
            }
            _mensaje.value = "Categoría eliminada."
        }
    }
}
