package cl.duoc.mastermartini.accesos.security;

import jakarta.servlet.FilterChain;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

class JwtValidationFilterTest {

    private final String secreto = UUID.randomUUID().toString() + UUID.randomUUID();
    private final JwtValidationFilter filtro = new JwtValidationFilter(secreto);

    @AfterEach
    void limpiarContexto() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void correctaAceptaTokenFirmado() throws Exception {
        JwtUtil jwt = new JwtUtil(secreto, 1800000);
        MockHttpServletRequest solicitud = new MockHttpServletRequest();
        solicitud.addHeader("Authorization", "Bearer " + jwt.generarToken("persona@ejemplo.cl", "PERSONA", "id-prueba"));
        MockHttpServletResponse respuesta = new MockHttpServletResponse();
        FilterChain cadena = mock(FilterChain.class);

        filtro.doFilter(solicitud, respuesta, cadena);

        assertEquals("persona@ejemplo.cl", SecurityContextHolder.getContext().getAuthentication().getName());
        assertEquals("ROLE_PERSONA", SecurityContextHolder.getContext().getAuthentication().getAuthorities().iterator().next().getAuthority());
        verify(cadena).doFilter(solicitud, respuesta);
    }

    @Test
    void incorrectaRechazaTokenVencido() throws Exception {
        JwtUtil jwt = new JwtUtil(secreto, -60000);
        MockHttpServletRequest solicitud = new MockHttpServletRequest();
        solicitud.addHeader("Authorization", "Bearer " + jwt.generarToken("persona@ejemplo.cl", "PERSONA", "id-prueba"));
        MockHttpServletResponse respuesta = new MockHttpServletResponse();
        FilterChain cadena = mock(FilterChain.class);

        filtro.doFilter(solicitud, respuesta, cadena);

        assertEquals(401, respuesta.getStatus());
        assertTrue(respuesta.getContentAsString().contains("error"));
        assertNull(SecurityContextHolder.getContext().getAuthentication());
        verifyNoInteractions(cadena);
    }

    @Test
    void incorrectaRechazaFirmaDistinta() throws Exception {
        JwtUtil jwt = new JwtUtil(UUID.randomUUID().toString() + UUID.randomUUID(), 1800000);
        MockHttpServletRequest solicitud = new MockHttpServletRequest();
        solicitud.addHeader("Authorization", "Bearer " + jwt.generarToken("persona@ejemplo.cl", "ADMIN", "id-prueba"));
        MockHttpServletResponse respuesta = new MockHttpServletResponse();
        FilterChain cadena = mock(FilterChain.class);

        filtro.doFilter(solicitud, respuesta, cadena);

        assertEquals(401, respuesta.getStatus());
        assertNull(SecurityContextHolder.getContext().getAuthentication());
        verifyNoInteractions(cadena);
    }
}
