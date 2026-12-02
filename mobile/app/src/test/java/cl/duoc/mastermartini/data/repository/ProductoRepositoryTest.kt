package cl.duoc.mastermartini.data.repository
import cl.duoc.mastermartini.data.local.room.dao.ProductoDao
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
class ProductoRepositoryTest {
    @Test fun buscaProductoConCorrutinasSinBloquear() = runTest {
        val dao = mockk<ProductoDao>()
        coEvery { dao.obtenerPorId(90) } returns null
        assertNull(ProductoRepository(dao).obtenerPorId(90))
        coVerify(exactly = 1) { dao.obtenerPorId(90) }
    }
}
