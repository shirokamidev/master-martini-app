package cl.duoc.mastermartini.comunicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.NotificacionDTO;
import cl.duoc.mastermartini.comunicaciones.model.Notificacion;
import cl.duoc.mastermartini.comunicaciones.repository.NotificacionRepository;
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
public class NotificacionService {

    private final NotificacionRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public NotificacionService(
            NotificacionRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<NotificacionDTO> listar() {
        List<Notificacion> registros = repositorio.findAll();
        List<NotificacionDTO> listado = new ArrayList<>();

        for (Notificacion entidad : registros) {
            if (!Boolean.TRUE.equals(entidad.getOcultaHistorialPublicacion()) && !"FAVORITOS".equals(entidad.getTipo()) && puedeConsultar(entidad)) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public NotificacionDTO obtener(String id) {
        Notificacion aviso = buscar(id);
        if (Boolean.TRUE.equals(aviso.getOcultaHistorialPublicacion()) || "FAVORITOS".equals(aviso.getTipo())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La notificación ya no está disponible");
        }
        return convertir(aviso);
    }

    public NotificacionDTO crear(NotificacionDTO datos) {
        log.info("Operación crear en Notificacion");
        if ("FAVORITOS".equals(datos.getTipo())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "Los favoritos no generan notificaciones");
        }
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion != null) {
            boolean personal = autenticacion.getAuthorities().stream().anyMatch(autoridad -> List.of("ROLE_ADMIN", "ROLE_MARKETING").contains(autoridad.getAuthority()));
            boolean chef = autenticacion.getAuthorities().stream().anyMatch(autoridad -> "ROLE_CHEF_INTERNO".equals(autoridad.getAuthority()));
            boolean propio = autenticacion.getName().equalsIgnoreCase(datos.getUsuarioId()) && "FAVORITOS".equals(datos.getTipo());
            if (!personal && (datos.getAudiencia() != null || (!propio && !(chef && "INTERESES".equals(datos.getTipo()))))) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tiene permiso para crear esta notificación");
            }
        }
        Notificacion entidad = new Notificacion();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public NotificacionDTO actualizar(String id, NotificacionDTO datos) {
        log.info("Operación actualizar en Notificacion");
        Notificacion entidad = buscar(id);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Notificacion");
        Notificacion entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Notificacion buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Notificacion entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        if (!puedeConsultar(entidad)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tiene permiso para esta notificación");
        }

        return entidad;
    }

    private boolean puedeConsultar(Notificacion notificacion) {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion == null) {
            return false;
        }
        if (autenticacion.getAuthorities().stream().anyMatch(autoridad -> List.of("ROLE_ADMIN", "ROLE_MARKETING").contains(autoridad.getAuthority()))) {
            return true;
        }
        if ("PERSONAL_CONTACTO".equals(notificacion.getAudiencia())) {
            return false;
        }
        return notificacion.getUsuarioId() == null || autenticacion.getName().equalsIgnoreCase(notificacion.getUsuarioId())
                || notificacion.getUsuarioId().equals(autenticacion.getDetails());
    }

    private void asignar(Notificacion entidad, NotificacionDTO datos) {
        entidad.setTitulo(datos.getTitulo());
        entidad.setDescripcion(datos.getDescripcion());
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setAudiencia(datos.getAudiencia());
        entidad.setTipo(datos.getTipo());
        entidad.setFecha(datos.getFecha());
        entidad.setLeida(datos.getLeida());
        entidad.setEntregadaSistema(datos.getEntregadaSistema());
        entidad.setRutaDestino(datos.getRutaDestino());
        entidad.setOcultaHistorialPublicacion(datos.getOcultaHistorialPublicacion());
        entidad.setIdLocal(datos.getIdLocal());
    }

    private NotificacionDTO convertir(Notificacion entidad) {
        NotificacionDTO datos = new NotificacionDTO();
        datos.setId(entidad.getId());
        datos.setTitulo(entidad.getTitulo());
        datos.setDescripcion(entidad.getDescripcion());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setAudiencia(entidad.getAudiencia());
        datos.setTipo(entidad.getTipo());
        datos.setFecha(entidad.getFecha());
        datos.setLeida(entidad.getLeida());
        datos.setEntregadaSistema(entidad.getEntregadaSistema());
        datos.setRutaDestino(entidad.getRutaDestino());
        datos.setOcultaHistorialPublicacion(entidad.getOcultaHistorialPublicacion());
        datos.setIdLocal(entidad.getIdLocal());

        return datos;
    }
}
