package cl.duoc.mastermartini.usuarios.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.usuarios.dto.UsuarioDTO;
import cl.duoc.mastermartini.usuarios.dto.EmpresaPublicaDTO;
import cl.duoc.mastermartini.usuarios.model.Usuario;
import cl.duoc.mastermartini.usuarios.repository.UsuarioRepository;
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
public class UsuarioService {

    private final UsuarioRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public UsuarioService(UsuarioRepository repositorio, IntegridadReferencial integridadReferencial) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<UsuarioDTO> listar() {
        List<Usuario> registros = repositorio.findAll();
        List<UsuarioDTO> listado = new ArrayList<>();

        for (Usuario entidad : registros) {
            if (puedeAcceder(entidad.getUsuarioId())) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public List<EmpresaPublicaDTO> listarEmpresasPublicas() {
        List<EmpresaPublicaDTO> listado = new ArrayList<>();
        for (Usuario empresa : repositorio.findByTipoCuenta("EMPRESA")) {
            listado.add(new EmpresaPublicaDTO(empresa.getCorreo(), empresa.getRazonSocial(),
                    empresa.getComuna(), empresa.getComunaId()));
        }
        return listado;
    }

    public UsuarioDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public UsuarioDTO crear(UsuarioDTO datos) {
        log.info("Operación crear en Usuario");
        verificarPropietario(datos.getUsuarioId());
        validarIdentidad(datos);
        validar(datos);
        Usuario entidad = new Usuario();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public UsuarioDTO actualizar(String id, UsuarioDTO datos) {
        log.info("Operación actualizar en Usuario");
        Usuario entidad = buscar(id);
        verificarPropietario(datos.getUsuarioId());
        if (!java.util.Objects.equals(entidad.getUsuarioId(), datos.getUsuarioId()) || !java.util.Objects.equals(entidad.getTipoCuenta(), datos.getTipoCuenta()) || !java.util.Objects.equals(entidad.getCorreo(), datos.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No se puede modificar la identidad o el rol del usuario");
        }
        validarIdentidad(datos);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Usuario");
        Usuario entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Usuario buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Usuario entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        verificarPropietario(entidad.getUsuarioId());

        return entidad;
    }

    private void validar(UsuarioDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Usuario entidad, UsuarioDTO datos) {
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setNombre(datos.getNombre());
        entidad.setCorreo(datos.getCorreo());
        entidad.setPrimerNombre(datos.getPrimerNombre());
        entidad.setSegundoNombre(datos.getSegundoNombre());
        entidad.setPrimerApellido(datos.getPrimerApellido());
        entidad.setSegundoApellido(datos.getSegundoApellido());
        entidad.setEmail(datos.getEmail());
        entidad.setTelefono(datos.getTelefono());
        entidad.setComuna(datos.getComuna());
        entidad.setComunaId(datos.getComunaId());
        entidad.setRutNumero(datos.getRutNumero());
        entidad.setRutDv(datos.getRutDv());
        entidad.setTipoCuenta(datos.getTipoCuenta());
        entidad.setTamanoNegocio(datos.getTamanoNegocio());
        entidad.setRazonSocial(datos.getRazonSocial());
        entidad.setGiroComercial(datos.getGiroComercial());
        entidad.setImagenUri(datos.getImagenUri());
    }

    private UsuarioDTO convertir(Usuario entidad) {
        UsuarioDTO datos = new UsuarioDTO();
        datos.setId(entidad.getId());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setNombre(entidad.getNombre());
        datos.setCorreo(entidad.getCorreo());
        datos.setPrimerNombre(entidad.getPrimerNombre());
        datos.setSegundoNombre(entidad.getSegundoNombre());
        datos.setPrimerApellido(entidad.getPrimerApellido());
        datos.setSegundoApellido(entidad.getSegundoApellido());
        datos.setEmail(entidad.getEmail());
        datos.setTelefono(entidad.getTelefono());
        datos.setComuna(entidad.getComuna());
        datos.setComunaId(entidad.getComunaId());
        datos.setRutNumero(entidad.getRutNumero());
        datos.setRutDv(entidad.getRutDv());
        datos.setTipoCuenta(entidad.getTipoCuenta());
        datos.setTamanoNegocio(entidad.getTamanoNegocio());
        datos.setRazonSocial(entidad.getRazonSocial());
        datos.setGiroComercial(entidad.getGiroComercial());
        datos.setImagenUri(entidad.getImagenUri());

        return datos;
    }

    private void validarIdentidad(UsuarioDTO datos) {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion.getAuthorities().stream().anyMatch(autoridad -> autoridad.getAuthority().equals("ROLE_ADMIN"))) {
            return;
        }
        if (!autenticacion.getName().equalsIgnoreCase(datos.getCorreo()) || !autenticacion.getName().equalsIgnoreCase(datos.getEmail() == null ? datos.getCorreo() : datos.getEmail())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Correo distinto al de la cuenta autenticada");
        }
        if (datos.getTipoCuenta() != null && autenticacion.getAuthorities().stream().noneMatch(autoridad -> autoridad.getAuthority().equals("ROLE_" + datos.getTipoCuenta()))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Rol de usuario no válido");
        }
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
