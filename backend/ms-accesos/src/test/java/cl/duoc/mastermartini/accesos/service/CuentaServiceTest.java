package cl.duoc.mastermartini.accesos.service;

import cl.duoc.mastermartini.accesos.model.Cuenta;
import cl.duoc.mastermartini.accesos.repository.CuentaRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CuentaServiceTest {

    private static final String ID = "507f1f77bcf86cd799439011";

    @Mock
    private CuentaRepository repositorio;

    @Mock
    private PasswordEncoder encoder;

    @InjectMocks
    private CuentaService servicio;

    @Test
    void incorrectaImpideDesactivarCuentaPropia() {
        Cuenta cuenta = new Cuenta("admin@ejemplo.cl", "Admin", "hash", "ADMIN");
        when(repositorio.findById(ID)).thenReturn(Optional.of(cuenta));
        assertEquals(HttpStatus.FORBIDDEN, assertThrows(ResponseStatusException.class, () -> servicio.desactivar(ID, "admin@ejemplo.cl")).getStatusCode());
        verify(repositorio, never()).save(any());
    }

}
