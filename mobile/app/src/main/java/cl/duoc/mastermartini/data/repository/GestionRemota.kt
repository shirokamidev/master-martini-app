package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.ErrorServicio
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.data.remote.ArchivoRemoto
import cl.duoc.mastermartini.data.local.room.entity.IdentificadorRemotoEntity
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.first

class GestionRemota(private val database: BaseDatosAplicacion, private val remoto: RecursosRemotos = RecursosRemotos(), private val context: android.content.Context? = null) {
    private val identificadores = database.identificadorRemotoDao()

    suspend fun publicarArchivo(ruta: String): String {
        val direccion = ArchivoRemoto.relativa(ruta)
        if (direccion.isBlank() || direccion.startsWith("/api/v1/archivos/") || direccion.startsWith("https://") || direccion.startsWith("http://")) {
            return direccion
        }
        val aplicacion = context ?: throw ErrorServicio("No se puede acceder al archivo seleccionado.")
        return ArchivoRemoto(aplicacion).publicar(direccion)
    }

    suspend fun correo(local: Int?): String? {
        if (local == null) {
            return null
        }
        return database.usuarioDao().obtenerPorId(local)?.email
            ?: throw ErrorServicio("No se encontró el usuario.")
    }

    suspend fun id(recurso: String, local: Int): String = identificadores.buscarLocal(recurso, local)?.idRemoto
        ?: throw ErrorServicio("Actualiza los datos antes de continuar.")

    suspend fun buscar(recurso: String, campo: String, valor: String, tipo: String? = null): JsonObject? =
        remoto.listar(recurso).firstOrNull { it.texto(campo) == valor && (tipo == null || it.texto("tipo") == tipo) }

    suspend fun buscarCategoriaContenido(nombre: String, tipo: String): JsonObject? {
        return resolverCategoriaContenido(remoto.listar("categorias-contenidos"), nombre, tipo)
    }

    suspend fun categoria(recurso: String, nombre: String, anterior: String? = null, tipo: String? = null) {
        val existente = buscar(recurso, "nombre", anterior ?: nombre, tipo)
        if (anterior == null && existente != null) {
            return
        }
        if (anterior != null && existente == null) {
            throw ErrorServicio("No se encontró la categoría.")
        }
        val datos = JsonObject().apply {
            addProperty("nombre", nombre)
            if (tipo != null) {
                addProperty("tipo", tipo)
            }
        }
        remoto.guardar(recurso, datos, existente?.idMongo())
    }

    suspend fun eliminarCategoria(recurso: String, nombre: String, tipo: String? = null) {
        val existente = buscar(recurso, "nombre", nombre, tipo) ?: throw ErrorServicio("No se encontró la categoría.")
        remoto.eliminar(recurso, existente.idMongo())
    }

    suspend fun guardar(recurso: String, local: Int, datos: JsonObject): String {
        val anterior = if (local > 0) id(recurso, local) else null
        return remoto.guardar(recurso, datos, anterior).idMongo()
    }

    suspend fun vincular(recurso: String, remoto: String, local: Int) {
        if (local <= 0) {
            throw ErrorServicio("No se pudo guardar la referencia local.")
        }
        if (identificadores.buscarRemoto(recurso, remoto) == null) {
            identificadores.guardar(IdentificadorRemotoEntity(recurso, remoto, local))
        }
    }

    suspend fun eliminar(recurso: String, local: Int) {
        val id = id(recurso, local)
        remoto.eliminar(recurso, id)
        identificadores.eliminar(recurso, id)
    }

    fun datos(entidad: Any): JsonObject = Gson().toJsonTree(entidad).asJsonObject.apply { remove("id") }

    suspend fun guardarReceta(receta: cl.duoc.mastermartini.data.local.room.entity.RecetaEntity): Long {
        val categoria = buscar("categorias-recetas", "nombre", receta.categoria)
            ?: throw ErrorServicio("La categoría de la receta ya no está disponible. Actualiza el listado y elige otra.")
        val categoriaId = categoria.idMongo()
        val autor = correo(receta.autorUsuarioId)
        if (receta.id > 0) {
            id("recetas", receta.id)
        }
        val imagen = publicarArchivo(receta.imagenUri)
        val video = publicarArchivo(receta.videoUri)
        val datos = datos(receta.copy(imagenUri = imagen, videoUri = video))
        datos.addProperty("categoriaId", categoriaId)
        datos.addProperty("autorUsuarioId", autor)
        val remoto = guardar("recetas", receta.id, datos)
        val resultado = database.recetaDao().guardar(receta.copy(imagenUri = ArchivoRemoto.publica(imagen), videoUri = ArchivoRemoto.publica(video)))
        val local = if (receta.id > 0) receta.id else resultado.toInt()
        vincular("recetas", remoto, local)
        return local.toLong()
    }

    suspend fun guardarContenido(contenido: cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity): Long {
        val categoria = buscarCategoriaContenido(contenido.categoria, contenido.tipo)
            ?: throw ErrorServicio("La categoría seleccionada ya no está disponible para este contenido. Actualiza el listado y elige otra.")
        val categoriaId = categoria.idMongo()
        val autor = correo(contenido.autorUsuarioId)
        if (contenido.id > 0) {
            id("contenidos", contenido.id)
        }
        val imagen = publicarArchivo(contenido.imagenUri)
        val video = publicarArchivo(contenido.videoUri)
        val registro = contenido.copy(categoria = categoria.texto("nombre"), imagenUri = imagen, videoUri = video)
        val datos = datos(registro)
        datos.addProperty("categoriaId", categoriaId)
        datos.addProperty("autorUsuarioId", autor)
        val remoto = guardar("contenidos", contenido.id, datos)
        val resultado = database.contenidoTecnicoDao().guardar(registro.copy(imagenUri = ArchivoRemoto.publica(imagen), videoUri = ArchivoRemoto.publica(video)))
        val local = if (contenido.id > 0) contenido.id else resultado.toInt()
        vincular("contenidos", remoto, local)
        return local.toLong()
    }

    suspend fun guardarModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        val cursoId = id("contenidos", modulo.cursoId)
        if (modulo.id > 0) {
            id("modulos", modulo.id)
        }
        val imagen = publicarArchivo(modulo.imagenUri)
        val video = publicarArchivo(modulo.videoUri)
        val datos = datos(modulo.copy(imagenUri = imagen, videoUri = video))
        datos.addProperty("cursoId", cursoId)
        val remoto = guardar("modulos", modulo.id, datos)
        database.moduloCursoDao().guardarModulo(modulo.copy(imagenUri = ArchivoRemoto.publica(imagen), videoUri = ArchivoRemoto.publica(video)))
        val local = database.moduloCursoDao().observarModulos(modulo.cursoId).first().first { it.orden == modulo.orden }.id
        vincular("modulos", remoto, local)
    }
}

internal fun resolverCategoriaContenido(categorias: List<JsonObject>, nombre: String, tipo: String): JsonObject? {
    val coincidencias = categorias.filter { it.texto("nombre").trim().equals(nombre.trim(), ignoreCase = true) }
    val especifica = coincidencias.firstOrNull { it.texto("tipo") == tipo }
    if (especifica != null) {
        return especifica
    }
    return coincidencias.firstOrNull { it.texto("tipo").isBlank() }
}
