package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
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
    private val context: android.content.Context? = null,
    private val catalogoRemoto: CatalogoRemoto = CatalogoRemoto()
) {
    private val gestionRemota = GestionRemota(database, context = context)
    private val remoto = RecursosRemotos()
    private val comunicaciones = ComunicacionesRemotas(database, context = context)
    private suspend fun permiteTipo(usuarioId: Int, tipo: String): Boolean {
        if (usuarioId <= 0) return false
        val aplicacion = context ?: return true
        val preferencias = PreferenciasUsuario(aplicacion)
        return when (tipo) {
            TipoNotificacion.RESPUESTA -> true
            TipoNotificacion.FAVORITOS -> false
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
        usuarios.filter { it.activa }.map { usuario ->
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

    suspend fun guardarFotoPerfil(usuarioId: Int, ruta: String): String {
        val usuario = database.usuarioDao().obtenerPorId(usuarioId)
            ?: throw ErrorServicio("No se encontró el usuario.")
        val perfil = gestionRemota.buscar("perfiles", "correo", usuario.email)
            ?: throw ErrorServicio("No se encontró el perfil.")
        val imagen = gestionRemota.publicarArchivo(ruta)
        perfil.addProperty("imagenUri", imagen)
        remoto.guardar("perfiles", perfil, perfil.idMongo())
        return cl.duoc.mastermartini.data.remote.ArchivoRemoto.publica(imagen)
    }

    suspend fun guardarCategoria(categoria: CategoriaRecetaEntity): Long {
        gestionRemota.categoria("categorias-recetas", categoria.nombre)
        val id = database.categoriaRecetaDao().guardar(categoria)
        if (id > 0) SincronizadorCategoriasSeguidas.sincronizar(database)
        return id
    }
    suspend fun buscarCategoria(nombre: String) = database.categoriaRecetaDao().buscarPorNombre(nombre)
    suspend fun actualizarCategoria(categoria: CategoriaRecetaEntity, nombre: String): Boolean {
        gestionRemota.categoria("categorias-recetas", nombre, categoria.nombre)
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
        val categoria = categoriasReceta.first().firstOrNull { it.id == id } ?: throw ErrorServicio("Categoría inexistente.")
        gestionRemota.eliminarCategoria("categorias-recetas", categoria.nombre)
        database.categoriaRecetaDao().eliminar(id)
        SincronizadorCategoriasSeguidas.sincronizar(database)
    }
    suspend fun guardarReceta(receta: RecetaEntity) = gestionRemota.guardarReceta(receta)
    suspend fun eliminarReceta(id: Int) {
        gestionRemota.eliminar("recetas", id)
        database.recetaDao().eliminar(id)
    }
    suspend fun buscarProductoPorSku(sku: String) = database.productoDao().buscarPorSku(sku)
    suspend fun guardarProducto(producto: ProductoEntity): Long {
        val anterior = if (producto.id > 0) database.productoDao().obtenerPorId(producto.id) else null
        if (producto.id > 0 && anterior == null) {
            throw ErrorServicio("No se encontró el producto.")
        }
        val identificadores = database.identificadorRemotoDao()
        val idRemoto = identificadores.buscarLocal("productos", producto.id)?.idRemoto
        val imagen = gestionRemota.publicarArchivo(producto.imagenUri)
        val guardado = catalogoRemoto.guardarProducto(producto.copy(imagenUri = imagen), anterior?.sku, idRemoto)
        val remoto = guardado.idMongo()
        return database.withTransaction {
            val resultado = database.productoDao().guardar(producto.copy(imagenUri = cl.duoc.mastermartini.data.remote.ArchivoRemoto.publica(imagen)))
            val local = if (producto.id > 0) producto.id else resultado.toInt()
            if (identificadores.buscarRemoto("productos", remoto) == null) {
                identificadores.guardar(cl.duoc.mastermartini.data.local.room.entity.IdentificadorRemotoEntity("productos", remoto, local))
            }
            local.toLong()
        }
    }
    suspend fun eliminarProducto(id: Int) {
        val producto = database.productoDao().obtenerPorId(id)
            ?: throw ErrorServicio("No se encontró el producto.")
        val identificadores = database.identificadorRemotoDao()
        val remoto = identificadores.buscarLocal("productos", id)?.idRemoto
        catalogoRemoto.eliminarProducto(producto.sku, remoto)
        database.withTransaction {
            database.productoEmpresaDao().desvincularProducto(id)
            database.productoDao().eliminar(id)
            if (remoto != null) {
                identificadores.eliminar("productos", remoto)
            }
        }
    }
    suspend fun guardarUsuario(usuario: UsuarioEntity): Long {
        val anterior = if (usuario.id > 0) database.usuarioDao().obtenerPorId(usuario.id) else null
        if (anterior != null && (!anterior.email.equals(usuario.email, true) || anterior.tipoCuenta != usuario.tipoCuenta)) {
            throw ErrorServicio("El correo y el rol de una cuenta existente no se pueden modificar.")
        }
        val cuenta = remoto.listar("cuentas").firstOrNull { it.texto("correo").equals(usuario.email, true) }
        val perfil = remoto.listar("perfiles").firstOrNull { it.texto("correo").equals(usuario.email, true) }
        val datosCuenta = com.google.gson.JsonObject().apply {
            addProperty("correo", usuario.email)
            addProperty("nombre", usuario.nombre)
            addProperty("rol", usuario.tipoCuenta)
            if (usuario.password.isNotBlank()) {
                addProperty("clave", usuario.password)
            }
        }
        if (cuenta?.texto("activa") == "false") {
            throw ErrorServicio("La cuenta está desactivada.")
        }
        if (anterior == null && cuenta != null && perfil != null) {
            throw ErrorServicio("Este correo ya está registrado.")
        }
        if (cuenta == null || perfil != null) {
            remoto.guardar("cuentas", datosCuenta, cuenta?.idMongo())
        }
        val datos = gestionRemota.datos(usuario).apply {
            remove("password")
            remove("esSesionActiva")
            remove("activa")
            remove("interesesContenido")
            addProperty("usuarioId", usuario.email)
            addProperty("correo", usuario.email)
            addProperty("nombre", usuario.nombre)
            addProperty("comuna", usuario.comuna)
        }
        remoto.guardar("perfiles", datos, perfil?.idMongo())
        return database.usuarioDao().guardarUsuario(usuario.copy(password = ""))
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
        val correo = gestionRemota.correo(id)
        val cuenta = remoto.listar("cuentas").firstOrNull { it.texto("correo").equals(correo, true) }
            ?: throw ErrorServicio("No se encontró la cuenta.")
        remoto.eliminar("cuentas", cuenta.idMongo())
        database.usuarioDao().marcarActiva(id, false)
    }
    suspend fun guardarPunto(punto: PuntoVentaEntity): Long {
        val datos = gestionRemota.datos(punto)
        datos.addProperty("empresaId", gestionRemota.correo(punto.empresaId))
        datos.addProperty("comuna", punto.comuna)
        val remoto = gestionRemota.guardar("puntos-venta", punto.id, datos)
        val resultado = database.puntoVentaDao().guardar(punto)
        val local = if (punto.id > 0) punto.id else resultado.toInt()
        gestionRemota.vincular("puntos-venta", remoto, local)
        return local.toLong()
    }
    suspend fun eliminarPunto(punto: PuntoVentaEntity) {
        gestionRemota.eliminar("puntos-venta", punto.id)
        database.puntoVentaDao().eliminar(punto)
    }
    suspend fun vincularProducto(empresaId: Int, productoId: Int) = guardarOfertaProducto(empresaId, productoId, 0, "")

    suspend fun guardarOfertaProducto(empresaId: Int, productoId: Int, precioReferencial: Int, observaciones: String) {
        val correo = gestionRemota.correo(empresaId)
        val producto = gestionRemota.id("productos", productoId)
        val existente = remoto.listar("productos-empresas").firstOrNull { it.texto("empresaId") == correo && it.texto("productoId") == producto }
        val datos = com.google.gson.JsonObject().apply {
            addProperty("empresaId", correo)
            addProperty("productoId", producto)
            addProperty("empresaCorreo", correo)
            addProperty("productoSku", database.productoDao().obtenerPorId(productoId)?.sku)
            addProperty("precioReferencial", precioReferencial)
            addProperty("observaciones", observaciones)
        }
        remoto.guardar("productos-empresas", datos, existente?.idMongo())
        database.productoEmpresaDao().guardar(ProductoEmpresaEntity(empresaId = empresaId, productoId = productoId, precioReferencial = precioReferencial, observaciones = observaciones))
    }

    suspend fun desvincularProducto(empresaId: Int, productoId: Int) {
        val correo = gestionRemota.correo(empresaId)
        val producto = gestionRemota.id("productos", productoId)
        val existente = remoto.listar("productos-empresas").firstOrNull { it.texto("empresaId") == correo && it.texto("productoId") == producto }
            ?: throw ErrorServicio("Relación inexistente.")
        remoto.eliminar("productos-empresas", existente.idMongo())
        database.productoEmpresaDao().quitar(empresaId, productoId)
    }
    suspend fun notificarGeneral(titulo: String, descripcion: String, rutaDestino: String = "") {
        val id = comunicaciones.notificar(null,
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
        if (tipo == TipoNotificacion.FAVORITOS) return
        val id = comunicaciones.notificar(usuarioId,
            NotificacionEntity(usuarioId = usuarioId, titulo = titulo, descripcion = descripcion, tipo = tipo, rutaDestino = rutaDestino)
        )
        if (permiteTipo(usuarioId, tipo)) mostrarAvisoSistema(usuarioId, id, titulo, descripcion)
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
    suspend fun marcarNotificacionesLeidas(usuarioId: Int) {
        for (aviso in notificaciones(usuarioId).first()) {
            comunicaciones.lectura(usuarioId, aviso.id, true, false)
        }
        database.notificacionDao().marcarLeidas(usuarioId)
    }
    suspend fun eliminarNotificacion(usuarioId: Int, id: Int) {
        comunicaciones.lectura(usuarioId, id, false, true)
        database.notificacionDao().ocultarParaUsuario(usuarioId, id)
        context?.let { cl.duoc.mastermartini.data.notification.EmisorNotificacionesLocales(it).cancelar(id) }
    }
    suspend fun eliminarNotificaciones(usuarioId: Int) {
        for (aviso in notificaciones(usuarioId).first()) {
            comunicaciones.lectura(usuarioId, aviso.id, false, true)
            context?.let { cl.duoc.mastermartini.data.notification.EmisorNotificacionesLocales(it).cancelar(aviso.id) }
        }
        database.notificacionDao().ocultarTodasParaUsuario(usuarioId)
    }
}
