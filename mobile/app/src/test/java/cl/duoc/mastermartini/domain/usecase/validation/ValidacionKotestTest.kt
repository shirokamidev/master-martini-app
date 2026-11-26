package cl.duoc.mastermartini.domain.usecase.validation
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
class ValidacionKotestTest : StringSpec({
    "el correo válido pasa la validación" {
        ValidarCorreoUseCase()("chef@mastermartini.cl").esValido shouldBe true
    }
    "el correo sin dominio es rechazado" {
        ValidarCorreoUseCase()("chef@mastermartini").esValido shouldBe false
    }
})
