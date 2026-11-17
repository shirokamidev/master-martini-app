package cl.duoc.mastermartini.contenidos.service;

import cl.duoc.mastermartini.contenidos.dto.ContenidoDTO;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class IntegridadReferencialTest {

    @Test
    void rechazaReferenciaInexistente() {
        ReferenciaService referenciasLocales = mock(ReferenciaService.class);
        ReferenciaRemotaService referenciasRemotas = mock(ReferenciaRemotaService.class);
        IntegridadReferencial integridad = new IntegridadReferencial(referenciasLocales, referenciasRemotas);
        ContenidoDTO datos = new ContenidoDTO();
        datos.setCategoriaId("507f1f77bcf86cd799439011");
        when(referenciasLocales.existeCategoriaContenido("507f1f77bcf86cd799439011")).thenReturn(false);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> integridad.validar(datos));

        assertEquals(422, error.getStatusCode().value());
    }

}
