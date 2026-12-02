package cl.duoc.mastermartini.comunicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.ConsultaDTO;
import cl.duoc.mastermartini.comunicaciones.dto.MensajeDTO;
import cl.duoc.mastermartini.comunicaciones.model.Mensaje;
import cl.duoc.mastermartini.comunicaciones.repository.MensajeRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class MensajeService {

    private final MensajeRepository repositorio;
    private final IntegridadReferencial integridadReferencial;
    private final ConsultaService consultas;
    private final ReferenciaRemotaService referenciasRemotas;
    private final cl.duoc.mastermartini.comunicaciones.repository.NotificacionRepository notificaciones;

    public MensajeService(
            MensajeRepository repositorio,
            IntegridadReferencial integridadReferencial,
            ConsultaService consultas,
            ReferenciaRemotaService referenciasRemotas,
            cl.duoc.mastermartini.comunicaciones.repository.NotificacionRepository notificaciones
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
        this.consultas = consultas;
        this.referenciasRemotas = referenciasRemotas;
        this.notificaciones = notificaciones;
    }

    public List<MensajeDTO> listar() {
        List<Mensaje> registros = repositorio.findAll();
        List<MensajeDTO> listado = new ArrayList<>();

        for (Mensaje entidad : registros) {
            if (puedeConsultar(entidad)) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public MensajeDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public MensajeDTO crear(MensajeDTO datos) {
        log.info("Operación crear en Mensaje");
        ConsultaDTO consulta = consultas.obtener(datos.getConsultaId());
        if ("Cerrada".equalsIgnoreCase(consulta.getEstado())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La consulta está cerrada");
        }
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        boolean administrador = autenticacion.getAuthorities().stream()
                .anyMatch(autoridad -> "ROLE_ADMIN".equals(autoridad.getAuthority()));
        boolean propietario = consulta.getUsuarioId() != null
                && autenticacion.getName().equalsIgnoreCase(consulta.getUsuarioId());
        if (!administrador && !propietario) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo un administrador puede responder esta consulta");
        }
        datos.setAutorUsuarioId(autenticacion.getName());
        datos.setFecha(System.currentTimeMillis());
        validar(datos);
        Mensaje entidad = new Mensaje();
        asignar(entidad, datos);
        if (administrador) {
            entidad.setNombreAutor(referenciasRemotas.nombreAdministrador());
        }
        Mensaje guardado = repositorio.save(entidad);
        if (administrador && consulta.getUsuarioId() == null) {
            consulta.setEstado("Respondida");
            consultas.actualizar(consulta.getId(), consulta);
        }
        boolean personal = autenticacion.getAuthorities().stream().anyMatch(autoridad -> List.of("ROLE_ADMIN", "ROLE_MARKETING").contains(autoridad.getAuthority()));
        if (!personal) {
            cl.duoc.mastermartini.comunicaciones.model.Notificacion aviso = new cl.duoc.mastermartini.comunicaciones.model.Notificacion();
            aviso.setAudiencia("PERSONAL_CONTACTO");
            aviso.setTitulo("Nuevo seguimiento de consulta");
            aviso.setDescripcion(consulta.getAsunto());
            aviso.setTipo("RESPUESTA");
            aviso.setFecha(System.currentTimeMillis());
            aviso.setRutaDestino("gestion?seccion=Consultas");
            aviso.setLeida(false);
            notificaciones.save(aviso);
        }
        return convertir(guardado);
    }

    public MensajeDTO actualizar(String id, MensajeDTO datos) {
        log.info("Operación actualizar en Mensaje");
        Mensaje entidad = buscar(id);
        if (!entidad.getConsultaId().equals(datos.getConsultaId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No se puede cambiar la consulta de un mensaje");
        }
        entidad.setTexto(datos.getTexto());
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Mensaje");
        Mensaje entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Mensaje buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Mensaje entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        consultas.obtener(entidad.getConsultaId());

        return entidad;
    }

    private boolean puedeConsultar(Mensaje mensaje) {
        try {
            consultas.obtener(mensaje.getConsultaId());
            return true;
        } catch (ResponseStatusException error) {
            if (error.getStatusCode().value() == 403 || error.getStatusCode().value() == 404) {
                return false;
            }
            throw error;
        }
    }

    private void validar(MensajeDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Mensaje entidad, MensajeDTO datos) {
        entidad.setConsultaId(datos.getConsultaId());
        entidad.setTexto(datos.getTexto());
        entidad.setAutorUsuarioId(datos.getAutorUsuarioId());
        entidad.setFecha(datos.getFecha());
    }

    private MensajeDTO convertir(Mensaje entidad) {
        MensajeDTO datos = new MensajeDTO();
        datos.setId(entidad.getId());
        datos.setConsultaId(entidad.getConsultaId());
        datos.setTexto(entidad.getTexto());
        datos.setAutorUsuarioId(entidad.getAutorUsuarioId());
        datos.setFecha(entidad.getFecha());

        return datos;
    }
}
