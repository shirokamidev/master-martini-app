package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.RecetaDao
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class RecetaRepositoryTest {
    @Test
    fun devuelveLaRecetaPedida() = runTest {
        val dao = mockk<RecetaDao>()
        coEvery { dao.obtenerPorId(14) } returns null
        assertNull(RecetaRepository(dao).obtenerPorId(14))
        coVerify(exactly = 1) { dao.obtenerPorId(14) }
    }

    @Test
    fun comunicaLasRecetasQueEntregaRoom() = runTest {
        val dao = mockk<RecetaDao>()
        val receta = RecetaEntity(
            id = 3,
            titulo = "Bombones artesanales",
            categoria = "Chocolatería",
            duracionMinutos = 45,
            dificultad = "Media",
            productoEstrella = "Chocolate",
            ingredientes = "Chocolate y crema",
            pasoAPaso = "Templar el chocolate"
        )
        every { dao.obtenerTodas() } returns flowOf(listOf(receta))
        assertEquals(listOf(receta), RecetaRepository(dao).obtenerTodas().first())
    }
}
