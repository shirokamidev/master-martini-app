package cl.duoc.mastermartini.data.local.room

import android.content.Context
import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario
import cl.duoc.mastermartini.data.local.room.entity.CategoriaContenidoEntity
import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.RolEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity
import cl.duoc.mastermartini.data.repository.SincronizadorCategoriasSeguidas
import cl.duoc.mastermartini.domain.model.UbicacionesLocales
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal object InicializadorDatos {
    private val mutex = Mutex()

    suspend fun cargar(database: BaseDatosAplicacion, context: Context) {
        mutex.withLock {
            val preferencias = PreferenciasUsuario(context.applicationContext)
            if (preferencias.datosBaseInicializados.first()) {
                return@withLock
            }
            database.withTransaction {
                val ubicacionesDao = database.ubicacionesDao()
                if (ubicacionesDao.contarRegiones() < 16 || ubicacionesDao.contarComunas() < 346) {
                    ubicacionesDao.guardarRegiones(CatalogoUbicacionesInicial.regiones())
                    ubicacionesDao.guardarComunas(CatalogoUbicacionesInicial.comunas())
                }
                database.rolesDao().insertar(
                    listOf(
                        RolEntity(1, "ADMIN", "Administrador"),
                        RolEntity(2, "MARKETING", "Marketing"),
                        RolEntity(3, "CHEF_INTERNO", "Chef interno"),
                        RolEntity(4, "PERSONA", "Persona natural"),
                        RolEntity(5, "EMPRESA", "Empresa")
                    )
                )
                cargarUsuarios(database)
            }
            if (database.contenidoTecnicoDao().contar() == 0) {
                val contenidos = ContenidoTecnicoInicial.obtener()
                contenidos.map { it.tipo to it.categoria }.distinct().forEach { (tipo, nombre) ->
                    database.categoriaContenidoDao().insertar(CategoriaContenidoEntity(tipo = tipo, nombre = nombre))
                }
                database.contenidoTecnicoDao().insertarIniciales(contenidos)
            }
            database.withTransaction {
                PuntosVentaIniciales.obtener().forEach { punto ->
                    database.puntoVentaDao().guardar(punto)
                }
                val faltanProductos = database.productoDao().contar() == 0
                val faltanRecetas = database.recetaDao().contar() == 0
                if (faltanProductos || faltanRecetas) {
                    if (faltanProductos) {
                        DatosIniciales.productos().map { it.linea }.distinct().forEach { nombre ->
                            database.categoriaProductoDao().guardar(CategoriaProductoEntity(nombre = nombre))
                        }
                    }
                    if (faltanRecetas) {
                        DatosIniciales.recetas().map { it.categoria }.distinct().forEach { nombre ->
                            database.categoriaRecetaDao().guardar(
                                CategoriaRecetaEntity(nombre = nombre)
                            )
                        }
                    }
                    cargarCatalogo(database, faltanProductos, faltanRecetas)
                }
                val usuariosParaValoraciones = listOf(
                    "matias.reyes@tallerlavina.cl",
                    "sebastian.munoz@chocolateriaquillay.cl",
                    "benjamin.aliste@mastermartini.cl",
                    "jesus.amaya@mastermartini.cl",
                    "valentina.rojas@mastermartini.cl"
                ).mapNotNull { correo -> database.usuarioDao().buscarPorEmail(correo)?.id }
                if (faltanRecetas) {
                    database.recetaDao().obtenerTodas().first().forEachIndexed { indiceReceta, receta ->
                        val puntuaciones = when (indiceReceta) {
                            0 -> listOf(5, 5, 5, 4, 5)
                            1 -> listOf(5, 4, 5, 4, 5)
                            2 -> listOf(5, 5, 4, 5, 4)
                            else -> listOf(4, 5, 4, 4, 5)
                        }
                        usuariosParaValoraciones.forEachIndexed { indice, usuarioId ->
                            database.valoracionContenidoDao().guardar(
                                ValoracionContenidoEntity(tipo = "RECETA", contenidoId = receta.id, usuarioId = usuarioId, puntuacion = puntuaciones[indice])
                            )
                        }
                    }
                }
                listOf(1, 2, 3, 4, 8).forEach { cursoId ->
                    if (database.contenidoTecnicoDao().obtenerPorId(cursoId) != null) {
                        val puntuaciones = listOf(5, 4, 5, 4, 5)
                        usuariosParaValoraciones.forEachIndexed { indice, usuarioId ->
                            database.valoracionContenidoDao().guardar(
                                ValoracionContenidoEntity(tipo = "CURSO", contenidoId = cursoId, usuarioId = usuarioId, puntuacion = puntuaciones[indice])
                            )
                        }
                    }
                }
                listOf(5, 6, 7, 9, 10, 11, 12).forEach { videoId ->
                    if (database.contenidoTecnicoDao().obtenerPorId(videoId) != null) {
                        val reacciones = listOf(1, 1, 1, -1)
                        usuariosParaValoraciones.take(4).forEachIndexed { indice, usuarioId ->
                            database.valoracionContenidoDao().guardar(
                                ValoracionContenidoEntity(tipo = "VIDEO", contenidoId = videoId, usuarioId = usuarioId, puntuacion = reacciones[indice])
                            )
                        }
                    }
                }
                val categoriasIniciales = listOf("Pastelería", "Chocolatería", "Bollería", "Panadería", "Gelatería")
                categoriasIniciales.forEach { nombre ->
                    database.categoriaRecetaDao().guardar(
                        CategoriaRecetaEntity(nombre = nombre)
                    )
                }
            }
            SincronizadorCategoriasSeguidas.sincronizar(database)
            ContenidoTecnicoInicial.obtener().filter { it.tipo == "CURSO" }.forEach { curso ->
                if (database.moduloCursoDao().contarModulos(curso.id) == 0) {
                    database.moduloCursoDao().insertarModulos(ModulosCursoInicial.obtener(curso.id))
                }
            }
            ImagenesModulosIniciales.cantidadPorCurso().forEach { (cursoId, cantidad) ->
                for (orden in 1..cantidad) {
                    database.moduloCursoDao().actualizarPortadaInicial(
                        cursoId, orden, ImagenesModulosIniciales.obtener(cursoId, orden)
                    )
                }
            }
            if (database.consultaInvitadoDao().contar() == 0) {
                database.consultaInvitadoDao().crearConsulta(
                    ContactoInvitadoEntity(
                        primerNombre = "Daniela",
                        segundoNombre = "",
                        primerApellido = "Morales",
                        segundoApellido = "Ríos",
                        correo = "daniela.morales@dulceprado.cl",
                        telefono = "+56971528643",
                        razonSocial = "",
                        codigoPostal = "",
                        region = "Región Metropolitana de Santiago",
                        comunicaciones = false
                    ),
                    "Información de productos",
                    "Pastelería",
                    "Me gustaría conocer los formatos de crema vegetal disponibles para pequeños negocios.",
                    1793039820000L
                )
            }
            OfertasIniciales.cargar(database)
            ComunicacionesIniciales.cargar(database)
            preferencias.marcarDatosBaseInicializados()
        }
    }

    private suspend fun cargarUsuarios(database: BaseDatosAplicacion) {
        val usuarioDao = database.usuarioDao()

        if (usuarioDao.buscarPorEmail("matias.reyes@tallerlavina.cl") == null) {
            usuarioDao.guardarUsuario(
                UsuarioEntity(
                    primerNombre = "Matías",
                    primerApellido = "Reyes",
                    segundoApellido = "Vargas",
                    email = "matias.reyes@tallerlavina.cl",
                    password = "Duoc#semestre02",
                    telefono = "+56968124305",
                    comunaId = UbicacionesLocales.idComuna("El Bosque"),
                    rutNumero = "18523746", rutDv = "K",
                    tipoCuenta = "PERSONA",
                    tamanoNegocio = "Emprendimiento"
                )
            )
        }

        if (usuarioDao.buscarPorEmail("contacto@pasteleriabellaitalia.cl") == null) {
            usuarioDao.guardarUsuario(
                UsuarioEntity(
                    email = "contacto@pasteleriabellaitalia.cl",
                    password = "Duoc#semestre02",
                    telefono = "+56973146820",
                    comunaId = UbicacionesLocales.idComuna("Providencia"),
                    tipoCuenta = "EMPRESA",
                    razonSocial = "Pastelería Bella Italia SpA",
                    rutNumero = "76921458", rutDv = "5",
                    giroComercial = "Pastelería y Panadería Artesanal",
                    tamanoNegocio = "Pequeño"
                )
            )
        }

        if (usuarioDao.buscarPorEmail("sebastian.munoz@chocolateriaquillay.cl") == null) {
            usuarioDao.guardarUsuario(
                UsuarioEntity(
                    primerNombre = "Sebastián",
                    primerApellido = "Muñoz",
                    segundoApellido = "Castro",
                    email = "sebastian.munoz@chocolateriaquillay.cl",
                    password = "Duoc#semestre02",
                    telefono = "+56962487103",
                    comunaId = UbicacionesLocales.idComuna("El Bosque"),
                    rutNumero = "17658342", rutDv = "8",
                    tipoCuenta = "PERSONA",
                    tamanoNegocio = "Emprendimiento"
                )
            )
        }

        for ((correo, intereses) in listOf(
            "matias.reyes@tallerlavina.cl" to listOf("Chocolatería", "Panadería"),
            "contacto@pasteleriabellaitalia.cl" to listOf("Pastelería", "Bollería"),
            "sebastian.munoz@chocolateriaquillay.cl" to listOf("Chocolatería", "Pastelería")
        )) {
            val usuario = usuarioDao.buscarPorEmail(correo)
            if (usuario != null && database.interesesDao().obtenerNombres(usuario.id).isEmpty()) {
                database.interesesDao().guardarNombres(usuario.id, intereses)
            }
        }

        if (usuarioDao.buscarPorEmail("benjamin.aliste@mastermartini.cl") == null) {
            usuarioDao.guardarUsuario(
                UsuarioEntity(
                    primerNombre = "Benjamín",
                    primerApellido = "Aliste",
                    segundoApellido = "",
                    email = "benjamin.aliste@mastermartini.cl",
                    password = "Duoc#semestre02",
                    telefono = "+56972381640",
                    comunaId = UbicacionesLocales.idComuna("Santiago"),
                    rutNumero = "18467521", rutDv = "8",
                    tipoCuenta = "ADMIN"
                )
            )
        }

        if (usuarioDao.buscarPorEmail("jesus.amaya@mastermartini.cl") == null) {
            usuarioDao.guardarUsuario(
                UsuarioEntity(
                    primerNombre = "Jesús",
                    primerApellido = "Amaya",
                    segundoApellido = "",
                    email = "jesus.amaya@mastermartini.cl",
                    password = "Duoc#semestre02",
                    telefono = "+56985479231",
                    comunaId = UbicacionesLocales.idComuna("Santiago"),
                    rutNumero = "17369842", rutDv = "9",
                    tipoCuenta = "ADMIN"
                )
            )
        }
        if (database.usuarioDao().buscarPorEmail("valentina.rojas@mastermartini.cl") == null) {
            database.usuarioDao().guardarUsuario(
                UsuarioEntity(
                    primerNombre = "Valentina",
                    primerApellido = "Rojas",
                    segundoApellido = "Fuentes",
                    email = "valentina.rojas@mastermartini.cl", password = "Duoc#semestre02",
                    telefono = "+56974812590", comunaId = UbicacionesLocales.idComuna("Santiago"), rutNumero = "15428973", rutDv = "9",
                    tipoCuenta = "CHEF_INTERNO"
                )
            )
        }
        if (database.usuarioDao().buscarPorEmail("camila.soto@mastermartini.cl") == null) {
            database.usuarioDao().guardarUsuario(
                UsuarioEntity(
                    primerNombre = "Camila",
                    primerApellido = "Soto",
                    segundoApellido = "Miranda",
                    email = "camila.soto@mastermartini.cl", password = "Duoc#semestre02",
                    telefono = "+56969315824", comunaId = UbicacionesLocales.idComuna("Santiago"), rutNumero = "16789543", rutDv = "3",
                    tipoCuenta = "MARKETING"
                )
            )
        }
    }

    private suspend fun cargarCatalogo(
        database: BaseDatosAplicacion,
        incluirProductos: Boolean = true,
        incluirRecetas: Boolean = true
    ) {
        val productoDao = database.productoDao()
        val recetaDao = database.recetaDao()

        if (incluirProductos) productoDao.insertarTodos(DatosIniciales.productos())
        if (incluirRecetas) {
            val chefId = database.usuarioDao()
                .buscarPorEmail("valentina.rojas@mastermartini.cl")?.id ?: 0
            val recetas = DatosIniciales.recetas().map { receta ->
                receta.copy(autorUsuarioId = chefId)
            }
            recetaDao.insertarTodas(recetas)
        }
    }
}
