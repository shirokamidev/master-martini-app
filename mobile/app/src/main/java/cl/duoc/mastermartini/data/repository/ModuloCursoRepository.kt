package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ModuloCursoDao
import cl.duoc.mastermartini.data.local.room.entity.ProgresoModuloEntity


class ModuloCursoRepository(
    private val dao: ModuloCursoDao,
    private val actividadRemota: ActividadRemota? = null
) {
    fun modulos(cursoId: Int) = dao.observarModulos(cursoId)

    fun progreso(usuarioId: Int) = dao.observarProgreso(usuarioId)

    suspend fun guardar(usuarioId: Int, moduloId: Int, completado: Boolean) {
        if (actividadRemota != null) {
            actividadRemota.progreso(usuarioId, moduloId, completado)
            return
        }
        dao.guardarProgreso(
            ProgresoModuloEntity(usuarioId = usuarioId, moduloId = moduloId, completado = completado, fechaActualizacion = System.currentTimeMillis())
        )
    }
}
