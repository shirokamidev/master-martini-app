package cl.duoc.mastermartini.usuarios.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.usuarios.dto.FavoritoDTO;
import cl.duoc.mastermartini.usuarios.model.Favorito;
import cl.duoc.mastermartini.usuarios.repository.FavoritoRepository;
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
public class FavoritoService {

    private final FavoritoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public FavoritoService(
            FavoritoRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<FavoritoDTO> listar() {
        List<Favorito> registros = repositorio.findAll();
        List<FavoritoDTO> listado = new ArrayList<>();

        for (Favorito entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public FavoritoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public FavoritoDTO crear(FavoritoDTO datos) {
        log.info("Operación crear en Favorito");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        Favorito entidad = new Favorito();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public FavoritoDTO actualizar(String id, FavoritoDTO datos) {
        log.info("Operación actualizar en Favorito");
        Favorito entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Favorito");
        Favorito entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Favorito buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Favorito entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(FavoritoDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Favorito entidad, FavoritoDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setTipo(datos.getTipo());
        entidad.setContenidoId(datos.getContenidoId());
    }

    private FavoritoDTO convertir(Favorito entidad) {
        FavoritoDTO datos = new FavoritoDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setTipo(entidad.getTipo());
        datos.setContenidoId(entidad.getContenidoId());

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
