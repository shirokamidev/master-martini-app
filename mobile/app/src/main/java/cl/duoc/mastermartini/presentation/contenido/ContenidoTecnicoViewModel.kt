package cl.duoc.mastermartini.presentation.contenido

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.data.repository.ContenidoTecnicoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import cl.duoc.mastermartini.presentation.gestion.TipoOperacionGestion
import cl.duoc.mastermartini.presentation.gestion.lanzarOperacionGestion
import cl.duoc.mastermartini.presentation.gestion.mensajeErrorEliminacion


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
        viewModelScope.launch {
            try {
                repository.marcarModulo(usuarioId, moduloId, completado)
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar el progreso.")
            }
        }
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
        if (categoria.trim().length !in 3..70) validaciones["categoria"] = "La categoría debe tener entre 3 y 70 caracteres."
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
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar el guardado.")
            }
        ) {
            _mensaje.value = ""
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
            val confirmacion = if (anterior == null) "Contenido creado correctamente." else "Contenido actualizado correctamente."
            if (tipo == "CURSO") {
                try {
                    if (anterior == null) repository.prepararModulos(nuevoId, cantidadSolicitada)
                    else repository.prepararModulos(nuevoId)
                } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                    throw cancelacion
                } catch (error: Exception) {
                    val detalle = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron preparar todos los módulos.")
                    _mensaje.value = "$confirmacion No se pudieron preparar todos los módulos. $detalle Revísalos desde el curso."
                    return@lanzarOperacionGestion
                }
            }
            try {
                notifications.notificarPorInteres(
                    categoria.trim(),
                    if (tipo == "CURSO") "curso" else "video",
                    titulo.trim(),
                    usuarioId,
                    esActualizacion = anterior != null,
                    rutaDestino = "detalle_contenido/${anterior?.id ?: nuevoId}"
                )
                _mensaje.value = confirmacion
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                val detalle = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron enviar las notificaciones.")
                _mensaje.value = "$confirmacion No se pudieron enviar todas las notificaciones. $detalle"
            }
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar el contenido. Inténtalo nuevamente.") }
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
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar el guardado.")
            }
        ) {
            _mensaje.value = ""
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
            try {
                if (curso != null && usuario != null) {
                    notifications.notificarPorInteres(
                        curso.categoria, "módulo del curso", "${curso.titulo}: ${titulo.trim()}",
                        usuario.id, esActualizacion = true, rutaDestino = "detalle_contenido/${curso.id}"
                    )
                }
                _mensaje.value = "Módulo actualizado."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                val detalle = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron enviar las notificaciones.")
                _mensaje.value = "Módulo actualizado. No se pudieron enviar todas las notificaciones. $detalle"
            }
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar el módulo. Inténtalo nuevamente.") }
        }
    }

    fun agregarModulo(usuario: UsuarioEntity?, cursoId: Int, orden: Int) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        if (orden !in 1..12) return
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.AGREGAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo agregar el módulo.")
            }
        ) {
            _mensaje.value = ""
            val curso = repository.obtenerDetalle(cursoId)
            if (curso == null || curso.tipo != "CURSO" || !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                    usuario?.tipoCuenta, curso.autorUsuarioId, usuario?.id ?: 0
                )) {
                _mensaje.value = "No tienes permisos para administrar este curso."
                return@lanzarOperacionGestion
            }
            repository.agregarModulo(cursoId, orden)
            try {
                if (usuario != null) {
                    notifications.notificarPorInteres(
                        curso.categoria, "módulo del curso", "${curso.titulo}: módulo $orden", usuario.id,
                        rutaDestino = "detalle_contenido/${curso.id}"
                    )
                }
                _mensaje.value = "Módulo agregado. Puedes editar su contenido."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                val detalle = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo enviar la notificación.")
                _mensaje.value = "Módulo agregado. No se pudieron enviar todas las notificaciones. $detalle"
            }
        }
    }

    fun eliminarModulo(usuario: UsuarioEntity?, modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "el módulo")
            }
        ) {
            _mensaje.value = ""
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
              catch (error: Exception) { _mensaje.value = mensajeErrorEliminacion(error, "el módulo") }
        }
    }

    fun eliminarUltimoModulo(usuario: UsuarioEntity?, modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.administraCursos(usuario?.tipoCuenta)) return
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "el último módulo")
            }
        ) {
            _mensaje.value = ""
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
              catch (error: Exception) { _mensaje.value = mensajeErrorEliminacion(error, "el último módulo") }
        }
    }

    fun eliminar(usuario: UsuarioEntity?, contenido: ContenidoTecnicoEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarContenido(
                usuario?.tipoCuenta, contenido.autorUsuarioId, usuario?.id ?: 0
            )) {
            _mensaje.value = "No puedes eliminar contenido de otro autor."
            return
        }
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "el contenido")
            }
        ) {
            _mensaje.value = ""
            if (contenido.tipo == "CURSO") repository.eliminarModulos(contenido.id)
            repository.eliminar(contenido.id)
            _mensaje.value = "Contenido eliminado."
        }
    }
}
