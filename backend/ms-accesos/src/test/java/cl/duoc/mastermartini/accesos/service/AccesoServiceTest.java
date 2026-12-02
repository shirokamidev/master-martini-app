package cl.duoc.mastermartini.accesos.service;

import cl.duoc.mastermartini.accesos.dto.CambioClaveDTO;
import cl.duoc.mastermartini.accesos.dto.LoginDTO;
import cl.duoc.mastermartini.accesos.dto.SesionDTO;
import cl.duoc.mastermartini.accesos.model.Cuenta;
import cl.duoc.mastermartini.accesos.repository.CuentaRepository;
import cl.duoc.mastermartini.accesos.security.JwtUtil;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccesoServiceTest {

    @Mock
    private CuentaRepository repositorio;

    @Mock
    private AuthenticationManager autenticacion;

    @Mock
    private PasswordEncoder encoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AccesoService servicio;

    @Test
    void correctaAutenticaAntesDeEmitirElToken() {
        Cuenta cuenta = org.mockito.Mockito.mock(Cuenta.class);
        when(cuenta.isActiva()).thenReturn(true);
        when(cuenta.getCorreo()).thenReturn("persona@ejemplo.cl");
        when(cuenta.getNombre()).thenReturn("Persona");
        when(cuenta.getRol()).thenReturn("PERSONA");
        when(cuenta.getId()).thenReturn("507f1f77bcf86cd799439011");
        when(repositorio.findByCorreoIgnoreCase("persona@ejemplo.cl")).thenReturn(Optional.of(cuenta));
        when(jwtUtil.generarToken("persona@ejemplo.cl", "PERSONA", "507f1f77bcf86cd799439011")).thenReturn("token-simulado");

        SesionDTO sesion = servicio.ingresar(new LoginDTO("PERSONA@ejemplo.cl", "clave-de-prueba"));

        assertEquals("token-simulado", sesion.getToken());
        assertEquals("PERSONA", sesion.getRol());
        verify(autenticacion).authenticate(new UsernamePasswordAuthenticationToken("persona@ejemplo.cl", "clave-de-prueba"));
    }

    @Test
    void incorrectaRechazaCuentaDesactivadaSinEmitirToken() {
        Cuenta cuenta = new Cuenta("persona@ejemplo.cl", "Persona", "hash", "PERSONA");
        cuenta.setActiva(false);
        when(repositorio.findByCorreoIgnoreCase("persona@ejemplo.cl")).thenReturn(Optional.of(cuenta));
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> servicio.ingresar(new LoginDTO("persona@ejemplo.cl", "clave-de-prueba")));
        assertEquals(HttpStatus.FORBIDDEN, error.getStatusCode());
        verifyNoInteractions(jwtUtil);
    }

    @Test
    void incorrectaRechazaCredencialesSinEmitirToken() {
        when(autenticacion.authenticate(any())).thenThrow(new BadCredentialsException("Credenciales incorrectas"));

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> servicio.ingresar(new LoginDTO("persona@ejemplo.cl", "clave-incorrecta")));

        assertEquals(HttpStatus.UNAUTHORIZED, error.getStatusCode());
        verifyNoInteractions(repositorio, jwtUtil);
    }

    @Test
    void devuelve503CuandoNoEstaDisponibleLaAutenticacion() {
        when(autenticacion.authenticate(any())).thenThrow(new AuthenticationServiceException("Servicio no disponible"));

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> servicio.ingresar(new LoginDTO("persona@ejemplo.cl", "clave-de-prueba")));

        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, error.getStatusCode());
        verifyNoInteractions(repositorio, jwtUtil);
    }

    @Test
    void correctaGuardaLaNuevaContrasenaComoHash() {
        Cuenta cuenta = new Cuenta("persona@ejemplo.cl", "Persona", "hash-anterior", "PERSONA");
        when(repositorio.findByCorreoIgnoreCase("persona@ejemplo.cl")).thenReturn(Optional.of(cuenta));
        when(encoder.encode("clave-nueva")).thenReturn("hash-nuevo");

        servicio.cambiarClave("persona@ejemplo.cl", new CambioClaveDTO("clave-anterior", "clave-nueva"));

        assertEquals("hash-nuevo", cuenta.getClaveHash());
        verify(repositorio).save(cuenta);
    }

}
