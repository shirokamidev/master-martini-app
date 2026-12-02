package cl.duoc.mastermartini.presentation.gestion

import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity
import cl.duoc.mastermartini.data.repository.CategoriaProductoRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CategoriasProductoViewModelTest {
    private fun repositorio(): CategoriaProductoRepository {
        val repositorio = mockk<CategoriaProductoRepository>()
        every { repositorio.categorias } returns flowOf(emptyList())
        return repositorio
    }

    @Test
    fun rechazaCategoriasConNombreCorto() {
        val repositorio = repositorio()
        val vista = CategoriasProductoViewModel(repositorio)
        vista.guardar(null, "A")
        assertEquals("El nombre de categoría debe tener entre 3 y 70 caracteres.", vista.mensaje.value)
        coVerify(exactly = 0) { repositorio.guardar(any()) }
    }

    @Test
    fun informaCuandoNoHayCambios() {
        val repositorio = repositorio()
        val vista = CategoriasProductoViewModel(repositorio)
        vista.guardar(CategoriaProductoEntity(id = 7, nombre = "Pastelería"), " Pastelería ")
        assertEquals(MENSAJE_SIN_CAMBIOS, vista.mensaje.value)
        coVerify(exactly = 0) { repositorio.actualizar(any(), any()) }
    }

    @Test
    fun creaLaCategoriaYNotificaExito() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val repositorio = repositorio()
            coEvery { repositorio.guardar("Heladería") } returns true
            val vista = CategoriasProductoViewModel(repositorio)
            vista.guardar(null, " Heladería ")
            advanceUntilIdle()
            assertEquals("Categoría creada correctamente.", vista.mensaje.value)
            coVerify(exactly = 1) { repositorio.guardar("Heladería") }
        } finally {
            Dispatchers.resetMain()
        }
    }

    @Test
    fun impideBorrarCategoriaConProductos() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val repositorio = repositorio()
            val categoria = CategoriaProductoEntity(id = 4, nombre = "Chocolatería")
            coEvery { repositorio.eliminar(categoria) } returns false
            val vista = CategoriasProductoViewModel(repositorio)
            vista.eliminar(categoria)
            advanceUntilIdle()
            assertEquals("Esta categoría contiene productos y no se puede eliminar.", vista.mensaje.value)
        } finally {
            Dispatchers.resetMain()
        }
    }
}
