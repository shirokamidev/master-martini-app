package cl.duoc.mastermartini.recetas.controller;

import cl.duoc.mastermartini.recetas.dto.RecetaDTO;
import cl.duoc.mastermartini.recetas.service.RecetaService;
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
class RecetaControllerTest {

    private static final String RUTA = "/api/v1/recetas";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"titulo\": \"Ejemplo\", \"categoria\": \"Ejemplo\", \"ingredientes\": \"Ejemplo\", \"pasoAPaso\": \"Ejemplo\"}";
    private MockMvc mockMvc;
    private RecetaDTO registro;

    @Mock
    private RecetaService servicio;

    @BeforeEach
    void preparar() {
        registro = new RecetaDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new RecetaController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.recetas.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(RecetaDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(RecetaDTO.class));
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
        when(servicio.actualizar(eq(ID), any(RecetaDTO.class))).thenReturn(registro);
        mockMvc.perform(put(RUTA + "/" + ID).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).actualizar(eq(ID), any(RecetaDTO.class));
    }

}
