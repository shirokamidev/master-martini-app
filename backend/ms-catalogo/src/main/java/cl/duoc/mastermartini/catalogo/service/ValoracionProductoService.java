package cl.duoc.mastermartini.catalogo.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.catalogo.dto.ValoracionProductoDTO;
import cl.duoc.mastermartini.catalogo.model.ValoracionProducto;
import cl.duoc.mastermartini.catalogo.repository.ValoracionProductoRepository;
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
public class ValoracionProductoService {

    private final ValoracionProductoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ValoracionProductoService(
            ValoracionProductoRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ValoracionProductoDTO> listar() {
        List<ValoracionProducto> registros = repositorio.findAll();
        List<ValoracionProductoDTO> listado = new ArrayList<>();

        for (ValoracionProducto entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public ValoracionProductoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ValoracionProductoDTO crear(ValoracionProductoDTO datos) {
        log.info("Operación crear en ValoracionProducto");
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        ValoracionProducto entidad = new ValoracionProducto();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ValoracionProductoDTO actualizar(String id, ValoracionProductoDTO datos) {
        log.info("Operación actualizar en ValoracionProducto");
        ValoracionProducto entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en ValoracionProducto");
        ValoracionProducto entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private ValoracionProducto buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        ValoracionProducto entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(ValoracionProductoDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(ValoracionProducto entidad, ValoracionProductoDTO datos) {
        entidad.setProductoId(datos.getProductoId());
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setPuntuacion(datos.getPuntuacion());
    }

    private ValoracionProductoDTO convertir(ValoracionProducto entidad) {
        ValoracionProductoDTO datos = new ValoracionProductoDTO();
        datos.setId(entidad.getId());
        datos.setProductoId(entidad.getProductoId());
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
