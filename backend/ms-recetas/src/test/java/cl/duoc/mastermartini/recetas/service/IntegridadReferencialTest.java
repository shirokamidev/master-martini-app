package cl.duoc.mastermartini.recetas.service;

import cl.duoc.mastermartini.recetas.dto.RecetaDTO;
import cl.duoc.mastermartini.recetas.model.Receta;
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
        RecetaDTO datos = new RecetaDTO();
        datos.setCategoriaId("507f1f77bcf86cd799439011");
        when(referenciasLocales.existeCategoriaReceta("507f1f77bcf86cd799439011")).thenReturn(false);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> integridad.validar(datos));

        assertEquals(422, error.getStatusCode().value());
    }

    @Test
    void bloqueaEliminarRegistrosConDependencias() {
        ReferenciaService referenciasLocales = mock(ReferenciaService.class);
        ReferenciaRemotaService referenciasRemotas = mock(ReferenciaRemotaService.class);
        IntegridadReferencial integridad = new IntegridadReferencial(referenciasLocales, referenciasRemotas);
        Receta entidad = new Receta();
        entidad.setId("507f1f77bcf86cd799439011");
        when(referenciasRemotas.tieneFavoritoPorContenidoIdReceta("507f1f77bcf86cd799439011")).thenReturn(true);

        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> integridad.validarEliminacion(entidad));

        assertEquals(409, error.getStatusCode().value());
    }

}
