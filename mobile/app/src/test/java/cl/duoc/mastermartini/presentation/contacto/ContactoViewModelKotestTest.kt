package cl.duoc.mastermartini.presentation.contacto

import cl.duoc.mastermartini.data.repository.ContactoRepository
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.mockk.coVerify
import io.mockk.mockk

class ContactoViewModelKotestTest : StringSpec({
    "el formulario de contacto rechaza los asuntos demasiado cortos" {
        val repositorio = mockk<ContactoRepository>()
        val vista = ContactoViewModel(repositorio)

        vista.enviar(23, "Hola", "Quisiera conocer los formatos disponibles.", "Panadería") {}

        vista.mensaje.value shouldBe "El asunto debe tener entre 5 y 80 caracteres."
        coVerify(exactly = 0) { repositorio.guardar(any(), any(), any(), any()) }
    }

    "el formulario de contacto admite limpiar sus mensajes" {
        val repositorio = mockk<ContactoRepository>()
        val vista = ContactoViewModel(repositorio)

        vista.enviar(0, "Consulta de productos", "Quisiera conocer los formatos disponibles.", "Panadería") {}
        vista.limpiarMensaje()

        vista.mensaje.value shouldBe ""
    }
})
