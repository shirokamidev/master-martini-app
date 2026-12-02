package cl.duoc.mastermartini.gateway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LimiteSolicitudesTest {

    @Test
    void limitaYRestableceVentana() {
        LimiteSolicitudes limites = new LimiteSolicitudes(10);
        assertTrue(limites.permitir("cliente", 2, 1000, 0));
        assertTrue(limites.permitir("cliente", 2, 1000, 1));
        assertFalse(limites.permitir("cliente", 2, 1000, 2));
        assertTrue(limites.permitir("otro", 2, 1000, 2));
        assertTrue(limites.permitir("cliente", 2, 1000, 1000));
    }

    @Test
    void limitaMemoriaYLiberaVentanasVencidas() {
        LimiteSolicitudes limites = new LimiteSolicitudes(1);
        assertTrue(limites.permitir("primero", 2, 1000, 0));
        assertFalse(limites.permitir("segundo", 2, 1000, 1));
        assertTrue(limites.permitir("segundo", 2, 1000, 1000));
    }
}
