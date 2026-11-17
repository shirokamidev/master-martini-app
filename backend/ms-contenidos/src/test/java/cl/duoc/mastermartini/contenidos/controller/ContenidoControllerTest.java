package cl.duoc.mastermartini.contenidos.controller;

import cl.duoc.mastermartini.contenidos.dto.ContenidoDTO;
import cl.duoc.mastermartini.contenidos.service.ContenidoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ContenidoControllerTest {

    private static final String RUTA = "/api/v1/contenidos";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"tipo\": \"Ejemplo\", \"titulo\": \"Ejemplo\", \"categoria\": \"Ejemplo\", \"descripcion\": \"Ejemplo\"}";
    private MockMvc mockMvc;
    private ContenidoDTO registro;

    @Mock
    private ContenidoService servicio;

    @BeforeEach
    void preparar() {
        registro = new ContenidoDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new ContenidoController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.contenidos.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(ContenidoDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(ContenidoDTO.class));
    }

    @Test
    void datosInvalidos() throws Exception {
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.error").isNotEmpty());
        verifyNoInteractions(servicio);
    }

    @Test
    void actualizar() throws Exception {
        when(servicio.actualizar(eq(ID), any(ContenidoDTO.class))).thenReturn(registro);
        mockMvc.perform(put(RUTA + "/" + ID).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).actualizar(eq(ID), any(ContenidoDTO.class));
    }

}
