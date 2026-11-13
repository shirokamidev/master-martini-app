package cl.duoc.mastermartini.usuarios.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.usuarios.dto.SuscripcionDTO;
import cl.duoc.mastermartini.usuarios.model.Suscripcion;
import cl.duoc.mastermartini.usuarios.repository.SuscripcionRepository;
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
public class SuscripcionService {

    private final SuscripcionRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public SuscripcionService(
            SuscripcionRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<SuscripcionDTO> listar() {
        List<Suscripcion> registros = repositorio.findAll();
        List<SuscripcionDTO> listado = new ArrayList<>();

        for (Suscripcion entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public SuscripcionDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public SuscripcionDTO crear(SuscripcionDTO datos) {
        log.info("Operación crear en Suscripcion");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        Suscripcion entidad = new Suscripcion();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public SuscripcionDTO actualizar(String id, SuscripcionDTO datos) {
        log.info("Operación actualizar en Suscripcion");
        Suscripcion entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Suscripcion");
        Suscripcion entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Suscripcion buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Suscripcion entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(SuscripcionDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Suscripcion entidad, SuscripcionDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setCategoria(datos.getCategoria());
        entidad.setPrimerNombre(datos.getPrimerNombre());
        entidad.setSegundoNombre(datos.getSegundoNombre());
        entidad.setPrimerApellido(datos.getPrimerApellido());
        entidad.setSegundoApellido(datos.getSegundoApellido());
        entidad.setCorreo(datos.getCorreo());
        entidad.setInteres(datos.getInteres());
        entidad.setAceptoPrivacidad(datos.getAceptoPrivacidad());
        entidad.setAceptoComunicaciones(datos.getAceptoComunicaciones());
        entidad.setFecha(datos.getFecha());
    }

    private SuscripcionDTO convertir(Suscripcion entidad) {
        SuscripcionDTO datos = new SuscripcionDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setCategoria(entidad.getCategoria());
        datos.setPrimerNombre(entidad.getPrimerNombre());
        datos.setSegundoNombre(entidad.getSegundoNombre());
        datos.setPrimerApellido(entidad.getPrimerApellido());
        datos.setSegundoApellido(entidad.getSegundoApellido());
        datos.setCorreo(entidad.getCorreo());
        datos.setInteres(entidad.getInteres());
        datos.setAceptoPrivacidad(entidad.getAceptoPrivacidad());
        datos.setAceptoComunicaciones(entidad.getAceptoComunicaciones());
        datos.setFecha(entidad.getFecha());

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
