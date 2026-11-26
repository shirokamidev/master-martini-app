package cl.duoc.mastermartini.domain.usecase.validation
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
class ValidarCorreoUseCaseTest {
    private val validar = ValidarCorreoUseCase()
    @Test fun aceptaCorreoValido() { assertTrue(validar("chef@mastermartini.cl").esValido) }
    @Test fun rechazaCorreoSinArroba() { assertFalse(validar("chef.mastermartini.cl").esValido) }
}
