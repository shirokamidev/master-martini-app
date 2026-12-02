package cl.duoc.mastermartini.data.repository

import kotlinx.coroutines.flow.first
import cl.duoc.mastermartini.data.local.room.dao.ContenidoTecnicoDao
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity


class ContenidoTecnicoRepository(
    private val dao: ContenidoTecnicoDao,
    private val modulos: ModuloCursoRepository,
    private val moduloDao: cl.duoc.mastermartini.data.local.room.dao.ModuloCursoDao,
    private val gestionRemota: GestionRemota? = null
) {
    val contenidos = dao.observarTodos()

    fun observarDetalle(id: Int) = dao.observarPorId(id)

    suspend fun obtenerDetalle(id: Int) = dao.obtenerPorId(id)

    suspend fun buscarDuplicado(tipo: String, titulo: String) = dao.buscarDuplicado(tipo, titulo)

    suspend fun guardar(contenido: ContenidoTecnicoEntity) = gestionRemota?.guardarContenido(contenido) ?: dao.guardar(contenido)

    fun modulos(cursoId: Int) = modulos.modulos(cursoId)

    fun progreso(usuarioId: Int) = modulos.progreso(usuarioId)

    suspend fun marcarModulo(usuarioId: Int, moduloId: Int, completado: Boolean) =
        modulos.guardar(usuarioId, moduloId, completado)

    suspend fun prepararModulos(cursoId: Int, cantidadModulos: Int? = null) {
        if (moduloDao.contarModulos(cursoId) == 0) {
            for (modulo in cl.duoc.mastermartini.data.local.room.ModulosCursoInicial.obtener(cursoId, cantidadModulos)) {
                guardarModulo(modulo.copy(id = 0))
            }
        }
    }

    suspend fun agregarModulo(cursoId: Int, orden: Int) {
        if (moduloDao.contarModulos(cursoId) != orden - 1) {
            throw cl.duoc.mastermartini.data.remote.ErrorServicio("El listado de módulos cambió. Actualízalo antes de agregar otro módulo.")
        }
        val modulo = cl.duoc.mastermartini.data.local.room.ModulosCursoInicial.obtener(cursoId, orden).last()
        guardarModulo(modulo.copy(id = 0))
    }

    suspend fun eliminarModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        gestionRemota?.eliminar("modulos", modulo.id)
        moduloDao.borrarProgresoPorModulo(modulo.id)
        moduloDao.eliminarModulo(modulo.id)
        val restantes = moduloDao.observarModulos(modulo.cursoId).first()
        for (restante in restantes.filter { it.orden > modulo.orden }.sortedBy { it.orden }) {
            guardarModulo(restante.copy(orden = restante.orden - 1))
        }
    }

    suspend fun eliminarUltimoModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (modulo.orden <= 1 || moduloDao.contarModulos(modulo.cursoId) != modulo.orden) {
            throw cl.duoc.mastermartini.data.remote.ErrorServicio("Debes conservar al menos un módulo y eliminar el último módulo disponible.")
        }
        gestionRemota?.eliminar("modulos", modulo.id)
        moduloDao.borrarProgresoPorModulo(modulo.id)
        moduloDao.eliminarModulo(modulo.id)
    }

    suspend fun guardarModulo(modulo: cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity) {
        if (gestionRemota != null) {
            gestionRemota.guardarModulo(modulo)
        } else {
            moduloDao.guardarModulo(modulo)
        }
    }

    suspend fun eliminarModulos(cursoId: Int) {
        for (modulo in moduloDao.observarModulos(cursoId).first()) {
            gestionRemota?.eliminar("modulos", modulo.id)
        }
        moduloDao.borrarProgresoPorCurso(cursoId)
        moduloDao.eliminarPorCurso(cursoId)
    }

    suspend fun eliminar(id: Int) {
        gestionRemota?.eliminar("contenidos", id)
        dao.eliminar(id)
    }
}
