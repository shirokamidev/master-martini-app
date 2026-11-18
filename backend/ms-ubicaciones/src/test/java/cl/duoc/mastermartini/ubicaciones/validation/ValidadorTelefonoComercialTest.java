package cl.duoc.mastermartini.ubicaciones.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ValidadorTelefonoComercialTest {

    @Test
    public void incorrectaValidacion4() {
        assertFalse(ValidadorTelefonoComercial.esValido("+56123456789"));
    }

}
