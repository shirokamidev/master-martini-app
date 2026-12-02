package cl.duoc.mastermartini.usuarios.controller;

import cl.duoc.mastermartini.usuarios.dto.PreferenciaDTO;
import cl.duoc.mastermartini.usuarios.service.PreferenciaService;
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
class PreferenciaControllerTest {

    private static final String RUTA = "/api/v1/preferencias";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"usuarioId\": \"Ejemplo\"}";
    private MockMvc mockMvc;
    private PreferenciaDTO registro;

    @Mock
    private PreferenciaService servicio;

    @BeforeEach
    void preparar() {
        registro = new PreferenciaDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new PreferenciaController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.usuarios.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void actualizar() throws Exception {
        when(servicio.actualizar(eq(ID), any(PreferenciaDTO.class))).thenReturn(registro);
        mockMvc.perform(put(RUTA + "/" + ID).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).actualizar(eq(ID), any(PreferenciaDTO.class));
    }

}
