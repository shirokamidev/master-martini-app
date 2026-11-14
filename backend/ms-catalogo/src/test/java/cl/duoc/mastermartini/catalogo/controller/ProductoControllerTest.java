package cl.duoc.mastermartini.catalogo.controller;

import cl.duoc.mastermartini.catalogo.dto.ProductoDTO;
import cl.duoc.mastermartini.catalogo.service.ProductoService;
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
class ProductoControllerTest {

    private static final String RUTA = "/api/v1/productos";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"nombre\": \"Ejemplo\", \"sku\": \"Ejemplo\", \"linea\": \"Ejemplo\"}";
    private MockMvc mockMvc;
    private ProductoDTO registro;

    @Mock
    private ProductoService servicio;

    @BeforeEach
    void preparar() {
        registro = new ProductoDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new ProductoController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.catalogo.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(ProductoDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(ProductoDTO.class));
    }

    @Test
    void incorrectaJsonMalFormado() throws Exception {
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content("{"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("El cuerpo de la solicitud no es válido"));
        verifyNoInteractions(servicio);
    }
}
