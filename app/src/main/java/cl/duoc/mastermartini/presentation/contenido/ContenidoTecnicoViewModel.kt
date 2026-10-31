package cl.duoc.mastermartini.presentation.contenido

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.data.repository.ContenidoTecnicoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import cl.duoc.mastermartini.presentation.gestion.lanzarOperacionGestion
import cl.duoc.mastermartini.presentation.gestion.TipoOperacionGestion


class ContenidoTecnicoViewModel(
    private val repository: ContenidoTecnicoRepository,
    private val notifications: cl.duoc.mastermartini.data.repository.GestionRepository
) : ViewModel() {
    val contenidos = repository.contenidos

    private val _errores = MutableStateFlow<Map<String, String>>(emptyMap())
    val errores = _errores.asStateFlow()

    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()

    fun detalle(id: Int) = repository.observarDetalle(id)

    fun modulos(cursoId: Int) = repository.modulos(cursoId)

    fun progreso(usuarioId: Int) = repository.progreso(usuarioId)

    fun marcarModulo(usuarioId: Int, moduloId: Int, completado: Boolean) {
        if (usuarioId <= 0) return
        viewModelScope.launch { repository.marcarModulo(usuarioId, moduloId, completado) }
    }

    fun limpiarMensaje() {
        _mensaje.value = ""
        _errores.value = emptyMap()
    }

    fun limpiarErrorCampo(campo: String) {
        _errores.value = _errores.value - campo
        _mensaje.value = ""
    }

    fun guardar(
        usuario: UsuarioEntity?, anterior: ContenidoTecnicoEntity?, tipo: String,
        titulo: String, categoria: String, descripcion: String, minutos: String,
        nivel: String, imagenUri: String, videoUri: String,
        contenidoDetallado: String, cantidadModulos: String
    ) {
        if (usuario == null || !cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario.tipoCuenta)) {
            _mensaje.value = "No tienes permisos para modificar este contenido."
            return
        }
        if (anterior != null && !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                usuario?.tipoCuenta, anterior.autorUsuarioId, usuario?.id ?: 0
            )) {
            _mensaje.value = "Solo puedes editar el contenido que te corresponde."
            return
        }
        val usuarioId = usuario.id
        val validaciones = mutableMapOf<String, String>()
        if (tipo !in listOf("CURSO", "VIDEO")) validaciones["tipo"] = "Selecciona cursos o videos."
        if (titulo.trim().length !in 5..100) validaciones["titulo"] = "El título debe tener entre 5 y 100 caracteres."
        if (categoria.trim().length !in 3..50) validaciones["categoria"] = "La categoría debe tener entre 3 y 50 caracteres."
        if (descripcion.trim().length !in 20..1000) validaciones["descripcion"] = "La descripción debe tener entre 20 y 1000 caracteres."
        val duracion = minutos.toIntOrNull()
        if (duracion == null || duracion !in 1..480) validaciones["minutos"] = "La duración debe ser un número entre 1 y 480 minutos."
        if (nivel !in listOf("Básica", "Media", "Avanzada")) validaciones["nivel"] = "Selecciona un nivel válido."
        val cantidadSolicitada = cantidadModulos.toIntOrNull()
        if (tipo == "CURSO" && anterior == null && (cantidadSolicitada == null || cantidadSolicitada !in 1..12)) {
            validaciones["cantidadModulos"] = "La cantidad debe ser de 1 a 12 módulos."
        }
        if (tipo == "VIDEO" && contenidoDetallado.length > 2500) {
            validaciones["contenidoDetallado"] = "El contenido no puede superar 2500 caracteres."
        }
        _errores.value = validaciones
        if (validaciones.isNotEmpty()) {
            _mensaje.value = "Revisa los campos señalados."
            return
        }
        if (anterior != null && anterior.titulo == titulo.trim() &&
            anterior.categoria == categoria.trim() && anterior.descripcion == descripcion.trim() &&
            anterior.duracionMinutos == duracion && anterior.dificultad == nivel &&
            anterior.imagenUri == imagenUri && anterior.videoUri == videoUri &&
            anterior.contenidoDetallado == (if (tipo == "VIDEO") contenidoDetallado.trim() else "")) {
            _mensaje.value = cl.duoc.mastermartini.presentation.gestion.MENSAJE_SIN_CAMBIOS
            return
        }
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.GUARDAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            try {
            val duplicado = repository.buscarDuplicado(tipo, titulo.trim())
            if (duplicado != null && duplicado.id != anterior?.id) {
                _errores.value = mapOf("titulo" to "Ya existe un contenido con este título.")
                _mensaje.value = "Elige un título diferente."
                return@lanzarOperacionGestion
            }
            val contenidoGuardado = ContenidoTecnicoEntity(
                    id = anterior?.id ?: 0, tipo = tipo, titulo = titulo.trim(),
                    categoria = categoria.trim(), descripcion = descripcion.trim(),
                    duracionMinutos = duracion ?: return@lanzarOperacionGestion, dificultad = nivel,
                    imagenUri = imagenUri, videoUri = videoUri,
                    publicado = true, autorUsuarioId = anterior?.autorUsuarioId ?: usuarioId,
                    contenidoDetallado = if (tipo == "VIDEO") contenidoDetallado.trim() else ""
                )
            val nuevoId = repository.guardar(contenidoGuardado).toInt()
            if (tipo == "CURSO") {
                if (anterior == null) repository.prepararModulos(nuevoId, cantidadSolicitada)
                else repository.prepararModulos(nuevoId)
            }
            notifications.notificarPorInteres(
                categoria.trim(),
                if (tipo == "CURSO") "curso" else "video",
                titulo.trim(),
                usuarioId,
                esActualizacion = anterior != null,
                rutaDestino = "detalle_contenido/${anterior?.id ?: nuevoId}"
            )
            _mensaje.value = if (anterior == null) "Contenido creado correctamente." else "Contenido actualizado correctamente."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (_: Exception) { _mensaje.value = "No se pudo guardar el contenido. Revisa los datos e inténtalo nuevamente." }
        }
    }

    fun guardarModulo(
        usuario: UsuarioEntity?,
        modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity,
        titulo: String,
        descripcion: String,
        videoUri: String,
        imagenUri: String
    ) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        if (titulo.trim().length !in 5..80 || descripcion.trim().length !in 10..1000) {
            _mensaje.value = "El título debe tener de 5 a 80 caracteres y la descripción de 10 a 1000."
            return
        }
        if (modulo.titulo == titulo.trim() && modulo.descripcion == descripcion.trim() &&
            modulo.videoUri == videoUri && modulo.imagenUri == imagenUri.trim()) {
            _mensaje.value = cl.duoc.mastermartini.presentation.gestion.MENSAJE_SIN_CAMBIOS
            return
        }
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.GUARDAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            try {
            val curso = repository.obtenerDetalle(modulo.cursoId)
            if (curso != null && !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                    usuario?.tipoCuenta, curso.autorUsuarioId, usuario?.id ?: 0
                )) {
                _mensaje.value = "No puedes editar módulos de otro autor."
                return@lanzarOperacionGestion
            }
            repository.guardarModulo(modulo.copy(
                titulo = titulo.trim(), descripcion = descripcion.trim(), videoUri = videoUri,
                imagenUri = imagenUri.trim()
            ))
            if (curso != null && usuario != null) {
                notifications.notificarPorInteres(
                    curso.categoria, "módulo del curso", "${curso.titulo}: ${titulo.trim()}",
                    usuario.id, esActualizacion = true, rutaDestino = "detalle_contenido/${curso.id}"
                )
            }
            _mensaje.value = "Módulo actualizado."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (_: Exception) { _mensaje.value = "No se pudo guardar el módulo. Inténtalo nuevamente." }
        }
    }

    fun agregarModulo(usuario: UsuarioEntity?, cursoId: Int, orden: Int) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        if (orden !in 1..12) return
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.GUARDAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            val curso = repository.obtenerDetalle(cursoId)
            if (curso == null || curso.tipo != "CURSO" || !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                    usuario?.tipoCuenta, curso.autorUsuarioId, usuario?.id ?: 0
                )) {
                _mensaje.value = "No tienes permisos para administrar este curso."
                return@lanzarOperacionGestion
            }
            repository.agregarModulo(cursoId, orden)
            if (usuario != null) {
                notifications.notificarPorInteres(
                    curso.categoria, "módulo del curso", "${curso.titulo}: módulo $orden", usuario.id,
                    rutaDestino = "detalle_contenido/${curso.id}"
                )
            }
            _mensaje.value = "Módulo agregado. Puedes editar su contenido."
        }
    }

    fun eliminarModulo(usuario: UsuarioEntity?, modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.ELIMINAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            try {
            val curso = repository.obtenerDetalle(modulo.cursoId)
            if (curso == null || !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                    usuario?.tipoCuenta, curso.autorUsuarioId, usuario?.id ?: 0
                )) {
                _mensaje.value = "No tienes permisos para administrar este curso."
                return@lanzarOperacionGestion
            }
            repository.eliminarModulo(modulo)
            _mensaje.value = "Módulo eliminado."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (_: Exception) { _mensaje.value = "No se pudo eliminar el módulo. Inténtalo nuevamente." }
        }
    }

    fun eliminarUltimoModulo(usuario: UsuarioEntity?, modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.ELIMINAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            try {
            val curso = repository.obtenerDetalle(modulo.cursoId)
            if (curso == null || !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                    usuario?.tipoCuenta, curso.autorUsuarioId, usuario?.id ?: 0
                )) {
                _mensaje.value = "No tienes permisos para administrar este curso."
                return@lanzarOperacionGestion
            }
            repository.eliminarUltimoModulo(modulo)
            _mensaje.value = "Último módulo eliminado."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (_: Exception) { _mensaje.value = "No se pudo eliminar el último módulo. Inténtalo nuevamente." }
        }
    }

    fun eliminar(usuario: UsuarioEntity?, contenido: ContenidoTecnicoEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                usuario?.tipoCuenta, contenido.autorUsuarioId, usuario?.id ?: 0
            )) {
            _mensaje.value = "No puedes eliminar contenido de otro autor."
            return
        }
        viewModelScope.lanzarOperacionGestion(TipoOperacionGestion.ELIMINAR, { error ->
            android.util.Log.e("Gestion", "Error al guardar cambios locales", error)
            _mensaje.value = "No se pudo completar la operación en este dispositivo. Inténtalo nuevamente."
        }) {
            if (contenido.tipo == "CURSO") repository.eliminarModulos(contenido.id)
            repository.eliminar(contenido.id)
            _mensaje.value = "Contenido eliminado."
        }
    }
}
