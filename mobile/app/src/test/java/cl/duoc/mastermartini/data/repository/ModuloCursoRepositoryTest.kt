package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ModuloCursoDao
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class ModuloCursoRepositoryTest {
    @Test
    fun guardaProgresoDeUnModuloParaUnUsuario() = runTest {
        val dao = mockk<ModuloCursoDao>()
        coEvery { dao.guardarProgreso(any()) } returns Unit
        ModuloCursoRepository(dao).guardar(usuarioId = 12, moduloId = 8, completado = true)
        coVerify(exactly = 1) {
            dao.guardarProgreso(match {
                it.usuarioId == 12 && it.moduloId == 8 && it.completado && it.fechaActualizacion > 0L
            })
        }
    }
}
