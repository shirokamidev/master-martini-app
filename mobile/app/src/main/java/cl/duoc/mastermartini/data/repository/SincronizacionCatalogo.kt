package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.local.room.entity.*
import cl.duoc.mastermartini.data.remote.RetrofitInstance
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class SincronizacionCatalogo(private val database: BaseDatosAplicacion, private val remoto: RecursosRemotos = RecursosRemotos(RetrofitInstance.apiPublica)) {
    private val identificadores = database.identificadorRemotoDao()

    suspend fun sincronizar() = mutex.withLock {
        val categoriasProductos = remoto.listar("categorias-productos")
        val categoriasRecetas = remoto.listar("categorias-recetas")
        val categoriasContenido = remoto.listar("categorias-contenidos")
        val productos = remoto.listar("productos")
        val recetas = remoto.listar("recetas")
        val contenidos = remoto.listar("contenidos")
        val modulos = remoto.listar("modulos")
        val puntos = remoto.listar("puntos-venta")
        val ofertas = remoto.listar("productos-empresas")
        val empresas = remoto.listarEmpresasPublicas()
        database.withTransaction {
            for (empresa in empresas) {
                val correo = empresa.texto("correo")
                val comuna = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(empresa.texto("comuna"))
                if (correo.isBlank() || comuna <= 0) {
                    continue
                }
                val anterior = database.usuarioDao().buscarPorEmail(correo)
                if (anterior == null) {
                    database.usuarioDao().guardarUsuario(UsuarioEntity(
                        email = correo,
                        password = "",
                        telefono = "",
                        comunaId = comuna,
                        tipoCuenta = "EMPRESA",
                        razonSocial = empresa.texto("razonSocial")
                    ))
                } else if (anterior.tipoCuenta == "EMPRESA") {
                    database.usuarioDao().guardarUsuario(anterior.copy(
                        razonSocial = empresa.texto("razonSocial"), comunaId = comuna
                    ))
                }
            }
            for (categoria in categoriasProductos) {
                database.categoriaProductoDao().guardar(CategoriaProductoEntity(nombre = categoria.texto("nombre")))
            }
            for (categoria in categoriasRecetas) {
                database.categoriaRecetaDao().guardar(CategoriaRecetaEntity(nombre = categoria.texto("nombre")))
            }
            for (categoria in categoriasContenido) {
                database.categoriaContenidoDao().insertar(CategoriaContenidoEntity(tipo = categoria.texto("tipo"), nombre = categoria.texto("nombre")))
            }
            retirarEliminados("modulos", modulos) { database.moduloCursoDao().eliminarModulo(it) }
            retirarEliminados("contenidos", contenidos) { database.contenidoTecnicoDao().eliminar(it) }
            retirarEliminados("recetas", recetas) { database.recetaDao().eliminar(it) }
            retirarEliminados("productos", productos) { database.productoDao().eliminar(it) }
            for (producto in productos) {
                guardarProducto(producto)
            }
            for (receta in recetas) {
                guardarReceta(receta)
            }
            for (contenido in contenidos) {
                guardarContenido(contenido)
            }
            for (modulo in modulos) {
                guardarModulo(modulo)
            }
            retirarEliminados("puntos-venta", puntos) { local ->
                val punto = database.puntoVentaDao().obtenerTodos().first().firstOrNull { it.id == local }
                if (punto != null) {
                    database.puntoVentaDao().eliminar(punto)
                }
            }
            for (punto in puntos) {
                val id = punto.idMongo()
                val dao = database.puntoVentaDao()
                val anterior = dao.obtenerTodos().first().firstOrNull { it.nombre == punto.texto("nombre") && it.direccion == punto.texto("direccion") }
                val local = idLocal("puntos-venta", id, anterior?.id)
                val comuna = cl.duoc.mastermartini.domain.model.UbicacionesLocales.idComuna(punto.texto("comuna"))
                if (comuna > 0) {
                    val guardado = dao.guardar(PuntoVentaEntity(local, database.usuarioDao().buscarPorEmail(punto.texto("empresaId"))?.id,
                        punto.texto("nombre"), punto.texto("direccion"), comuna, punto.texto("latitud").toDouble(), punto.texto("longitud").toDouble(), punto.texto("telefono")))
                    vincular("puntos-venta", id, if (local > 0) local else guardado.toInt())
                }
            }
            val daoOfertas = database.productoEmpresaDao()
            val relaciones = mutableListOf<ProductoEmpresaEntity>()
            for (oferta in ofertas) {
                val empresa = database.usuarioDao().buscarPorEmail(oferta.texto("empresaId")) ?: continue
                val producto = identificadores.buscarRemoto("productos", oferta.texto("productoId")) ?: continue
                relaciones.add(ProductoEmpresaEntity(empresaId = empresa.id, productoId = producto.idLocal, precioReferencial = oferta.entero("precioReferencial"), observaciones = oferta.texto("observaciones")))
            }
            for (anterior in daoOfertas.obtenerTodos().first()) {
                if (relaciones.none { it.empresaId == anterior.empresaId && it.productoId == anterior.productoId }) {
                    daoOfertas.quitar(anterior.empresaId, anterior.productoId)
                }
            }
            for (relacion in relaciones) {
                daoOfertas.guardar(relacion)
            }
            val daoCategoriasProducto = database.categoriaProductoDao()
            for (categoria in daoCategoriasProducto.observarCategorias().first()) {
                if (categoriasProductos.none { it.texto("nombre") == categoria.nombre } &&
                    database.productoDao().contarPorLinea(categoria.nombre) == 0) {
                    daoCategoriasProducto.eliminar(categoria.id)
                }
            }
            val daoCategoriasReceta = database.categoriaRecetaDao()
            for (categoria in daoCategoriasReceta.observarTodas().first()) {
                if (categoriasRecetas.none { it.texto("nombre") == categoria.nombre } &&
                    database.recetaDao().obtenerTodas().first().none { it.categoria == categoria.nombre }) {
                    daoCategoriasReceta.eliminar(categoria.id)
                }
            }
            val daoCategoriasContenido = database.categoriaContenidoDao()
            for (categoria in daoCategoriasContenido.observar().first()) {
                if (categoriasContenido.none { it.texto("nombre") == categoria.nombre && it.texto("tipo") == categoria.tipo } &&
                    database.contenidoTecnicoDao().contarPorCategoria(categoria.tipo, categoria.nombre) == 0) {
                    daoCategoriasContenido.eliminar(categoria)
                }
            }
        }
    }

    private suspend fun idLocal(recurso: String, id: String, candidato: Int?): Int {
        val guardado = identificadores.buscarRemoto(recurso, id)
        if (guardado != null) {
            return guardado.idLocal
        }
        if (candidato != null && candidato > 0 && identificadores.buscarLocal(recurso, candidato) == null) {
            return candidato
        }
        return 0
    }

    private suspend fun vincular(recurso: String, id: String, local: Int) {
        if (local <= 0) {
            throw ErrorServicio("No se pudo identificar el registro local.")
        }
        if (identificadores.buscarRemoto(recurso, id) == null) {
            identificadores.guardar(IdentificadorRemotoEntity(recurso, id, local))
        }
    }

    private suspend fun guardarProducto(datos: JsonObject) {
        val id = datos.idMongo()
        val dao = database.productoDao()
        val anterior = dao.buscarPorSku(datos.texto("sku"))
        val local = idLocal("productos", id, anterior?.id)
        val linea = datos.texto("linea")
        database.categoriaProductoDao().guardar(CategoriaProductoEntity(nombre = linea))
        val resultado = dao.guardar(ProductoEntity(
            id = local,
            sku = datos.texto("sku"),
            codigoBarras = datos.texto("codigoBarras"),
            nombre = datos.texto("nombre"),
            linea = linea,
            descripcion = datos.texto("descripcion"),
            formato = datos.texto("formato"),
            puntoFusion = datos.texto("puntoFusion"),
            fluidez = datos.entero("fluidez"),
            valoracionBase = datos.texto("valoracionBase").toFloatOrNull() ?: 0f,
            votosBase = datos.entero("votosBase"),
            imagenUri = datos.multimedia("imagenUri")
        ))
        vincular("productos", id, if (local > 0) local else resultado.toInt())
    }

    private suspend fun guardarReceta(datos: JsonObject) {
        val id = datos.idMongo()
        val dao = database.recetaDao()
        val anterior = dao.obtenerTodas().first().firstOrNull { it.titulo == datos.texto("titulo") }
        val local = idLocal("recetas", id, anterior?.id)
        val categoria = datos.texto("categoria")
        database.categoriaRecetaDao().guardar(CategoriaRecetaEntity(nombre = categoria))
        val resultado = dao.guardar(RecetaEntity(
            id = local,
            titulo = datos.texto("titulo"),
            categoria = categoria,
            duracionMinutos = datos.entero("duracionMinutos"),
            dificultad = datos.texto("dificultad"),
            rendimientoPorciones = datos.entero("rendimientoPorciones", 10),
            productoEstrella = datos.texto("productoEstrella"),
            ingredientes = datos.texto("ingredientes"),
            pasoAPaso = datos.texto("pasoAPaso"),
            descripcion = datos.texto("descripcion"),
            autorUsuarioId = database.usuarioDao().buscarPorEmail(datos.texto("autorUsuarioId"))?.id,
            imagenUri = datos.multimedia("imagenUri"),
            videoUri = datos.multimedia("videoUri"),
            fechaPublicacion = datos.texto("fechaPublicacion").toLongOrNull() ?: 0L
        ))
        vincular("recetas", id, if (local > 0) local else resultado.toInt())
    }

    private suspend fun guardarContenido(datos: JsonObject) {
        val id = datos.idMongo()
        val dao = database.contenidoTecnicoDao()
        val tipo = datos.texto("tipo")
        val titulo = datos.texto("titulo")
        val categoria = datos.texto("categoria")
        val anterior = dao.buscarDuplicado(tipo, titulo)
        val local = idLocal("contenidos", id, anterior?.id)
        database.categoriaContenidoDao().insertar(CategoriaContenidoEntity(tipo = tipo, nombre = categoria))
        val resultado = dao.guardar(ContenidoTecnicoEntity(
            id = local,
            tipo = tipo,
            titulo = titulo,
            categoria = categoria,
            descripcion = datos.texto("descripcion"),
            duracionMinutos = datos.entero("duracionMinutos"),
            dificultad = datos.texto("dificultad"),
            imagenUri = datos.multimedia("imagenUri"),
            videoUri = datos.multimedia("videoUri"),
            publicado = datos.texto("publicado") != "false",
            autorUsuarioId = database.usuarioDao().buscarPorEmail(datos.texto("autorUsuarioId"))?.id,
            contenidoDetallado = datos.texto("contenidoDetallado")
        ))
        vincular("contenidos", id, if (local > 0) local else resultado.toInt())
    }

    private suspend fun guardarModulo(datos: JsonObject) {
        val id = datos.idMongo()
        val curso = identificadores.buscarRemoto("contenidos", datos.texto("cursoId"))
            ?: throw ErrorServicio("No se encontró el curso del módulo.")
        val dao = database.moduloCursoDao()
        val orden = datos.entero("orden")
        val anterior = dao.observarModulos(curso.idLocal).first().firstOrNull { it.orden == orden }
        val local = idLocal("modulos", id, anterior?.id)
        dao.guardarModulo(ModuloCursoEntity(
            id = local,
            cursoId = curso.idLocal,
            orden = orden,
            titulo = datos.texto("titulo"),
            descripcion = datos.texto("descripcion"),
            videoUri = datos.multimedia("videoUri"),
            imagenUri = datos.multimedia("imagenUri")
        ))
        val guardado = dao.observarModulos(curso.idLocal).first().firstOrNull { it.orden == orden }
            ?: throw ErrorServicio("No se pudo guardar el módulo.")
        vincular("modulos", id, guardado.id)
    }

    private suspend fun retirarEliminados(recurso: String, documentos: List<JsonObject>, eliminar: suspend (Int) -> Unit) {
        val ids = documentos.map { it.idMongo() }.toSet()
        for (registro in identificadores.listar(recurso)) {
            if (registro.idRemoto !in ids) {
                eliminar(registro.idLocal)
                identificadores.eliminar(recurso, registro.idRemoto)
            }
        }
    }

    companion object {
        private val mutex = Mutex()
    }
}
