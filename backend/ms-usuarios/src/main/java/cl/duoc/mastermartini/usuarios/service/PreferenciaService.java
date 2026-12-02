package cl.duoc.mastermartini.usuarios.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.usuarios.dto.PreferenciaDTO;
import cl.duoc.mastermartini.usuarios.model.Preferencia;
import cl.duoc.mastermartini.usuarios.repository.PreferenciaRepository;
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
public class PreferenciaService {

    private final PreferenciaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public PreferenciaService(
            PreferenciaRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<PreferenciaDTO> listar() {
        List<Preferencia> registros = repositorio.findAll();
        List<PreferenciaDTO> listado = new ArrayList<>();

        for (Preferencia entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public PreferenciaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public PreferenciaDTO crear(PreferenciaDTO datos) {
        log.info("Operación crear en Preferencia");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        Preferencia entidad = new Preferencia();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public PreferenciaDTO actualizar(String id, PreferenciaDTO datos) {
        log.info("Operación actualizar en Preferencia");
        Preferencia entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Preferencia");
        Preferencia entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Preferencia buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Preferencia entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(PreferenciaDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Preferencia entidad, PreferenciaDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setAvisosFavoritos(datos.getAvisosFavoritos());
        entidad.setAvisosIntereses(datos.getAvisosIntereses());
        entidad.setAvisosNovedades(datos.getAvisosNovedades());
    }

    private PreferenciaDTO convertir(Preferencia entidad) {
        PreferenciaDTO datos = new PreferenciaDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setAvisosFavoritos(entidad.getAvisosFavoritos());
        datos.setAvisosIntereses(entidad.getAvisosIntereses());
        datos.setAvisosNovedades(entidad.getAvisosNovedades());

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
