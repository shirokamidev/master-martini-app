package cl.duoc.mastermartini.data.repository

import androidx.room.withTransaction
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.notification.TipoNotificacion
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEmpresaEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity


class GestionRepository(
    private val database: BaseDatosAplicacion,
    private val context: android.content.Context? = null
) {
    private suspend fun permiteTipo(usuarioId: Int, tipo: String): Boolean {
        if (usuarioId <= 0) return false
        val aplicacion = context ?: return true
        val preferencias = PreferenciasUsuario(aplicacion)
        return when (tipo) {
            TipoNotificacion.RESPUESTA -> true
            TipoNotificacion.INTERESES -> preferencias.obtenerAvisosIntereses(usuarioId).first()
            else -> preferencias.obtenerAvisosNovedades(usuarioId).first()
        }
    }

    private suspend fun mostrarAvisoSistema(usuarioId: Int, notificacionId: Long, titulo: String, descripcion: String) {
        val aplicacion = context ?: return
        if (usuarioId <= 0) return
        val preferencias = cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario(aplicacion)
        if (preferencias.sesionActivaId.first() != usuarioId) return
        val enviado = cl.duoc.mastermartini.data.notification.EmisorNotificacionesLocales(aplicacion)
            .show(notificacionId.toInt(), titulo, descripcion)
        if (enviado) {
            val aviso = database.notificacionDao().pendientesSistema(usuarioId).firstOrNull { it.id == notificacionId.toInt() }
            if (aviso != null) database.notificacionDao().registrarEntregaSistema(usuarioId, aviso)
        }
    }

    val usuarios = combine(database.usuarioDao().obtenerTodos(), database.interesesDao().observarUsuariosIntereses()) { usuarios, relaciones ->
        usuarios.map { usuario ->
            usuario.apply { interesesContenido = relaciones.filter { it.usuarioId == id }.joinToString(", ") { it.nombre } }
        }
    }
    val productos = database.productoDao().obtenerTodos()
    val recetas = database.recetaDao().obtenerTodas()
    val contenidosTecnicos = database.contenidoTecnicoDao().observarTodos()
    val categoriasReceta = database.categoriaRecetaDao().observarTodas()
    val puntosVenta = database.puntoVentaDao().obtenerTodos()
    val productosEmpresa = database.productoEmpresaDao().obtenerTodos()
    val usuarioActual = database.usuarioDao().obtenerUsuario()

    fun notificaciones(usuarioId: Int) = database.notificacionDao().observar(usuarioId)
    suspend fun buscarContenidoTecnico(id: Int) = database.contenidoTecnicoDao().obtenerPorId(id)

    suspend fun guardarCategoria(categoria: CategoriaRecetaEntity): Long {
        val id = database.categoriaRecetaDao().guardar(categoria)
        if (id > 0) SincronizadorCategoriasSeguidas.sincronizar(database)
        return id
    }
    suspend fun buscarCategoria(nombre: String) = database.categoriaRecetaDao().buscarPorNombre(nombre)
    suspend fun actualizarCategoria(categoria: CategoriaRecetaEntity, nombre: String): Boolean {
        val actualizada = database.withTransaction {
            val filas = database.categoriaRecetaDao().actualizarNombre(categoria.id, nombre)
            if (filas > 0 && categoria.nombre != nombre) {
                database.recetaDao().renombrarCategoria(categoria.nombre, nombre)
            }
            filas > 0
        }
        if (actualizada) SincronizadorCategoriasSeguidas.sincronizar(database, categoria.nombre, nombre)
        return actualizada
    }
    suspend fun eliminarCategoria(id: Int) {
        database.categoriaRecetaDao().eliminar(id)
        SincronizadorCategoriasSeguidas.sincronizar(database)
    }
    suspend fun guardarReceta(receta: RecetaEntity) = database.recetaDao().guardar(receta)
    suspend fun eliminarReceta(id: Int) = database.recetaDao().eliminar(id)
    suspend fun buscarProductoPorSku(sku: String) = database.productoDao().buscarPorSku(sku)
    suspend fun guardarProducto(producto: ProductoEntity) = database.productoDao().guardar(producto)
    suspend fun eliminarProducto(id: Int) {
        database.productoEmpresaDao().desvincularProducto(id)
        database.productoDao().eliminar(id)
    }
    suspend fun guardarUsuario(usuario: UsuarioEntity): Long {
        return database.usuarioDao().guardarUsuario(usuario)
    }
    suspend fun buscarPorEmail(email: String) = database.usuarioDao().buscarPorEmail(email)
    suspend fun esEmpresaRegistrada(empresaId: Int): Boolean {
        val cuenta = database.usuarioDao().obtenerPorId(empresaId)
        return cuenta != null && cuenta.tipoCuenta == "EMPRESA"
    }
    suspend fun buscarPorRut(rut: String): UsuarioEntity? {
        val normalizado = rut.replace(".", "").replace("-", "").replace(" ", "").uppercase()
        return database.usuarioDao().buscarPorRutNormalizado(normalizado)
    }
    suspend fun eliminarUsuario(id: Int) {
        database.withTransaction {
            database.productoEmpresaDao().desvincularEmpresa(id)
            database.puntoVentaDao().eliminarPorEmpresa(id)
            database.favoritoDao().eliminarPorUsuario(id)
            database.notificacionDao().eliminarPorUsuario(id)
            database.usuarioDao().eliminar(id)
        }
    }
    suspend fun guardarPunto(punto: PuntoVentaEntity) = database.puntoVentaDao().guardar(punto)
    suspend fun eliminarPunto(punto: PuntoVentaEntity) = database.puntoVentaDao().eliminar(punto)
    suspend fun vincularProducto(empresaId: Int, productoId: Int) =
        database.productoEmpresaDao().guardar(ProductoEmpresaEntity(empresaId = empresaId, productoId = productoId))
    suspend fun guardarOfertaProducto(
        empresaId: Int,
        productoId: Int,
        precioReferencial: Int,
        observaciones: String
    ) = database.productoEmpresaDao().guardar(
        ProductoEmpresaEntity(empresaId = empresaId, productoId = productoId, precioReferencial = precioReferencial, observaciones = observaciones)
    )

    suspend fun desvincularProducto(empresaId: Int, productoId: Int) =
        database.productoEmpresaDao().quitar(empresaId, productoId)
    suspend fun notificarGeneral(titulo: String, descripcion: String, rutaDestino: String = "") {
        val id = database.notificacionDao().guardar(
            NotificacionEntity(usuarioId = null, titulo = titulo, descripcion = descripcion, tipo = TipoNotificacion.NOVEDADES, rutaDestino = rutaDestino)
        )
        val usuario = database.usuarioDao().obtenerUsuario().first()
        if (usuario != null && permiteTipo(usuario.id, TipoNotificacion.NOVEDADES)) {
            mostrarAvisoSistema(usuario.id, id, titulo, descripcion)
        }
    }

    suspend fun notificar(
        usuarioId: Int,
        titulo: String,
        descripcion: String,
        tipo: String = TipoNotificacion.NOVEDADES,
        rutaDestino: String = ""
    ) {
        if (!permiteTipo(usuarioId, tipo)) return
        val id = database.notificacionDao().guardar(
            NotificacionEntity(usuarioId = usuarioId, titulo = titulo, descripcion = descripcion, tipo = tipo, rutaDestino = rutaDestino)
        )
        mostrarAvisoSistema(usuarioId, id, titulo, descripcion)
    }

    suspend fun notificarPorInteres(
        categoria: String,
        tipoContenido: String,
        titulo: String,
        autorId: Int,
        esActualizacion: Boolean = false,
        rutaDestino: String = ""
    ) {
        val categoriaNormalizada = categoria.trim()
        val usuarios = database.interesesDao().obtenerUsuariosQueSiguen(categoriaNormalizada)
        val encabezado = if (esActualizacion) "Actualización de $tipoContenido en $categoriaNormalizada"
            else "Nuevo $tipoContenido en $categoriaNormalizada"
        val descripcion = if (esActualizacion)
            "Se actualizó «$titulo» en una categoría que sigues."
        else "Se publicó «$titulo» en una categoría que sigues."
        for (usuarioId in usuarios.distinct()) {
            if (usuarioId != autorId) {
                notificar(usuarioId, encabezado, descripcion, TipoNotificacion.INTERESES, rutaDestino)
            }
        }
    }
    suspend fun marcarNotificacionesLeidas(usuarioId: Int) = database.notificacionDao().marcarLeidas(usuarioId)
    suspend fun eliminarNotificacion(usuarioId: Int, id: Int) = database.notificacionDao().ocultarParaUsuario(usuarioId, id)
    suspend fun eliminarNotificaciones(usuarioId: Int) = database.notificacionDao().ocultarTodasParaUsuario(usuarioId)
}
