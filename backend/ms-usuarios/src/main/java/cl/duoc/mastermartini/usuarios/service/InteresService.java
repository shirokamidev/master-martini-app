package cl.duoc.mastermartini.usuarios.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.usuarios.dto.InteresDTO;
import cl.duoc.mastermartini.usuarios.model.Interes;
import cl.duoc.mastermartini.usuarios.repository.InteresRepository;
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
public class InteresService {

    private final InteresRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public InteresService(InteresRepository repositorio, IntegridadReferencial integridadReferencial) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<InteresDTO> listar() {
        List<Interes> registros = repositorio.findAll();
        List<InteresDTO> listado = new ArrayList<>();

        for (Interes entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public InteresDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public InteresDTO crear(InteresDTO datos) {
        log.info("Operación crear en Interes");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        Interes entidad = new Interes();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public InteresDTO actualizar(String id, InteresDTO datos) {
        log.info("Operación actualizar en Interes");
        Interes entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Interes");
        Interes entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Interes buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Interes entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(InteresDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Interes entidad, InteresDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setNombre(datos.getNombre());
        entidad.setPersonalizado(datos.getPersonalizado());
        entidad.setActivo(datos.getActivo());
    }

    private InteresDTO convertir(Interes entidad) {
        InteresDTO datos = new InteresDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setNombre(entidad.getNombre());
        datos.setPersonalizado(entidad.getPersonalizado());
        datos.setActivo(entidad.getActivo());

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
