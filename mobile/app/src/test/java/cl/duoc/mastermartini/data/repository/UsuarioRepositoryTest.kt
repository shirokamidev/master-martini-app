package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.InteresDao
import cl.duoc.mastermartini.data.local.room.dao.UsuarioDao
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class UsuarioRepositoryTest {
    @Test
    fun normalizaElRutAntesDeConsultarlo() = runTest {
        val usuarios = mockk<UsuarioDao>()
        val intereses = mockk<InteresDao>()
        coEvery { usuarios.buscarPorRutNormalizado("12345678K") } returns null
        assertNull(UsuarioRepository(usuarios, intereses).buscarPorRut("12.345.678-k"))
        coVerify(exactly = 1) { usuarios.buscarPorRutNormalizado("12345678K") }
    }

    @Test
    fun consultaUnCorreoSinModificarLosDatos() = runTest {
        val usuarios = mockk<UsuarioDao>()
        val intereses = mockk<InteresDao>()
        coEvery { usuarios.buscarPorEmail("cliente@ejemplo.cl") } returns null
        assertNull(UsuarioRepository(usuarios, intereses).buscarPorEmail("cliente@ejemplo.cl"))
        coVerify(exactly = 1) { usuarios.buscarPorEmail("cliente@ejemplo.cl") }
    }
}
