package cl.duoc.mastermartini.usuarios.service;

import cl.duoc.mastermartini.usuarios.dto.UsuarioDTO;
import cl.duoc.mastermartini.usuarios.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class IntegridadReferencialTest {

    @Test
    void rechazaReferenciaInexistente() {
        ReferenciaRemotaService referenciasRemotas = mock(ReferenciaRemotaService.class);
        IntegridadReferencial integridad = new IntegridadReferencial(referenciasRemotas);
        UsuarioDTO datos = new UsuarioDTO();
        datos.setUsuarioId("507f1f77bcf86cd799439011");
        when(referenciasRemotas.existeCuenta("507f1f77bcf86cd799439011")).thenReturn(false);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> integridad.validar(datos));

        assertEquals(422, error.getStatusCode().value());
    }

    @Test
    void bloqueaEliminarRegistrosConDependencias() {
        ReferenciaRemotaService referenciasRemotas = mock(ReferenciaRemotaService.class);
        IntegridadReferencial integridad = new IntegridadReferencial(referenciasRemotas);
        Usuario entidad = new Usuario();
        entidad.setId("507f1f77bcf86cd799439011");
        when(referenciasRemotas.tieneProductoEmpresaPorEmpresaId("507f1f77bcf86cd799439011")).thenReturn(true);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> integridad.validarEliminacion(entidad));

        assertEquals(409, error.getStatusCode().value());
    }

}
