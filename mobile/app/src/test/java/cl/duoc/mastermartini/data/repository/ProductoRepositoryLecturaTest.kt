package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ProductoDao
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ProductoRepositoryLecturaTest {
    @Test
    fun cambiaElEstadoFavoritoSinInvertirDosVeces() = runTest {
        val dao = mockk<ProductoDao>()
        coEvery { dao.actualizarFavorito(5, false) } returns 1
        val resultado = ProductoRepository(dao).toggleFavorito(5, true)
        assertEquals(1, resultado)
        coVerify(exactly = 1) { dao.actualizarFavorito(5, false) }
    }

    @Test
    fun buscaElCodigoDeBarrasSolicitado() = runTest {
        val dao = mockk<ProductoDao>()
        coEvery { dao.buscarPorCodigoBarras("7801234567894") } returns null
        ProductoRepository(dao).buscarPorCodigoBarras("7801234567894")
        coVerify(exactly = 1) { dao.buscarPorCodigoBarras("7801234567894") }
    }
}
