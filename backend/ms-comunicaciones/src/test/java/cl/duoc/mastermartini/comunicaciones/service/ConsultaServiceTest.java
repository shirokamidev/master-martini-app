package cl.duoc.mastermartini.comunicaciones.service;

import cl.duoc.mastermartini.comunicaciones.dto.ConsultaDTO;
import cl.duoc.mastermartini.comunicaciones.model.Consulta;
import cl.duoc.mastermartini.comunicaciones.repository.ConsultaRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsultaServiceTest {

    private static final String ID = "507f1f77bcf86cd799439011";
    @Mock
    private ConsultaRepository repositorio;
    @Mock
    private IntegridadReferencial integridadReferencial;
    @Mock
    private cl.duoc.mastermartini.comunicaciones.repository.MensajeRepository mensajes;
    @InjectMocks
    private ConsultaService servicio;

    @AfterEach
    void limpiar() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void correctaPermiteOcultarSinCambiarEstado() {
        autenticar("PERSONA");
        Consulta consulta = consulta("persona@ejemplo.cl");
        when(repositorio.findById(ID)).thenReturn(Optional.of(consulta));
        when(repositorio.save(consulta)).thenReturn(consulta);
        ConsultaDTO datos = new ConsultaDTO();
        datos.setEstado("Cerrada");
        datos.setOcultaHistorial(true);
        datos.setMensaje("Texto cambiado");
        ConsultaDTO resultado = servicio.actualizar(ID, datos);
        assertTrue(resultado.getOcultaHistorial());
        assertEquals("Recibida", resultado.getEstado());
        assertEquals("Mensaje original", resultado.getMensaje());
    }

    @Test
    void incorrectaRechazaConsultaAjena() {
        autenticar("PERSONA");
        when(repositorio.findById(ID)).thenReturn(Optional.of(consulta("otra@ejemplo.cl")));
        assertEquals(HttpStatus.FORBIDDEN, assertThrows(ResponseStatusException.class, () -> servicio.obtener(ID)).getStatusCode());
    }

    @Test
    void correctaAdministradorCierraConsulta() {
        autenticar("ADMIN");
        Consulta consulta = consulta("otra@ejemplo.cl");
        when(repositorio.findById(ID)).thenReturn(Optional.of(consulta));
        when(repositorio.save(consulta)).thenReturn(consulta);
        ConsultaDTO datos = new ConsultaDTO();
        datos.setEstado("Cerrada");
        assertEquals("Cerrada", servicio.actualizar(ID, datos).getEstado());
    }

    @Test
    void invitadoRecibeCodigoGeneradoPorServidor() {
        ConsultaDTO datos = new ConsultaDTO();
        datos.setCorreo("invitado@ejemplo.cl");
        datos.setCodigo("CODIGO-ELEGIDO");
        when(repositorio.save(any(Consulta.class))).thenAnswer(invocacion -> invocacion.getArgument(0));
        ConsultaDTO resultado = servicio.crear(datos);
        assertNull(resultado.getUsuarioId());
        assertTrue(resultado.getCodigo().matches("[A-F0-9]{24}"));
        assertEquals("Recibida", resultado.getEstado());
    }

    @Test
    void invitadoConsultaRespuestaConAutorFechaYContactoProtegido() {
        String codigo = "ABCDEF123456ABCDEF123456";
        Consulta consulta = consulta(null);
        consulta.setCodigo(codigo);
        consulta.setCorreo("camila@dulcearrayan.cl");
        consulta.setTelefono("+56968423715");
        consulta.setPrimerNombre("Camila");
        var mensaje = new cl.duoc.mastermartini.comunicaciones.model.Mensaje();
        mensaje.setNombreAutor("Benjamín Aliste");
        mensaje.setTexto("Respuesta del administrador");
        mensaje.setFecha(1793133720000L);
        when(repositorio.findByCodigoAndUsuarioIdIsNull(codigo)).thenReturn(Optional.of(consulta));
        when(mensajes.findByConsultaIdOrderByFechaAsc(ID)).thenReturn(List.of(mensaje));
        var resultado = servicio.consultarCodigo(codigo.toLowerCase());
        assertEquals("Benjamín Aliste", resultado.getRespuestas().getFirst().getNombreAutor());
        assertEquals("Respuesta del administrador", resultado.getRespuestas().getFirst().getTexto());
        assertEquals(1793133720000L, resultado.getRespuestas().getFirst().getFecha());
        assertEquals("ca***@dulcearrayan.cl", resultado.getCorreo());
        assertEquals("+569****3715", resultado.getTelefono());
        assertEquals("Camila", resultado.getPrimerNombre());
        assertEquals("Mensaje original", resultado.getMensaje());
    }

    @Test
    void codigoDesconocidoDevuelve404() {
        String codigo = "ABCDEF123456ABCDEF123456";
        when(repositorio.findByCodigoAndUsuarioIdIsNull(codigo)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.NOT_FOUND, assertThrows(ResponseStatusException.class,
                () -> servicio.consultarCodigo(codigo)).getStatusCode());
        verifyNoInteractions(mensajes);
    }

    private void autenticar(String rol) {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("persona@ejemplo.cl", "Bearer prueba", List.of(new SimpleGrantedAuthority("ROLE_" + rol))));
    }

    private Consulta consulta(String correo) {
        Consulta consulta = new Consulta();
        consulta.setId(ID);
        consulta.setUsuarioId(correo);
        consulta.setCorreo(correo);
        consulta.setEstado("Recibida");
        consulta.setMensaje("Mensaje original");
        return consulta;
    }
}
