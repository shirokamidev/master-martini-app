package cl.duoc.mastermartini.ubicaciones.service;

import cl.duoc.mastermartini.ubicaciones.model.PuntoVenta;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class IntegridadReferencialTest {

    @Test
    void bloqueaEliminarRegistrosConDependencias() {
        ReferenciaService referenciasLocales = mock(ReferenciaService.class);
        ReferenciaRemotaService referenciasRemotas = mock(ReferenciaRemotaService.class);
        IntegridadReferencial integridad = new IntegridadReferencial(referenciasLocales, referenciasRemotas);
        PuntoVenta entidad = new PuntoVenta();
        entidad.setId("507f1f77bcf86cd799439011");
        when(referenciasRemotas.tieneFavoritoPorContenidoIdPunto("507f1f77bcf86cd799439011")).thenReturn(true);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> integridad.validarEliminacion(entidad));

        assertEquals(409, error.getStatusCode().value());
    }

}
