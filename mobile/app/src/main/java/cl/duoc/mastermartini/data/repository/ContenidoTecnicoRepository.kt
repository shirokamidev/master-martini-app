package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ContenidoTecnicoDao
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity


class ContenidoTecnicoRepository(
    private val dao: ContenidoTecnicoDao,
    private val modulos: ModuloCursoRepository,
    private val moduloDao: cl.duoc.mastermartini.data.local.room.dao.ModuloCursoDao
) {
    val contenidos = dao.observarTodos()

    fun observarDetalle(id: Int) = dao.observarPorId(id)

    suspend fun obtenerDetalle(id: Int) = dao.obtenerPorId(id)

    suspend fun buscarDuplicado(tipo: String, titulo: String) = dao.buscarDuplicado(tipo, titulo)

    suspend fun guardar(contenido: ContenidoTecnicoEntity) = dao.guardar(contenido)

    fun modulos(cursoId: Int) = modulos.modulos(cursoId)

    fun progreso(usuarioId: Int) = modulos.progreso(usuarioId)

    suspend fun marcarModulo(usuarioId: Int, moduloId: Int, completado: Boolean) =
        modulos.guardar(usuarioId, moduloId, completado)

    suspend fun prepararModulos(cursoId: Int, cantidadModulos: Int? = null) {
        if (moduloDao.contarModulos(cursoId) == 0) {
            moduloDao.insertarModulos(
                cl.duoc.mastermartini.data.local.room.ModulosCursoInicial.obtener(cursoId, cantidadModulos)
            )
        }
    }

    suspend fun agregarModulo(cursoId: Int, orden: Int) {
        if (moduloDao.contarModulos(cursoId) != orden - 1) return
        val modulo = cl.duoc.mastermartini.data.local.room.ModulosCursoInicial.obtener(cursoId, orden).last()
        moduloDao.guardarModulo(modulo.copy(id = 0))
    }

    suspend fun eliminarModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        moduloDao.borrarProgresoPorModulo(modulo.id)
        moduloDao.eliminarModulo(modulo.id)
        moduloDao.compactarOrden(modulo.cursoId, modulo.orden)
    }

    suspend fun eliminarUltimoModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (modulo.orden <= 1 || moduloDao.contarModulos(modulo.cursoId) != modulo.orden) return
        moduloDao.borrarProgresoPorModulo(modulo.id)
        moduloDao.eliminarModulo(modulo.id)
    }

    suspend fun guardarModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) =
        moduloDao.guardarModulo(modulo)

    suspend fun eliminarModulos(cursoId: Int) {
        moduloDao.borrarProgresoPorCurso(cursoId)
        moduloDao.eliminarPorCurso(cursoId)
    }

    suspend fun eliminar(id: Int) = dao.eliminar(id)
}
