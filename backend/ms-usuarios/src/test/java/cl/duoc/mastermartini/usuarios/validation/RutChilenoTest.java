package cl.duoc.mastermartini.usuarios.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class RutChilenoTest {

    @Test
    public void incorrectaValidacion2() {
        assertFalse(RutChileno.esValido("12345678", "9"));
    }

}
