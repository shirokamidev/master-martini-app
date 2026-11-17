package cl.duoc.mastermartini.contenidos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.contenidos.dto.ProgresoModuloDTO;
import cl.duoc.mastermartini.contenidos.model.ProgresoModulo;
import cl.duoc.mastermartini.contenidos.repository.ProgresoModuloRepository;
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
public class ProgresoModuloService {

    private final ProgresoModuloRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ProgresoModuloService(
            ProgresoModuloRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ProgresoModuloDTO> listar() {
        List<ProgresoModulo> registros = repositorio.findAll();
        List<ProgresoModuloDTO> listado = new ArrayList<>();

        for (ProgresoModulo entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public ProgresoModuloDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ProgresoModuloDTO crear(ProgresoModuloDTO datos) {
        log.info("Operación crear en ProgresoModulo");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        ProgresoModulo entidad = new ProgresoModulo();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ProgresoModuloDTO actualizar(String id, ProgresoModuloDTO datos) {
        log.info("Operación actualizar en ProgresoModulo");
        ProgresoModulo entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en ProgresoModulo");
        ProgresoModulo entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private ProgresoModulo buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        ProgresoModulo entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(ProgresoModuloDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(ProgresoModulo entidad, ProgresoModuloDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setModuloId(datos.getModuloId());
        entidad.setCompletado(datos.getCompletado());
        entidad.setFechaActualizacion(datos.getFechaActualizacion());
    }

    private ProgresoModuloDTO convertir(ProgresoModulo entidad) {
        ProgresoModuloDTO datos = new ProgresoModuloDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setModuloId(entidad.getModuloId());
        datos.setCompletado(entidad.getCompletado());
        datos.setFechaActualizacion(entidad.getFechaActualizacion());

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
