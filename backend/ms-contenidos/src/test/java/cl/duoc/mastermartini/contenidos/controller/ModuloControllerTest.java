package cl.duoc.mastermartini.contenidos.controller;

import cl.duoc.mastermartini.contenidos.dto.ModuloDTO;
import cl.duoc.mastermartini.contenidos.service.ModuloService;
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
class ModuloControllerTest {

    private static final String RUTA = "/api/v1/modulos";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"cursoId\": \"Ejemplo\", \"orden\": 1, \"titulo\": \"Ejemplo\"}";
    private MockMvc mockMvc;
    private ModuloDTO registro;

    @Mock
    private ModuloService servicio;

    @BeforeEach
    void preparar() {
        registro = new ModuloDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new ModuloController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.contenidos.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(ModuloDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(ModuloDTO.class));
    }

}
