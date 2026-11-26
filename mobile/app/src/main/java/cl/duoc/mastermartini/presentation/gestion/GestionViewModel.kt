package cl.duoc.mastermartini.presentation.gestion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.data.repository.GestionRepository
import cl.duoc.mastermartini.domain.usecase.validation.ValidadorCodigoBarras
import cl.duoc.mastermartini.domain.usecase.validation.ValidarCorreoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarTelefonoUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarContrasenaUseCase
import cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class GestionViewModel(private val repository: GestionRepository) : ViewModel() {
    val usuarioActual = repository.usuarioActual
    val usuarios = repository.usuarios
    val productos = repository.productos
    val recetas = repository.recetas
    val contenidosTecnicos = repository.contenidosTecnicos
    val categorias = repository.categoriasReceta
    val puntosVenta = repository.puntosVenta
    val productosEmpresa = repository.productosEmpresa

    private val _erroresCampos = MutableStateFlow<Map<String, String>>(emptyMap())
    val erroresCampos = _erroresCampos.asStateFlow()

    fun limpiarErrorCampo(campo: String) {
        _erroresCampos.value = _erroresCampos.value - campo
        _mensaje.value = ""
    }

    private fun errorCampos(errores: Map<String, String>) {
        _erroresCampos.value = errores
        _mensaje.value = cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
    }

    private val _mensaje = MutableStateFlow("")
    val mensaje = _mensaje.asStateFlow()

    fun notificaciones(usuarioId: Int) = repository.notificaciones(usuarioId)
    fun limpiarMensaje() {
        _mensaje.value = ""
        _erroresCampos.value = emptyMap()
    }

    fun publicarNovedad(
        autor: UsuarioEntity,
        titulo: String,
        descripcion: String,
        usuarios: List<UsuarioEntity>,
        interes: String = "Todos",
        rutaDestino: String = "home"
    ) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.publicaNovedades(autor.tipoCuenta)) return
        val errores = mutableMapOf<String, String>()
        if (titulo.trim().length !in 5..70) {
            errores["titulo"] = "El título debe tener entre 5 y 70 caracteres."
        }
        if (descripcion.trim().length !in 10..300) {
            errores["descripcion"] = "El mensaje debe tener entre 10 y 300 caracteres."
        }
        if (errores.isNotEmpty()) {
            errorCampos(errores)
            return
        }
        _erroresCampos.value = emptyMap()
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar el guardado.")
            }
        ) {
            _mensaje.value = ""
            val destinatarios = usuarios.filter { usuario ->
                usuario.id > 0 &&
                    (interes == "Todos" || usuario.interesesContenido.split(",").any {
                        it.trim().equals(interes.trim(), ignoreCase = true)
                    })
            }
            if (interes == "Todos") {
                repository.notificarGeneral(titulo.trim(), descripcion.trim(), rutaDestino)
            } else {
                destinatarios.forEach { usuario ->
                    repository.notificar(usuario.id, titulo.trim(), descripcion.trim(), cl.duoc.mastermartini.data.notification.TipoNotificacion.NOVEDADES, rutaDestino)
                }
            }
            _mensaje.value = "Novedad publicada para ${destinatarios.size} cuentas."
        }
    }

    fun actualizarCategoria(autor: UsuarioEntity, categoria: CategoriaRecetaEntity, nombre: String) {
        if (autor.tipoCuenta != "ADMIN") return
        val nuevoNombre = nombre.trim()
        if (nuevoNombre.length !in 3..50) {
            _mensaje.value = "La categoría debe tener entre 3 y 50 caracteres."
            return
        }
        if (nuevoNombre == categoria.nombre) {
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
            try {
            val existente = repository.buscarCategoria(nuevoNombre)
            if (existente != null && existente.id != categoria.id) {
                _mensaje.value = "Ya existe una categoría con ese nombre."
            } else {
                val actualizada = repository.actualizarCategoria(categoria, nuevoNombre)
                _mensaje.value = if (actualizada) "Categoría actualizada."
                    else "No fue posible actualizar la categoría. Vuelve al listado e inténtalo nuevamente."
            }
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo actualizar la categoría. Inténtalo nuevamente.") }
        }
    }

    fun crearCategoria(autor: UsuarioEntity, nombre: String) {
        if (autor.tipoCuenta != "ADMIN") return
        val nombreNormalizado = nombre.trim()
        if (nombreNormalizado.length < 3 || nombreNormalizado.length > 50) {
            _mensaje.value = "La categoría debe tener entre 3 y 50 caracteres."
            return
        }
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar el guardado.")
            }
        ) {
            _mensaje.value = ""
            if (repository.buscarCategoria(nombreNormalizado) != null) {
                _mensaje.value = "Esta categoría ya existe."
            } else {
                repository.guardarCategoria(CategoriaRecetaEntity(nombre = nombreNormalizado, creadaPorUsuarioId = autor.id))
                _mensaje.value = "Categoría creada. Puedes publicar recetas en ella."
            }
        }
    }

    fun eliminarCategoria(autor: UsuarioEntity, categoria: CategoriaRecetaEntity, recetasPublicadas: List<RecetaEntity>) {
        if (autor.tipoCuenta != "ADMIN") return
        if (recetasPublicadas.any { it.categoria.equals(categoria.nombre, ignoreCase = true) }) {
            _mensaje.value = "No puedes eliminar una categoría que contiene recetas."
            return
        }
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "la categoría")
            }
        ) {
            _mensaje.value = ""
            repository.eliminarCategoria(categoria.id)
            _mensaje.value = "Categoría eliminada."
        }
    }

    private fun pasosRecetaComparables(texto: String): String = texto.lines()
        .map { it.trim().replace(Regex("^\\d+[.)]\\s*"), "") }
        .filter { it.isNotBlank() }
        .joinToString("\n")

    fun guardarReceta(
        autor: UsuarioEntity,
        recetaOriginal: RecetaEntity?,
        titulo: String,
        categoria: String,
        ingredientes: String,
        pasos: String,
        descripcion: String,
        minutos: String,
        productoPrincipal: String,
        imagenUri: String,
        videoUri: String,
        dificultad: String = "Media",
        rendimiento: String = "10"
    ) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.editaRecetas(autor.tipoCuenta)) {
            _mensaje.value = "Tu perfil no puede publicar recetas."
            return
        }
        if (recetaOriginal != null && !cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarReceta(
                autor.tipoCuenta, recetaOriginal.autorUsuarioId, autor.id
            )) {
            _mensaje.value = "Solo puedes editar las recetas que te corresponden."
            return
        }
        val errores = mutableMapOf<String, String>()
        if (titulo.isBlank()) errores["Título *"] = "Escribe el título de la receta."
        if (titulo.length > 100) errores["Título *"] = "El título admite hasta 100 caracteres."
        if (dificultad !in listOf("Básica", "Fácil", "Media", "Avanzada")) {
            errores["Dificultad *"] = "Selecciona un nivel de dificultad válido."
        }
        if (productoPrincipal.length > 100) errores["Producto principal *"] = "El producto principal admite hasta 100 caracteres."
        if (categoria.length > 50) errores["Categoría *"] = "El nombre de la categoría admite hasta 50 caracteres."
        if (categoria.isBlank()) errores["Categoría *"] = "Selecciona o crea una categoría."
        if (productoPrincipal.isBlank()) errores["Producto principal *"] = "Indica el producto principal."
        if (ingredientes.isBlank()) errores["Ingredientes *"] = "Agrega al menos un ingrediente."
        if (pasos.isBlank()) errores["Preparación paso a paso *"] = "Describe cómo preparar la receta."
        if (descripcion.trim().length !in 10..700) errores["Descripción *"] = "Escribe una descripción de entre 10 y 700 caracteres."
        val porciones = rendimiento.toIntOrNull()
        if (porciones == null || porciones !in 1..1000) {
            errores["Rendimiento en porciones *"] = when {
                rendimiento.isBlank() -> "Indica cuántas porciones rinde la receta."
                porciones == null -> "Las porciones deben ser un número entero."
                porciones <= 0 -> "El rendimiento debe ser mayor que cero."
                else -> "El rendimiento no puede superar 1000 porciones."
            }
        }
        val duracion = minutos.toIntOrNull()
        if (duracion == null || duracion !in 1..1440) {
            errores["Duración en minutos *"] = when {
                minutos.isBlank() -> "Indica la duración en minutos."
                duracion == null -> "La duración solo acepta números enteros."
                duracion < 1 -> "La duración debe ser mayor que cero."
                else -> "La duración no puede superar 1440 minutos."
            }
        }
        if (errores.isNotEmpty()) { errorCampos(errores); return }
        _erroresCampos.value = emptyMap()
        if (recetaOriginal != null && recetaOriginal.titulo == titulo.trim() &&
            recetaOriginal.categoria == categoria.trim() && recetaOriginal.ingredientes == ingredientes.trim() &&
            pasosRecetaComparables(recetaOriginal.pasoAPaso) == pasosRecetaComparables(pasos) &&
            recetaOriginal.descripcion == descripcion.trim() &&
            recetaOriginal.duracionMinutos == duracion && recetaOriginal.productoEstrella == productoPrincipal.trim() &&
            recetaOriginal.dificultad == dificultad && recetaOriginal.rendimientoPorciones == porciones &&
            recetaOriginal.imagenUri == imagenUri && recetaOriginal.videoUri == videoUri) {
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
            try {
            if (repository.buscarCategoria(categoria.trim()) == null) {
                repository.guardarCategoria(CategoriaRecetaEntity(nombre = categoria.trim(), creadaPorUsuarioId = autor.id))
            }
            val nuevaRecetaId = repository.guardarReceta(
                RecetaEntity(
                    id = recetaOriginal?.id ?: 0,
                    titulo = titulo.trim(), categoria = categoria.trim(), duracionMinutos = duracion ?: return@lanzarOperacionGestion,
                    dificultad = dificultad, rendimientoPorciones = porciones ?: return@lanzarOperacionGestion, productoEstrella = productoPrincipal.trim(),
                    ingredientes = ingredientes.trim(),
                    pasoAPaso = pasos.trim(), descripcion = descripcion.trim(),
                    autorUsuarioId = recetaOriginal?.autorUsuarioId ?: autor.id,
                    imagenUri = imagenUri, videoUri = videoUri,
                    fechaPublicacion = recetaOriginal?.fechaPublicacion?.takeIf { it > 0L }
                        ?: System.currentTimeMillis()
                )
            )
            try {
                repository.notificarPorInteres(
                    categoria.trim(), "receta", titulo.trim(), autor.id,
                    esActualizacion = recetaOriginal != null,
                    rutaDestino = "detalle_receta/${recetaOriginal?.id ?: nuevaRecetaId}"
                )
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (_: Exception) {
            }
            _mensaje.value = if (recetaOriginal == null) "Receta publicada en el recetario." else "Receta actualizada."
            } catch (error: kotlinx.coroutines.CancellationException) {
                throw error
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar la receta. Revisa los datos e inténtalo nuevamente.")
            }
        }
    }

    fun eliminarReceta(autor: UsuarioEntity, receta: RecetaEntity) {
        if (!cl.duoc.mastermartini.domain.model.PermisosCuenta.puedeEditarReceta(autor.tipoCuenta, receta.autorUsuarioId, autor.id)) {
            _mensaje.value = "No puedes eliminar esta receta."
            return
        }
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "la receta")
            }
        ) {
            _mensaje.value = ""
            repository.eliminarReceta(receta.id)
            _mensaje.value = "Receta eliminada."
        }
    }

    fun guardarProducto(
        autor: UsuarioEntity, actual: ProductoEntity?, nombre: String, linea: String,
        sku: String, codigo: String, descripcion: String, formato: String,
        puntoFusion: String, fluidez: String, valoracionBase: String, votosBase: String, imagenUri: String
    ) {
        if (autor.tipoCuenta != "ADMIN") return
        val errores = mutableMapOf<String, String>()
        if (nombre.isBlank()) errores["Nombre *"] = "Escribe el nombre del producto."
        if (nombre.length > 100) errores["Nombre *"] = "El nombre admite hasta 100 caracteres."
        if (linea.length > 100) errores["Línea *"] = "La línea admite hasta 100 caracteres."
        if (sku.length > 100) errores["SKU *"] = "El SKU admite hasta 100 caracteres."
        if (formato.length > 100) errores["Formato de presentación *"] = "El formato admite hasta 100 caracteres."
        if (linea.isBlank()) errores["Línea *"] = "Indica la línea del producto."
        if (sku.isBlank()) errores["SKU *"] = "Ingresa el código SKU."
        if (descripcion.isBlank()) errores["Descripción *"] = "Describe las características del producto."
        if (formato.isBlank()) errores["Formato de presentación *"] = "Indica el formato de presentación."
        if (puntoFusion.isBlank()) errores["Temperatura de trabajo *"] = "Escribe la temperatura de trabajo."
        val fluidezValor = fluidez.toIntOrNull()
        if (fluidezValor == null || fluidezValor !in 0..5) {
            errores["Fluidez (0 a 5) *"] = when {
                fluidez.isBlank() -> "Indica un valor de fluidez."
                fluidezValor == null -> "La fluidez debe ser un número entero."
                else -> "La fluidez solo admite valores entre 0 y 5."
            }
        }
        val valoracionInicial = valoracionBase.replace(',', '.').toFloatOrNull()
        val cantidadVotos = votosBase.toIntOrNull()
        if (valoracionInicial == null || valoracionInicial !in 1f..5f) {
            errores["Valoración inicial (1 a 5) *"] = "Ingresa un promedio entre 1 y 5."
        }
        if (cantidadVotos == null || cantidadVotos !in 0..100000) {
            errores["Cantidad de valoraciones iniciales *"] = "Ingresa una cantidad entre 0 y 100000."
        }
        if (!ValidadorCodigoBarras.esValido(codigo)) {
            errores["Código de barras *"] = "Ingresa 13 dígitos con un código de control válido."
        }
        if (errores.isNotEmpty()) { errorCampos(errores); return }
        _erroresCampos.value = emptyMap()
        if (actual != null && actual.nombre == nombre.trim() && actual.linea == linea.trim() &&
            actual.sku == sku.trim() && actual.codigoBarras == codigo.trim() &&
            actual.descripcion == descripcion.trim() && actual.formato == formato.trim() &&
            actual.puntoFusion == puntoFusion.trim() && actual.fluidez == fluidezValor &&
            actual.valoracionBase == valoracionInicial && actual.votosBase == cantidadVotos &&
            actual.imagenUri == imagenUri) {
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
            try {
            val encontrado = repository.buscarProductoPorSku(sku.trim())
            if (encontrado != null && encontrado.id != actual?.id) {
                _mensaje.value = "El SKU ya está registrado en otro producto."
                return@lanzarOperacionGestion
            }
            val nuevoProductoId = repository.guardarProducto(ProductoEntity(
                id = actual?.id ?: 0, sku = sku.trim(), codigoBarras = codigo.trim(),
                nombre = nombre.trim(), linea = linea.trim(), descripcion = descripcion.trim(),
                formato = formato.trim(), puntoFusion = puntoFusion.trim(),
                fluidez = fluidezValor ?: return@lanzarOperacionGestion,
                imagenUri = imagenUri,
                valoracionBase = valoracionInicial ?: return@lanzarOperacionGestion,
                votosBase = cantidadVotos ?: return@lanzarOperacionGestion
            ))
            val confirmacion = if (actual == null) "Producto creado correctamente." else "Producto actualizado correctamente."
            try {
                repository.notificarPorInteres(
                    linea.trim(), "producto", nombre.trim(), autor.id,
                    esActualizacion = actual != null,
                    rutaDestino = "detalle_producto/${actual?.id ?: nuevoProductoId}"
                )
                _mensaje.value = confirmacion
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                val detalle = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudieron enviar las notificaciones.")
                _mensaje.value = "$confirmacion No se pudieron enviar todas las notificaciones. $detalle"
            }
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar el producto. Revisa los datos e inténtalo nuevamente.") }
        }
    }

    fun eliminarProducto(autor: UsuarioEntity, id: Int) {
        if (autor.tipoCuenta != "ADMIN") return
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "el producto")
            }
        ) {
            _mensaje.value = ""
            try {
                repository.eliminarProducto(id)
                _mensaje.value = "Producto eliminado."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                _mensaje.value = mensajeErrorEliminacion(error, "el producto")
            }
        }
    }

    fun guardarCuenta(
        autor: UsuarioEntity,
        cuentaAnterior: UsuarioEntity?,
        primerNombre: String,
        segundoNombre: String,
        primerApellido: String,
        segundoApellido: String,
        razonSocial: String,
        correo: String,
        clave: String,
        telefono: String,
        comuna: String,
        tipo: String,
        region: String,
        rut: String
    ) {
        if (autor.tipoCuenta != "ADMIN") return
        val tipos = listOf("PERSONA", "EMPRESA", "CHEF_INTERNO", "MARKETING", "ADMIN")
        val errores = mutableMapOf<String, String>()
        if (tipo !in tipos) errores["Tipo de cuenta *"] = "Selecciona un perfil válido."
        if (tipo == "EMPRESA") {
            if (razonSocial.trim().length !in 2..100) {
                errores["Razón social *"] = "La razón social debe tener entre 2 y 100 caracteres."
            }
        } else {
            if (primerNombre.trim().length !in 2..40) {
                errores["Primer nombre *"] = "El primer nombre debe tener entre 2 y 40 caracteres."
            }
            if (primerApellido.trim().length !in 2..40) {
                errores["Primer apellido *"] = "El primer apellido debe tener entre 2 y 40 caracteres."
            }
        }
        if (segundoNombre.trim().length > 40) {
            errores["Segundo nombre (Opcional)"] = "El segundo nombre admite hasta 40 caracteres."
        }
        if (segundoApellido.trim().length > 40) {
            errores["Segundo apellido (Opcional)"] = "El segundo apellido admite hasta 40 caracteres."
        }
        if (region !in cl.duoc.mastermartini.domain.model.UbicacionesLocales.regiones) {
            errores["Región de residencia *"] = "Selecciona una región válida."
        } else if (comuna !in cl.duoc.mastermartini.domain.model.UbicacionesLocales.comunasSugeridas(region)) {
            errores["Comuna *"] = "Selecciona una comuna perteneciente a la región."
        }
        val resultadoCorreo = ValidarCorreoUseCase()(correo)
        val resultadoTelefono = ValidarTelefonoUseCase()(telefono)
        if (!resultadoCorreo.esValido) {
            errores["Correo electrónico *"] = resultadoCorreo.mensajeError ?: "Correo no válido."
        }
        if (!resultadoTelefono.exitoso) {
            errores["Teléfono *"] = resultadoTelefono.mensajeError ?: "Teléfono no válido."
        }
        if (cuentaAnterior == null || clave.isNotBlank()) {
            val validacionClave = ValidarContrasenaUseCase()(clave)
            if (!validacionClave.esValido) {
                errores[if (cuentaAnterior == null) "Contraseña *" else "Nueva contraseña (Opcional)"] =
                    validacionClave.mensajeError ?: "Ingresa una contraseña válida."
            }
        }
        val validacionRut = ValidarRutUseCase()(rut)
        if (!validacionRut.esValido) {
            errores["RUT *"] = validacionRut.mensajeError ?: "Ingresa un RUT válido."
        }
        if (errores.isNotEmpty()) {
            errorCampos(errores)
            return
        }
        _erroresCampos.value = emptyMap()
        if (cuentaAnterior != null && clave.isBlank() &&
            cuentaAnterior.primerNombre == primerNombre.trim() &&
            cuentaAnterior.segundoNombre == segundoNombre.trim() &&
            cuentaAnterior.primerApellido == primerApellido.trim() &&
            cuentaAnterior.segundoApellido == segundoApellido.trim() &&
            cuentaAnterior.razonSocial.orEmpty() == (if (tipo == "EMPRESA") razonSocial.trim() else "") &&
            cuentaAnterior.email == correo.trim() && cuentaAnterior.telefono == telefono.trim() &&
            cuentaAnterior.tipoCuenta == tipo &&
            cuentaAnterior.comunaId == cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(comuna) &&
            cuentaAnterior.rutNumero.orEmpty() == cl.duoc.mastermartini.domain.usecase.validation.RutChileno.cuerpo(rut) &&
            cuentaAnterior.rutDv.orEmpty().equals(cl.duoc.mastermartini.domain.usecase.validation.RutChileno.dv(rut), true)) {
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
            try {
            val repetida = repository.buscarPorEmail(correo.trim())
            if (repetida != null && repetida.id != cuentaAnterior?.id) {
                errorCampos(mapOf("Correo electrónico *" to "Este correo ya corresponde a otra cuenta."))
                return@lanzarOperacionGestion
            }
            val registroConRut = repository.buscarPorRut(rut)
            if (registroConRut != null && registroConRut.id != cuentaAnterior?.id) {
                errorCampos(mapOf("RUT *" to "Este RUT ya pertenece a otra cuenta."))
                return@lanzarOperacionGestion
            }
            val esEmpresa = tipo == "EMPRESA"
            repository.guardarUsuario(UsuarioEntity(
                id = cuentaAnterior?.id ?: 0,
                primerNombre = primerNombre.trim(),
                segundoNombre = segundoNombre.trim(),
                primerApellido = primerApellido.trim(),
                segundoApellido = segundoApellido.trim(),
                email = correo.trim(),
                password = clave,
                telefono = telefono.trim(),
                comunaId = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(comuna),
                tipoCuenta = tipo,
                razonSocial = if (esEmpresa) razonSocial.trim() else null,
                rutNumero = cl.duoc.mastermartini.domain.usecase.validation.RutChileno.cuerpo(rut).ifBlank { null },
                rutDv = cl.duoc.mastermartini.domain.usecase.validation.RutChileno.dv(rut).ifBlank { null },
                giroComercial = if (esEmpresa) cuentaAnterior?.giroComercial ?: "Gastronomía" else null,
                esSesionActiva = cuentaAnterior?.esSesionActiva ?: false,
                tamanoNegocio = cuentaAnterior?.tamanoNegocio ?: ""
            ))
            _mensaje.value = if (cuentaAnterior == null) "Cuenta creada correctamente." else "Cuenta actualizada correctamente."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar la cuenta. Revisa los datos e inténtalo nuevamente.") }
        }
    }

    fun eliminarUsuario(autor: UsuarioEntity, usuario: UsuarioEntity) {
        if (autor.tipoCuenta != "ADMIN" || autor.id == usuario.id) {
            _mensaje.value = "No puedes eliminar esta cuenta."
            return
        }
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "la cuenta")
            }
        ) {
            _mensaje.value = ""
            repository.eliminarUsuario(usuario.id)
            _mensaje.value = "Usuario eliminado."
        }
    }

    fun guardarPunto(autor: UsuarioEntity, nombre: String, direccion: String, comuna: String, latitud: String, longitud: String, telefono: String, puntoOriginal: PuntoVentaEntity? = null, empresaAsignada: Int? = null) {
        if (autor.tipoCuenta != "ADMIN") return
        if (empresaAsignada != null && empresaAsignada <= 0) {
            errorCampos(mapOf("Vinculación del local *" to "Selecciona una empresa válida o un local externo."))
            return
        }
        val latitudValidada = latitud.replace(',', '.').toDoubleOrNull()
        val longitudValidada = longitud.replace(',', '.').toDoubleOrNull()
        val errores = mutableMapOf<String, String>()
        if (nombre.isBlank()) errores["Nombre del local *"] = "Escribe el nombre del punto de venta."
        if (direccion.isBlank()) errores["Dirección *"] = "Ingresa calle y número."
        if (comuna.isBlank() || cl.duoc.mastermartini.domain.model.UbicacionesLocales.todasLasComunas().values.none { comuna in it }) {
            errores["Comuna *"] = "Selecciona una comuna válida de Chile."
        }
        if (latitudValidada == null || latitudValidada !in -90.0..90.0) {
            errores["Latitud *"] = "La latitud debe ser un número entre -90 y 90."
        }
        if (longitudValidada == null || longitudValidada !in -180.0..180.0) {
            errores["Longitud *"] = "La longitud debe ser un número entre -180 y 180."
        }
        if (telefono.isNotBlank() && !cl.duoc.mastermartini.domain.usecase.validation.ValidarTelefonoLocalComercial()(telefono)) {
            errores["Teléfono"] = "Ingresa un teléfono de contacto válido."
        }
        if (errores.isNotEmpty()) { errorCampos(errores); return }
        _erroresCampos.value = emptyMap()
        if (puntoOriginal != null && puntoOriginal.nombre == nombre.trim() &&
            puntoOriginal.direccion == direccion.trim() &&
            puntoOriginal.comunaId == cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(comuna) &&
            puntoOriginal.latitud == latitudValidada && puntoOriginal.longitud == longitudValidada &&
            puntoOriginal.telefono == telefono.trim() && puntoOriginal.empresaId == empresaAsignada) {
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
            try {
            if (empresaAsignada != null && !repository.esEmpresaRegistrada(empresaAsignada)) {
                errorCampos(mapOf("Vinculación del local *" to "Selecciona una empresa registrada."))
                return@lanzarOperacionGestion
            }
            repository.guardarPunto(PuntoVentaEntity(
                id = puntoOriginal?.id ?: 0,
                empresaId = empresaAsignada,
                nombre = nombre.trim(), direccion = direccion.trim(), comunaId = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(comuna),
                latitud = latitudValidada ?: return@lanzarOperacionGestion, longitud = longitudValidada ?: return@lanzarOperacionGestion, telefono = telefono.trim()
            ))
            _mensaje.value = if (puntoOriginal == null) "Punto de venta creado." else "Punto de venta actualizado."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar el punto de venta. Revisa los datos e inténtalo nuevamente.") }
        }
    }

    fun eliminarPunto(autor: UsuarioEntity, punto: PuntoVentaEntity) {
        if (autor.tipoCuenta != "ADMIN") return
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.ELIMINAR,
            alError = { error ->
                _mensaje.value = mensajeErrorEliminacion(error, "el punto de venta")
            }
        ) {
            _mensaje.value = ""
            repository.eliminarPunto(punto)
            _mensaje.value = "Punto de venta eliminado."
        }
    }

    fun cambiarProductoEmpresa(autor: UsuarioEntity, empresaId: Int, productoId: Int, vinculado: Boolean) {
        if (autor.tipoCuenta != "ADMIN") return
        viewModelScope.lanzarOperacionGestion(
            if (vinculado) TipoOperacionGestion.ELIMINAR else TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = if (vinculado) mensajeErrorEliminacion(error, "la asociación")
                else cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo asociar el producto.")
            }
        ) {
            _mensaje.value = ""
            if (!repository.esEmpresaRegistrada(empresaId)) {
                _mensaje.value = "Debes seleccionar una empresa registrada."
                return@lanzarOperacionGestion
            }
            if (vinculado) {
                repository.desvincularProducto(empresaId, productoId)
                _mensaje.value = "Producto retirado de la empresa."
            } else {
                repository.vincularProducto(empresaId, productoId)
                _mensaje.value = "Producto agregado a la empresa."
            }
        }
    }

    fun guardarOfertaEmpresa(
        autor: UsuarioEntity,
        empresaId: Int,
        productoId: Int,
        precio: String,
        observaciones: String
    ) {
        if (autor.tipoCuenta != "ADMIN") {
            _mensaje.value = "No tienes permiso para modificar esta oferta."
            return
        }
        val valor = precio.toIntOrNull()
        val errores = mutableMapOf<String, String>()
        if (valor == null || valor < 0) {
            errores["Precio referencial *"] = "El precio debe ser un número entero igual o mayor que cero."
        }
        if (observaciones.length > 100) {
            errores["Observaciones"] = "Las observaciones admiten un máximo de 100 caracteres."
        }
        if (errores.isNotEmpty()) {
            errorCampos(errores)
            return
        }
        _erroresCampos.value = emptyMap()
        viewModelScope.lanzarOperacionGestion(
            TipoOperacionGestion.GUARDAR,
            alError = { error ->
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo completar el guardado.")
            }
        ) {
            _mensaje.value = ""
            try {
                repository.guardarOfertaProducto(empresaId, productoId, valor ?: 0, observaciones.trim())
                _mensaje.value = "Oferta actualizada correctamente."
            } catch (cancelacion: kotlinx.coroutines.CancellationException) { throw cancelacion }
              catch (error: Exception) { _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo guardar la oferta. Inténtalo nuevamente.") }
        }
    }

    fun eliminarTodasMisNotificaciones(usuarioId: Int) {
        viewModelScope.launch {
            try {
                repository.eliminarNotificaciones(usuarioId)
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo actualizar la notificación.")
            }
        }
    }

    fun marcarNotificacionesLeidas(usuarioId: Int) {
        viewModelScope.launch {
            try {
                repository.marcarNotificacionesLeidas(usuarioId)
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo actualizar la notificación.")
            }
        }
    }

    fun eliminarNotificacion(usuarioId: Int, id: Int) {
        viewModelScope.launch {
            try {
                repository.eliminarNotificacion(usuarioId, id)
            } catch (cancelacion: kotlinx.coroutines.CancellationException) {
                throw cancelacion
            } catch (error: Exception) {
                _mensaje.value = cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo actualizar la notificación.")
            }
        }
    }
}
