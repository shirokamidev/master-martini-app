package cl.duoc.mastermartini.contenidos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.contenidos.dto.ValoracionContenidoDTO;
import cl.duoc.mastermartini.contenidos.model.ValoracionContenido;
import cl.duoc.mastermartini.contenidos.repository.ValoracionContenidoRepository;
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
public class ValoracionContenidoService {

    private final ValoracionContenidoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ValoracionContenidoService(
            ValoracionContenidoRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ValoracionContenidoDTO> listar() {
        List<ValoracionContenido> registros = repositorio.findAll();
        List<ValoracionContenidoDTO> listado = new ArrayList<>();

        for (ValoracionContenido entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public ValoracionContenidoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ValoracionContenidoDTO crear(ValoracionContenidoDTO datos) {
        log.info("Operación crear en ValoracionContenido");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        ValoracionContenido entidad = new ValoracionContenido();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ValoracionContenidoDTO actualizar(String id, ValoracionContenidoDTO datos) {
        log.info("Operación actualizar en ValoracionContenido");
        ValoracionContenido entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en ValoracionContenido");
        ValoracionContenido entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private ValoracionContenido buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        ValoracionContenido entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(ValoracionContenidoDTO datos) {
        Integer puntuacion = datos.getPuntuacion();
        if ("VIDEO".equals(datos.getTipo())) {
            if (puntuacion == null || (puntuacion != -1 && puntuacion != 1)) {
                throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La reacción del video debe ser -1 o 1");
            }
        } else if (puntuacion == null || puntuacion < 1 || puntuacion > 5) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La valoración debe estar entre 1 y 5");
        }
        integridadReferencial.validar(datos);
    }

    private void asignar(ValoracionContenido entidad, ValoracionContenidoDTO datos) {
        entidad.setContenidoId(datos.getContenidoId());
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setPuntuacion(datos.getPuntuacion());
        entidad.setTipo(datos.getTipo());
    }

    private ValoracionContenidoDTO convertir(ValoracionContenido entidad) {
        ValoracionContenidoDTO datos = new ValoracionContenidoDTO();
        datos.setId(entidad.getId());
        datos.setContenidoId(entidad.getContenidoId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setPuntuacion(entidad.getPuntuacion());
        datos.setTipo(entidad.getTipo());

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
