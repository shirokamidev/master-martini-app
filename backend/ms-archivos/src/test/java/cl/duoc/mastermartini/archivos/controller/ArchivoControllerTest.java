package cl.duoc.mastermartini.archivos.controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.imageio.ImageIO;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.Resource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import cl.duoc.mastermartini.archivos.service.ArchivoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import org.springframework.web.context.request.async.AsyncRequestNotUsableException;
import cl.duoc.mastermartini.archivos.exception.GlobalExceptionHandler;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

class ArchivoControllerTest {

    @Test
    void rechazaArchivoVacio() {
        ArchivoController controlador = new ArchivoController(new ArchivoService(mock(GridFsTemplate.class)));
        MockMultipartFile archivo = new MockMultipartFile("archivo", "foto.jpg", "image/jpeg", new byte[0]);
        assertThrows(ResponseStatusException.class, () -> controlador.subir(archivo));
    }

    @Test
    void rechazaTipoDeArchivoNoPermitido() {
        GridFsTemplate almacenamiento = mock(GridFsTemplate.class);
        ArchivoController controlador = new ArchivoController(new ArchivoService(almacenamiento));
        MockMultipartFile archivo = new MockMultipartFile("archivo", "documento.txt", "text/plain", new byte[]{1});

        ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> controlador.subir(archivo));

        assertEquals(HttpStatus.UNSUPPORTED_MEDIA_TYPE, error.getStatusCode());
        verifyNoInteractions(almacenamiento);
    }

    @Test
    void rechazaContenidoQueNoEsImagen() {
        GridFsTemplate almacenamiento = mock(GridFsTemplate.class);
        ArchivoController controlador = new ArchivoController(new ArchivoService(almacenamiento));
        MockMultipartFile archivo = new MockMultipartFile("archivo", "foto.png", "image/png", new byte[]{1, 2, 3});
        ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> controlador.subir(archivo));
        assertEquals(HttpStatus.UNSUPPORTED_MEDIA_TYPE, error.getStatusCode());
        verifyNoInteractions(almacenamiento);
    }

    @Test
    void rechazaImagenSvg() {
        GridFsTemplate almacenamiento = mock(GridFsTemplate.class);
        ArchivoController controlador = new ArchivoController(new ArchivoService(almacenamiento));
        MockMultipartFile archivo = new MockMultipartFile("archivo", "foto.svg", "image/svg+xml", new byte[]{1});
        assertEquals(HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                assertThrows(ResponseStatusException.class, () -> controlador.subir(archivo)).getStatusCode());
        verifyNoInteractions(almacenamiento);
    }

    @Test
    void aceptaImagenPngValida() throws Exception {
        GridFsTemplate almacenamiento = mock(GridFsTemplate.class);
        ObjectId id = new ObjectId();
        when(almacenamiento.store(any(InputStream.class), anyString(), eq("image/png"))).thenReturn(id);
        ByteArrayOutputStream contenido = new ByteArrayOutputStream();
        ImageIO.write(new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB), "png", contenido);
        MockMultipartFile archivo = new MockMultipartFile("archivo", "foto.png", "image/png", contenido.toByteArray());
        ArchivoController controlador = new ArchivoController(new ArchivoService(almacenamiento));
        assertEquals(id.toHexString(), controlador.subir(archivo).getBody().get("id"));
    }

    @Test
    void videoEjemploDisponible() {
        ArchivoController controlador = new ArchivoController(new ArchivoService(mock(GridFsTemplate.class)));
        ResponseEntity<Resource> respuesta = controlador.videoEjemplo();
        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertTrue(respuesta.getBody().exists());
        assertEquals("video/mp4", respuesta.getHeaders().getContentType().toString());
    }

    @Test
    void entregaRangoDelVideoEjemplo() throws Exception {
        ArchivoController controlador = new ArchivoController(new ArchivoService(mock(GridFsTemplate.class)));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(controlador).build();
        mvc.perform(get("/api/v1/archivos/video-ejemplo").header("Range", "bytes=0-99"))
                .andExpect(status().isPartialContent())
                .andExpect(header().exists("Content-Range"))
                .andExpect(header().string("Accept-Ranges", "bytes"))
                .andExpect(result -> assertEquals(100, result.getResponse().getContentAsByteArray().length));
    }

    @Test
    void entregaRangoDelArchivoSubido() throws Exception {
        ArchivoService servicio = mock(ArchivoService.class);
        when(servicio.obtener("archivo")).thenReturn(ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("video/quicktime"))
                .body(new ByteArrayResource(new byte[100])));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new ArchivoController(servicio)).build();
        mvc.perform(get("/api/v1/archivos/archivo").header("Range", "bytes=10-29"))
                .andExpect(status().isPartialContent())
                .andExpect(header().string("Content-Range", "bytes 10-29/100"))
                .andExpect(content().bytes(new byte[20]));
    }

    @Test
    void errorAntesDeEnviarVideoUsaJson() {
        GlobalExceptionHandler manejador = new GlobalExceptionHandler();
        MockHttpServletResponse respuesta = new MockHttpServletResponse();
        respuesta.setContentType("video/mp4");
        assertEquals(MediaType.APPLICATION_JSON,
                manejador.manejarErrorInesperado(new IllegalStateException(), respuesta).getHeaders().getContentType());
    }

    @Test
    void noEscribeJsonDespuesDeEnviarVideo() throws Exception {
        GlobalExceptionHandler manejador = new GlobalExceptionHandler();
        MockHttpServletResponse respuesta = new MockHttpServletResponse();
        respuesta.flushBuffer();
        assertNull(manejador.manejarErrorInesperado(new IllegalStateException(), respuesta));
        manejador.manejarTransmisionInterrumpida(new AsyncRequestNotUsableException("Conexión cerrada"));
    }
}
