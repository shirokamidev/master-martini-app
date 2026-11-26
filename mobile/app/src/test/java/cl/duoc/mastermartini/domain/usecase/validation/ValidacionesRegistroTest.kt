package cl.duoc.mastermartini.domain.usecase.validation

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class ValidacionesRegistroTest : StringSpec({
    "la contraseña debe respetar la longitud mínima" {
        ValidarContrasenaUseCase()("12345").esValido shouldBe false
        ValidarContrasenaUseCase()("contrasena123").esValido shouldBe true
    }

    "la contraseña no permite espacios" {
        ValidarContrasenaUseCase()("clave con espacio").esValido shouldBe false
    }

    "el teléfono chileno admite el prefijo móvil" {
        ValidarTelefonoUseCase()("+56912345678").esValido shouldBe true
    }

    "el teléfono rechaza datos incompletos" {
        ValidarTelefonoUseCase()("12345678").esValido shouldBe false
    }
})
