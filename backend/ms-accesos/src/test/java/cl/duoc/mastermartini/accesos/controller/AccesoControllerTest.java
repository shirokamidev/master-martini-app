package cl.duoc.mastermartini.accesos.controller;

import cl.duoc.mastermartini.accesos.dto.SesionDTO;
import cl.duoc.mastermartini.accesos.exception.GlobalExceptionHandler;
import cl.duoc.mastermartini.accesos.service.AccesoService;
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
class AccesoControllerTest {

    @Mock
    private AccesoService servicio;
    private MockMvc mockMvc;
    private SesionDTO sesion;
    private static final String LOGIN = "{\"correo\":\"persona@ejemplo.cl\",\"clave\":\"ejemplo123\"}";
    private static final String REGISTRO = "{\"correo\":\"persona@ejemplo.cl\",\"nombre\":\"Persona\",\"clave\":\"ejemplo123\"}";

    @BeforeEach
    void preparar() {
        sesion = new SesionDTO("token-simulado", "507f1f77bcf86cd799439011", "Persona", "persona@ejemplo.cl", "PERSONA");
        mockMvc = MockMvcBuilders.standaloneSetup(new AccesoController(servicio))
                .setControllerAdvice(new GlobalExceptionHandler()).build();
    }

    @Test
    void datosInvalidos() throws Exception {
        mockMvc.perform(post("/api/v1/accesos/login").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.error").isNotEmpty());
        verifyNoInteractions(servicio);
    }

    @Test
    void incorrectaRechazaElRegistroDeAdministradores() throws Exception {
        String datos = "{\"correo\":\"persona@ejemplo.cl\",\"nombre\":\"Persona\",\"clave\":\"ejemplo123\",\"rol\":\"ADMIN\"}";
        mockMvc.perform(post("/api/v1/accesos/registro").contentType(MediaType.APPLICATION_JSON).content(datos))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.error").isNotEmpty());
        verifyNoInteractions(servicio);
    }

    @Test
    void rechazaEtiquetasEnNombreDeRegistro() throws Exception {
        String datos = "{\"correo\":\"persona@ejemplo.cl\",\"nombre\":\"<etiqueta>\",\"clave\":\"ejemplo123\"}";
        mockMvc.perform(post("/api/v1/accesos/registro").contentType(MediaType.APPLICATION_JSON).content(datos))
                .andExpect(status().is(422))
                .andExpect(jsonPath("$.error").isNotEmpty());
        verifyNoInteractions(servicio);
    }

    @Test
    void rechazaLaRutaAntiguaDeAutenticacion() throws Exception {
        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(LOGIN))
                .andExpect(status().isNotFound());

        verifyNoInteractions(servicio);
    }
}
