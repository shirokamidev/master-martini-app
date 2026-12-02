package cl.duoc.mastermartini.ubicaciones.controller;

import cl.duoc.mastermartini.ubicaciones.dto.PuntoVentaDTO;
import cl.duoc.mastermartini.ubicaciones.service.PuntoVentaService;
import java.util.List;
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
class PuntoVentaControllerTest {

    private static final String RUTA = "/api/v1/puntos-venta";
    private static final String ID = "507f1f77bcf86cd799439011";
    private static final String DATOS = "{\"nombre\": \"Ejemplo\", \"direccion\": \"Ejemplo\", \"latitud\": 1, \"longitud\": 1}";
    private MockMvc mockMvc;
    private PuntoVentaDTO registro;

    @Mock
    private PuntoVentaService servicio;

    @BeforeEach
    void preparar() {
        registro = new PuntoVentaDTO();
        registro.setId(ID);
        mockMvc = MockMvcBuilders.standaloneSetup(new PuntoVentaController(servicio))
                .setControllerAdvice(new cl.duoc.mastermartini.ubicaciones.exception.GlobalExceptionHandler()).build();
    }

    @Test
    void listar() throws Exception {
        when(servicio.listar()).thenReturn(List.of(registro));
        mockMvc.perform(get(RUTA)).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(ID));
        verify(servicio).listar();
    }

    @Test
    void crear() throws Exception {
        when(servicio.crear(any(PuntoVentaDTO.class))).thenReturn(registro);
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content(DATOS))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(ID));
        verify(servicio).crear(any(PuntoVentaDTO.class));
    }

    @Test
    void datosInvalidos() throws Exception {
        mockMvc.perform(post(RUTA).contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.error").isNotEmpty());
        verifyNoInteractions(servicio);
    }

}
