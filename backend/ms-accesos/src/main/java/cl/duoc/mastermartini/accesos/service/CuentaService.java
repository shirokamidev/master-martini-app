package cl.duoc.mastermartini.accesos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.accesos.dto.CuentaAdministracionDTO;
import cl.duoc.mastermartini.accesos.dto.CuentaRespuestaDTO;
import cl.duoc.mastermartini.accesos.model.Cuenta;
import cl.duoc.mastermartini.accesos.repository.CuentaRepository;
import cl.duoc.mastermartini.accesos.validation.ValidadorContrasena;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class CuentaService {

    private final CuentaRepository repositorio;
    private final PasswordEncoder encoder;

    public CuentaService(CuentaRepository repositorio, PasswordEncoder encoder) {
        this.repositorio = repositorio;
        this.encoder = encoder;
    }

    public List<CuentaRespuestaDTO> listar() {
        List<Cuenta> registros = repositorio.findAll();
        List<CuentaRespuestaDTO> listado = new ArrayList<>();

        for (Cuenta entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public CuentaRespuestaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public CuentaRespuestaDTO crear(CuentaAdministracionDTO datos) {
        log.info("Operación crear en Cuenta");
        String correo = datos.getCorreo().trim().toLowerCase(Locale.ROOT);

        if (repositorio.findByCorreoIgnoreCase(correo).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Correo registrado");
        }

        validarClave(datos.getClave());
        Cuenta cuenta = new Cuenta(
                correo,
                datos.getNombre().trim(),
                encoder.encode(datos.getClave()),
                datos.getRol()
        );
        cuenta = repositorio.save(cuenta);

        return convertir(cuenta);
    }

    public CuentaRespuestaDTO actualizar(String id, CuentaAdministracionDTO datos) {
        log.info("Operación actualizar en Cuenta");
        Cuenta cuenta = buscar(id);

        if (!cuenta.getCorreo().equalsIgnoreCase(datos.getCorreo()) || !cuenta.getRol().equals(datos.getRol())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo y el rol identifican las relaciones existentes");
        }
        cuenta.setNombre(datos.getNombre().trim());

        if (datos.getClave() != null && !datos.getClave().isBlank()) {
            validarClave(datos.getClave());
            cuenta.setClaveHash(encoder.encode(datos.getClave()));
        }

        cuenta = repositorio.save(cuenta);

        return convertir(cuenta);
    }

    public void desactivar(String id, String administrador) {
        log.info("Operación desactivar en Cuenta");
        Cuenta cuenta = buscar(id);

        if (cuenta.getCorreo().equalsIgnoreCase(administrador)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes desactivar tu propia cuenta");
        }
        cuenta.setActiva(false);
        repositorio.save(cuenta);
    }

    private Cuenta buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        return repositorio.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada"));
    }

    private void validarClave(String clave) {
        if (!ValidadorContrasena.esValida(clave)) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La contraseña debe tener entre 6 y 72 caracteres, sin espacios, y no superar 72 bytes.");
        }
    }

    private CuentaRespuestaDTO convertir(Cuenta cuenta) {
        return new CuentaRespuestaDTO(cuenta.getId(), cuenta.getCorreo(), cuenta.getNombre(), cuenta.getRol(), cuenta.isActiva());
    }
}
