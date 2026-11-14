package cl.duoc.mastermartini.usuarios.controller;

import cl.duoc.mastermartini.usuarios.dto.FavoritoDTO;
import cl.duoc.mastermartini.usuarios.service.FavoritoService;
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
class FavoritoControllerTest {

    private static final String RUTA = "/api/v1/favoritos";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"usuarioId\": \"Ejemplo\", \"tipo\": \"Ejemplo\", \"contenidoId\": \"Ejemplo\"}";
    private MockMvc mockMvc;
    private FavoritoDTO registro;

    @Mock
    private FavoritoService servicio;

    @BeforeEach
    void preparar() {
        registro = new FavoritoDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new FavoritoController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.usuarios.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(FavoritoDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(FavoritoDTO.class));
    }

    @Test
    void eliminar() throws Exception {
        mockMvc.perform(delete(RUTA + "/" + ID)).andExpect(status().isNoContent());
        verify(servicio).eliminar(ID);
    }

}
