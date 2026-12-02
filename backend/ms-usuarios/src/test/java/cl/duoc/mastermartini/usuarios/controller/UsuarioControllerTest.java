package cl.duoc.mastermartini.usuarios.controller;

import cl.duoc.mastermartini.usuarios.dto.UsuarioDTO;
import cl.duoc.mastermartini.usuarios.service.UsuarioService;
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
class UsuarioControllerTest {

    private static final String RUTA = "/api/v1/perfiles";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"usuarioId\": \"Ejemplo\", \"nombre\": \"Ejemplo\", \"correo\": \"usuario@ejemplo.cl\"}";
    private MockMvc mockMvc;
    private UsuarioDTO registro;

    @Mock
    private UsuarioService servicio;

    @BeforeEach
    void preparar() {
        registro = new UsuarioDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new UsuarioController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.usuarios.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(UsuarioDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(UsuarioDTO.class));
    }

    @Test
    void datosInvalidos() throws Exception {
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.error").isNotEmpty());
        verifyNoInteractions(servicio);
    }

}
