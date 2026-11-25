package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.local.room.dao.ConsultaContactoDao
import cl.duoc.mastermartini.data.local.room.dao.ConsultaInvitadoDao
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ContactoRepositoryTest {
    @Test
    fun noRespondeUnaConsultaCerrada() = runTest {
        val consultas = mockk<ConsultaContactoDao>()
        val invitados = mockk<ConsultaInvitadoDao>()
        val consulta = ConsultaContactoEntity(
            id = 10,
            usuarioId = 15,
            asunto = "Consulta de productos",
            mensaje = "Necesito información sobre productos.",
            fecha = 100L,
            estado = "Cerrada"
        )
        coEvery { consultas.buscarPorId(10) } returns consulta

        val resultado = ContactoRepository(consultas, invitados)
            .seguimiento(10, 15, "Esta es una respuesta válida.", administrador = true)

        assertFalse(resultado)
        coVerify(exactly = 0) { consultas.guardarMensaje(any()) }
    }

    @Test
    fun impideResponderConsultasDeOtraPersona() = runTest {
        val consultas = mockk<ConsultaContactoDao>()
        val invitados = mockk<ConsultaInvitadoDao>()
        val consulta = ConsultaContactoEntity(
            id = 11,
            usuarioId = 15,
            asunto = "Consulta de productos",
            mensaje = "Necesito información sobre productos.",
            fecha = 100L
        )
        coEvery { consultas.buscarPorId(11) } returns consulta

        val resultado = ContactoRepository(consultas, invitados)
            .seguimiento(11, 16, "Esta es una respuesta válida.", administrador = false)

        assertFalse(resultado)
        coVerify(exactly = 0) { consultas.guardarMensaje(any()) }
    }

    @Test
    fun permiteResponderYMarcaLaConsultaComoRespondida() = runTest {
        val consultas = mockk<ConsultaContactoDao>()
        val invitados = mockk<ConsultaInvitadoDao>()
        val consulta = ConsultaContactoEntity(
            id = 12,
            usuarioId = 15,
            asunto = "Consulta de productos",
            mensaje = "Necesito información sobre productos.",
            fecha = 100L
        )
        coEvery { consultas.buscarPorId(12) } returns consulta
        coEvery { consultas.guardarMensaje(any()) } returns 1L
        coEvery { consultas.marcarRespondida(12) } just Runs

        val resultado = ContactoRepository(consultas, invitados)
            .seguimiento(12, 17, "  Gracias por tu consulta.  ", administrador = true)

        assertTrue(resultado)
        coVerify(exactly = 1) {
            consultas.guardarMensaje(match { it.consultaId == 12 && it.texto == "Gracias por tu consulta." })
        }
        coVerify(exactly = 1) { consultas.marcarRespondida(12) }
    }
}
