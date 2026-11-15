package cl.duoc.mastermartini.recetas.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.recetas.dto.ValoracionRecetaDTO;
import cl.duoc.mastermartini.recetas.model.ValoracionReceta;
import cl.duoc.mastermartini.recetas.repository.ValoracionRecetaRepository;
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
public class ValoracionRecetaService {

    private final ValoracionRecetaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ValoracionRecetaService(
            ValoracionRecetaRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ValoracionRecetaDTO> listar() {
        List<ValoracionReceta> registros = repositorio.findAll();
        List<ValoracionRecetaDTO> listado = new ArrayList<>();

        for (ValoracionReceta entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public ValoracionRecetaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ValoracionRecetaDTO crear(ValoracionRecetaDTO datos) {
        log.info("Operación crear en ValoracionReceta");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        ValoracionReceta entidad = new ValoracionReceta();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ValoracionRecetaDTO actualizar(String id, ValoracionRecetaDTO datos) {
        log.info("Operación actualizar en ValoracionReceta");
        ValoracionReceta entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en ValoracionReceta");
        ValoracionReceta entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private ValoracionReceta buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        ValoracionReceta entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(ValoracionRecetaDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(ValoracionReceta entidad, ValoracionRecetaDTO datos) {
        entidad.setRecetaId(datos.getRecetaId());
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setPuntuacion(datos.getPuntuacion());
    }

    private ValoracionRecetaDTO convertir(ValoracionReceta entidad) {
        ValoracionRecetaDTO datos = new ValoracionRecetaDTO();
        datos.setId(entidad.getId());
        datos.setRecetaId(entidad.getRecetaId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setPuntuacion(entidad.getPuntuacion());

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
