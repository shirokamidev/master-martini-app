package cl.duoc.mastermartini.comunicaciones.service;

import cl.duoc.mastermartini.comunicaciones.dto.NotificacionDTO;
import cl.duoc.mastermartini.comunicaciones.model.Notificacion;
import cl.duoc.mastermartini.comunicaciones.repository.NotificacionRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificacionServiceTest {
    @Mock private NotificacionRepository repositorio;
    @Mock private IntegridadReferencial integridad;
    @InjectMocks private NotificacionService servicio;

    @AfterEach
    void limpiar() {
        SecurityContextHolder.clearContext();
    }

    private void autenticar(String rol) {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                "persona@ejemplo.cl", null, List.of(new SimpleGrantedAuthority("ROLE_" + rol))));
    }

    @Test
    void novedadGeneralVisibleParaTodosLosRoles() {
        Notificacion aviso = new Notificacion();
        aviso.setTipo("NOVEDADES");
        aviso.setTitulo("Comunicado");
        when(repositorio.findAll()).thenReturn(List.of(aviso));
        for (String rol : List.of("ADMIN", "MARKETING", "CHEF_INTERNO", "EMPRESA", "PERSONA")) {
            autenticar(rol);
            assertEquals(1, servicio.listar().size());
        }
    }

    @Test
    void novedadRetiradaNoApareceParaNingunRol() {
        Notificacion aviso = new Notificacion();
        aviso.setTipo("NOVEDADES");
        aviso.setOcultaHistorialPublicacion(true);
        when(repositorio.findAll()).thenReturn(List.of(aviso));
        for (String rol : List.of("ADMIN", "MARKETING", "CHEF_INTERNO", "EMPRESA", "PERSONA")) {
            autenticar(rol);
            assertTrue(servicio.listar().isEmpty());
        }
    }

    @Test
    void favoritoNoGeneraNotificacion() {
        autenticar("PERSONA");
        NotificacionDTO datos = new NotificacionDTO();
        datos.setTipo("FAVORITOS");
        datos.setUsuarioId("persona@ejemplo.cl");
        assertEquals(HttpStatus.UNPROCESSABLE_CONTENT,
                assertThrows(ResponseStatusException.class, () -> servicio.crear(datos)).getStatusCode());
        verifyNoInteractions(repositorio);
    }
}
