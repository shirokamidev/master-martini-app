package cl.duoc.mastermartini.catalogo.controller;

import cl.duoc.mastermartini.catalogo.dto.ProductoDTO;
import cl.duoc.mastermartini.catalogo.service.ProductoService;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class ProductoAutorizacionTest {

    private AnnotationConfigApplicationContext contexto;
    private ProductoController controlador;
    private ProductoService servicio;

    @Configuration
    @EnableMethodSecurity
    static class ConfiguracionPruebas {
    }

    @BeforeEach
    void preparar() {
        servicio = mock(ProductoService.class);
        contexto = new AnnotationConfigApplicationContext();
        contexto.register(ConfiguracionPruebas.class);
        contexto.registerBean(ProductoService.class, () -> servicio);
        contexto.registerBean(ProductoController.class);
        contexto.refresh();
        controlador = contexto.getBean(ProductoController.class);
    }

    @AfterEach
    void limpiar() {
        SecurityContextHolder.clearContext();
        contexto.close();
    }

    @Test
    void administradorPuedeCrearProducto() {
        autenticar("ROLE_ADMIN");
        ProductoDTO datos = new ProductoDTO();
        when(servicio.crear(datos)).thenReturn(datos);

        assertEquals(HttpStatus.CREATED, controlador.crear(datos).getStatusCode());
        verify(servicio).crear(datos);
    }

    @Test
    void marketingPuedeCrearProducto() {
        autenticar("ROLE_MARKETING");
        ProductoDTO datos = new ProductoDTO();
        when(servicio.crear(datos)).thenReturn(datos);

        assertEquals(HttpStatus.CREATED, controlador.crear(datos).getStatusCode());
        verify(servicio).crear(datos);
    }

    @Test
    void personaNoPuedeCrearProducto() {
        autenticar("ROLE_PERSONA");

        assertThrows(AccessDeniedException.class, () -> controlador.crear(new ProductoDTO()));
        verifyNoInteractions(servicio);
    }

    @Test
    void consultaPublicaNoRequiereAutenticacion() {
        when(servicio.listar()).thenReturn(List.of());

        assertEquals(HttpStatus.OK, controlador.listar().getStatusCode());
        verify(servicio).listar();
    }

    private void autenticar(String autoridad) {
        UsernamePasswordAuthenticationToken autenticacion = new UsernamePasswordAuthenticationToken(
                "pruebas@ejemplo.cl",
                null,
                List.of(new SimpleGrantedAuthority(autoridad))
        );
        SecurityContextHolder.getContext().setAuthentication(autenticacion);
    }
}
