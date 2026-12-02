package cl.duoc.mastermartini.presentation.contenido

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.dao.ValoracionContenidoDao
import cl.duoc.mastermartini.data.local.room.dao.ValoracionProductoDao
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionProductoEntity
import cl.duoc.mastermartini.data.repository.FavoritoRepository
import cl.duoc.mastermartini.data.repository.GestionRepository
import cl.duoc.mastermartini.data.repository.ProductoRepository
import cl.duoc.mastermartini.data.repository.RecetaRepository
import cl.duoc.mastermartini.data.repository.UsuarioRepository
import kotlinx.coroutines.launch


class ContenidoViewModel(
    private val usuarioRepository: UsuarioRepository,
    private val productoRepository: ProductoRepository,
    private val recetaRepository: RecetaRepository,
    private val favoritoRepository: FavoritoRepository,
    private val preferencias: PreferenciasUsuario,
    private val gestionRepository: GestionRepository,
    private val valoracionProductoDao: ValoracionProductoDao,
    private val valoracionContenidoDao: ValoracionContenidoDao,
    private val actividadRemota: cl.duoc.mastermartini.data.repository.ActividadRemota? = null
) : ViewModel() {
    private val _errorRemoto = kotlinx.coroutines.flow.MutableStateFlow("")
    val errorRemoto: kotlinx.coroutines.flow.StateFlow<String> = _errorRemoto

    fun limpiarErrorRemoto() {
        _errorRemoto.value = ""
    }

    private suspend fun ejecutarOperacionRemota(operacion: suspend () -> Unit): Boolean {
        return try {
            operacion()
            true
        } catch (error: kotlinx.coroutines.CancellationException) {
            throw error
        } catch (error: Exception) {
            _errorRemoto.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar la operación.")
            false
        }
    }

    val usuarioActual = usuarioRepository.obtenerUsuario()
    val productos = productoRepository.obtenerTodos()
    val valoracionesProductos = valoracionProductoDao.observarTodas()
    val valoracionesContenido = valoracionContenidoDao.observarTodas()

    fun guardarValoracionContenido(tipo: String, contenidoId: Int, usuarioId: Int, puntuacion: Int) {
        if (contenidoId <= 0 || usuarioId <= 0) return
        if (tipo == "VIDEO" && puntuacion !in listOf(-1, 1)) return
        if (tipo != "VIDEO" && (tipo !in listOf("RECETA", "CURSO") || puntuacion !in 1..5)) return
        viewModelScope.launch {
            ejecutarOperacionRemota {
                if (actividadRemota != null) {
                    actividadRemota.valoracion(usuarioId, tipo, contenidoId, puntuacion)
                } else {
                    valoracionContenidoDao.guardar(ValoracionContenidoEntity(tipo = tipo, contenidoId = contenidoId, usuarioId = usuarioId, puntuacion = puntuacion))
                }
            }
        }
    }

    fun quitarValoracionContenido(tipo: String, contenidoId: Int, usuarioId: Int) {
        viewModelScope.launch {
            ejecutarOperacionRemota {
                if (actividadRemota != null) {
                    actividadRemota.valoracion(usuarioId, tipo, contenidoId, null)
                } else {
                    valoracionContenidoDao.quitar(tipo, contenidoId, usuarioId)
                }
            }
        }
    }

    fun guardarValoracionProducto(usuarioId: Int, productoId: Int, puntuacion: Int) {
        if (productoId <= 0 || usuarioId <= 0 || puntuacion !in 1..5) return
        viewModelScope.launch {
            ejecutarOperacionRemota {
                if (actividadRemota != null) {
                    actividadRemota.valoracion(usuarioId, "PRODUCTO", productoId, puntuacion)
                } else {
                    valoracionProductoDao.guardar(ValoracionProductoEntity(productoId = productoId, usuarioId = usuarioId, puntuacion = puntuacion))
                }
            }
        }
    }

    fun quitarValoracionProducto(usuarioId: Int, productoId: Int) {
        viewModelScope.launch {
            ejecutarOperacionRemota {
                if (actividadRemota != null) {
                    actividadRemota.valoracion(usuarioId, "PRODUCTO", productoId, null)
                } else {
                    valoracionProductoDao.quitar(productoId, usuarioId)
                }
            }
        }
    }

    val recetas = recetaRepository.obtenerTodas()
    val usuarios = gestionRepository.usuarios
    val categoriasReceta = gestionRepository.categoriasReceta
    val sesionActivaId = preferencias.sesionActivaId

    fun escalaFuente(usuarioId: Int) = preferencias.obtenerEscalaFuente(usuarioId)
    fun altoContraste(usuarioId: Int) = preferencias.obtenerAltoContraste(usuarioId)
    fun notificaciones(usuarioId: Int) = preferencias.obtenerNotificaciones(usuarioId)
    fun notificationFavorites(usuarioId: Int) = preferencias.obtenerAvisosFavoritos(usuarioId)
    fun notificationNews(usuarioId: Int) = preferencias.obtenerAvisosNovedades(usuarioId)
    fun notificationInterests(usuarioId: Int) = preferencias.obtenerAvisosIntereses(usuarioId)

    fun changeNotificationFavorites(usuarioId: Int, enabled: Boolean) {
        viewModelScope.launch {
            ejecutarOperacionRemota { preferencias.guardarAvisosFavoritos(usuarioId, enabled) }
        }
    }

    fun changeNotificationNews(usuarioId: Int, enabled: Boolean) {
        viewModelScope.launch {
            ejecutarOperacionRemota { preferencias.guardarAvisosNovedades(usuarioId, enabled) }
        }
    }

    fun changeNotificationInterests(usuarioId: Int, enabled: Boolean) {
        viewModelScope.launch {
            ejecutarOperacionRemota { preferencias.guardarAvisosIntereses(usuarioId, enabled) }
        }
    }

    fun vibracion(usuarioId: Int) = preferencias.obtenerVibracion(usuarioId)
    fun fotoPerfil(usuarioId: Int) = preferencias.obtenerFotoPerfil(usuarioId)

    fun actualizarVibracion(usuarioId: Int, activa: Boolean) {
        viewModelScope.launch { preferencias.guardarVibracion(usuarioId, activa) }
    }

    fun guardarFotoPerfil(usuarioId: Int, ruta: String, onResultado: (String) -> Unit = {}) {
        viewModelScope.launch {
            val guardado = ejecutarOperacionRemota {
                val imagen = gestionRepository.guardarFotoPerfil(usuarioId, ruta)
                preferencias.guardarFotoPerfil(usuarioId, imagen)
            }
            onResultado(if (guardado) "" else errorRemoto.value)
        }
    }

    fun restablecerAccesibilidad(usuarioId: Int) {
        viewModelScope.launch { preferencias.restablecerAccesibilidad(usuarioId) }
    }

    fun actualizarEscalaFuente(usuarioId: Int, escala: Float) {
        viewModelScope.launch { preferencias.guardarEscalaFuente(usuarioId, escala) }
    }

    fun actualizarAltoContraste(usuarioId: Int, activado: Boolean) {
        viewModelScope.launch { preferencias.guardarAltoContraste(usuarioId, activado) }
    }

    fun actualizarNotificaciones(usuarioId: Int, activado: Boolean) {
        viewModelScope.launch { preferencias.guardarNotificaciones(usuarioId, activado) }
    }

    fun idsProductosFavoritos(usuarioId: Int) = favoritoRepository.idsProductos(usuarioId)
    fun idsRecetasFavoritas(usuarioId: Int) = favoritoRepository.idsRecetas(usuarioId)
    fun idsCursosFavoritos(usuarioId: Int) = favoritoRepository.idsCursos(usuarioId)
    fun cursosFavoritos(usuarioId: Int) = favoritoRepository.cursos(usuarioId)
    fun idsVideosFavoritos(usuarioId: Int) = favoritoRepository.idsVideos(usuarioId)
    fun videosFavoritos(usuarioId: Int) = favoritoRepository.videos(usuarioId)

    fun cambiarFavoritoCurso(usuarioId: Int, cursoId: Int, esFavorito: Boolean) {
        if (usuarioId <= 0) return
        viewModelScope.launch {
            if (!ejecutarOperacionRemota { favoritoRepository.cambiar(usuarioId, "CURSO", cursoId, esFavorito) }) {
                return@launch
            }
        }
    }

    fun cambiarFavoritoVideo(usuarioId: Int, videoId: Int, esFavorito: Boolean) {
        if (usuarioId <= 0) return
        viewModelScope.launch {
            if (!ejecutarOperacionRemota { favoritoRepository.cambiar(usuarioId, "VIDEO", videoId, esFavorito) }) {
                return@launch
            }
        }
    }

    fun quitarFavoritoVideo(usuarioId: Int, videoId: Int) {
        viewModelScope.launch { ejecutarOperacionRemota { favoritoRepository.quitar(usuarioId, "VIDEO", videoId) } }
    }
    fun quitarFavoritoCurso(usuarioId: Int, cursoId: Int) {
        viewModelScope.launch { ejecutarOperacionRemota { favoritoRepository.quitar(usuarioId, "CURSO", cursoId) } }
    }
    fun productosFavoritos(usuarioId: Int) = favoritoRepository.productos(usuarioId)
    fun recetasFavoritas(usuarioId: Int) = favoritoRepository.recetas(usuarioId)

    suspend fun productoPorId(productoId: Int): ProductoEntity? = productoRepository.obtenerPorId(productoId)
    suspend fun recetaPorId(recetaId: Int): RecetaEntity? = recetaRepository.obtenerPorId(recetaId)
    suspend fun buscarProductoPorCodigo(codigo: String): ProductoEntity? {
        val codigoNormalizado = when (codigo.trim()) {
            "7801234567890" -> "7801234567801"
            else -> codigo.trim()
        }
        return productoRepository.buscarPorCodigoBarras(codigoNormalizado)
    }
    suspend fun activarSesion(usuarioId: Int): Boolean {
        return usuarioRepository.activarSesion(usuarioId) > 0
    }

    fun guardarIntereses(usuarioId: Int, tamano: String, intereses: String, onError: (String) -> Unit = {}, onGuardado: () -> Unit = {}) {
        if (usuarioId <= 0) return
        viewModelScope.launch {
            if (ejecutarOperacionRemota { usuarioRepository.guardarIntereses(usuarioId, tamano, intereses) }) {
                onGuardado()
            } else {
                onError(errorRemoto.value)
            }
        }
    }

    fun cambiarFavoritoProducto(usuarioId: Int, productoId: Int, esFavorito: Boolean) {
        if (usuarioId <= 0) return
        viewModelScope.launch {
            if (!ejecutarOperacionRemota { favoritoRepository.cambiar(usuarioId, "PRODUCTO", productoId, esFavorito) }) {
                return@launch
            }
        }
    }

    fun cambiarFavoritoReceta(usuarioId: Int, recetaId: Int, esFavorito: Boolean) {
        if (usuarioId <= 0) return
        viewModelScope.launch {
            if (!ejecutarOperacionRemota { favoritoRepository.cambiar(usuarioId, "RECETA", recetaId, esFavorito) }) {
                return@launch
            }
        }
    }

    fun quitarFavoritoProducto(usuarioId: Int, productoId: Int) {
        viewModelScope.launch { ejecutarOperacionRemota { favoritoRepository.quitar(usuarioId, "PRODUCTO", productoId) } }
    }

    fun quitarFavoritoReceta(usuarioId: Int, recetaId: Int) {
        viewModelScope.launch { ejecutarOperacionRemota { favoritoRepository.quitar(usuarioId, "RECETA", recetaId) } }
    }

    fun actualizarDatosPerfil(
        cuenta: cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity,
        nombre: String,
        telefono: String,
        region: String,
        comuna: String,
        nombres: cl.duoc.mastermartini.ui.components.NombresPerfil? = null,
        correoAdministrador: String? = null,
        rutAdministrador: String? = null,
        onResultado: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
            val nombreLimpio = nombre.trim()
            val telefonoValido = cl.duoc.mastermartini.domain.usecase.validation.ValidarTelefonoUseCase()(telefono)
            val resultado = when {
                nombreLimpio.length !in 2..100 -> "Ingresa un nombre de 2 a 100 caracteres."
                nombres != null && cl.duoc.mastermartini.ui.components.validarNombresPerfil(nombres) != null -> cl.duoc.mastermartini.ui.components.validarNombresPerfil(nombres).orEmpty()
                !telefonoValido.esValido -> telefonoValido.mensajeError ?: "Comprueba tu teléfono."
                region !in cl.duoc.mastermartini.domain.model.UbicacionesLocales.regiones ||
                    comuna !in cl.duoc.mastermartini.domain.model.UbicacionesLocales.comunasSugeridas(region) ->
                    "Selecciona una región y una comuna correspondientes."
                else -> ""
            }
            if (resultado.isNotBlank()) {
                onResultado(resultado)
                return@launch
            }
            if (cuenta.tipoCuenta == "ADMIN") {
                val correoActualizado = correoAdministrador.orEmpty().trim()
                val rutActualizado = rutAdministrador.orEmpty()
                if (!cl.duoc.mastermartini.domain.usecase.validation.ValidarCorreoUseCase()(correoActualizado).esValido ||
                    !cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase()(rutActualizado).esValido) {
                    onResultado("Revisa los campos de correo y RUT.")
                    return@launch
                }
                val otroCorreo = usuarioRepository.buscarPorEmail(correoActualizado)
                val otroRut = usuarioRepository.buscarPorRut(rutActualizado)
                if ((otroCorreo != null && otroCorreo.id != cuenta.id) || (otroRut != null && otroRut.id != cuenta.id)) {
                    onResultado("Este correo o RUT ya pertenece a otra cuenta.")
                    return@launch
                }
            }
            val editada = if (cuenta.esEmpresa) {
                cuenta.copy(razonSocial = nombreLimpio,
                    telefono = telefono.trim(), comunaId = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(comuna))
            } else {
                val nombresActualizados = nombres ?: cl.duoc.mastermartini.ui.components.obtenerNombresPerfil(cuenta)
                cuenta.copy(
                    primerNombre = nombresActualizados.primerNombre.trim(),
                    segundoNombre = nombresActualizados.segundoNombre.trim(),
                    primerApellido = nombresActualizados.primerApellido.trim(),
                    segundoApellido = nombresActualizados.segundoApellido.trim(),
                    telefono = telefono.trim(), comunaId = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(comuna)
                )
            }
            val resultadoFinal = if (cuenta.tipoCuenta == "ADMIN") {
                val rutActualizado = rutAdministrador.orEmpty()
                editada.copy(
                    email = correoAdministrador.orEmpty().trim(),
                    rutNumero = cl.duoc.mastermartini.domain.usecase.validation.RutChileno.cuerpo(rutActualizado).ifBlank { null },
                    rutDv = cl.duoc.mastermartini.domain.usecase.validation.RutChileno.dv(rutActualizado).ifBlank { null }
                )
            } else {
                editada
            }
            usuarioRepository.actualizarPerfil(resultadoFinal)
            onResultado("Datos personales actualizados.")
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { onResultado(cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron guardar los cambios. Inténtalo nuevamente.")) }
        }
    }

    fun cambiarContrasena(
        usuarioId: Int,
        actual: String,
        nueva: String,
        confirmacion: String,
        onResultado: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val cuenta = usuarioRepository.obtenerPorId(usuarioId)
                val validacion = cl.duoc.mastermartini.domain.usecase.validation.ValidarContrasenaUseCase()(nueva)
                val resultado = when {
                    cuenta == null -> "No se encontró la cuenta."
                    !usuarioRepository.verificarClave(cuenta, actual) -> "La contraseña actual no es correcta."
                    !validacion.esValido -> validacion.mensajeError ?: "Revisa la nueva contraseña."
                    nueva != confirmacion -> "La confirmación no coincide."
                    actual == nueva -> "Elige una contraseña diferente a la anterior."
                    else -> ""
                }
                if (resultado.isNotEmpty()) {
                    onResultado(resultado)
                } else {
                    if (cuenta != null) {
                        usuarioRepository.cambiarContrasena(cuenta, actual, nueva)
                        onResultado("Contraseña actualizada correctamente.")
                    }
                }
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                onResultado(cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo actualizar la contraseña."))
            }
        }
    }


    fun eliminarMiCuenta(
        usuarioId: Int,
        contrasena: String,
        onResultado: (Boolean, String) -> Unit
    ) {
        viewModelScope.launch {
            if (!ejecutarOperacionRemota { usuarioRepository.eliminarCuenta(usuarioId, contrasena) }) {
                onResultado(false, errorRemoto.value)
                return@launch
            }
            preferencias.limpiarCuenta(usuarioId)
            usuarioRepository.cerrarTodasLasSesiones()
            preferencias.guardarSesionActivaId(-1)
            onResultado(true, "Tu cuenta fue desactivada.")
        }
    }

    fun cerrarSesion(onFinalizar: () -> Unit) {
        viewModelScope.launch {
            usuarioRepository.cerrarTodasLasSesiones()
            preferencias.guardarSesionActivaId(-1)
            onFinalizar()
        }
    }
}
