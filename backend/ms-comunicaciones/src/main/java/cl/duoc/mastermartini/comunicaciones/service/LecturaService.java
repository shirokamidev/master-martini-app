package cl.duoc.mastermartini.comunicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.LecturaDTO;
import cl.duoc.mastermartini.comunicaciones.model.Lectura;
import cl.duoc.mastermartini.comunicaciones.repository.LecturaRepository;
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
public class LecturaService {

    private final LecturaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public LecturaService(LecturaRepository repositorio, IntegridadReferencial integridadReferencial) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<LecturaDTO> listar() {
        List<Lectura> registros = repositorio.findAll();
        List<LecturaDTO> listado = new ArrayList<>();

        for (Lectura entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public LecturaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public LecturaDTO crear(LecturaDTO datos) {
        log.info("Operación crear en Lectura");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        Lectura entidad = new Lectura();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public LecturaDTO actualizar(String id, LecturaDTO datos) {
        log.info("Operación actualizar en Lectura");
        Lectura entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Lectura");
        Lectura entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Lectura buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Lectura entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(LecturaDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Lectura entidad, LecturaDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setNotificacionId(datos.getNotificacionId());
        entidad.setLeida(datos.getLeida());
        entidad.setEntregadaSistema(datos.getEntregadaSistema());
        entidad.setOculta(datos.getOculta());
    }

    private LecturaDTO convertir(Lectura entidad) {
        LecturaDTO datos = new LecturaDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setNotificacionId(entidad.getNotificacionId());
        datos.setLeida(entidad.getLeida());
        datos.setEntregadaSistema(entidad.getEntregadaSistema());
        datos.setOculta(entidad.getOculta());

        return datos;
    }

    private boolean puedeAcceder(String usuarioId) {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion == null || !autenticacion.isAuthenticated()) {
            return false;
        }
        if (autenticacion.getAuthorities().stream().anyMatch(autoridad -> autoridad.getAuthority().equals("ROLE_ADMIN"))) {
            return true;
        }
        return autenticacion.getName().equalsIgnoreCase(usuarioId == null ? "" : usuarioId)
                || (usuarioId != null && usuarioId.equals(autenticacion.getDetails()));
    }

    private void verificarPropietario(String usuarioId) {
        if (!puedeAcceder(usuarioId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tiene permiso para este registro");
        }
    }
}
