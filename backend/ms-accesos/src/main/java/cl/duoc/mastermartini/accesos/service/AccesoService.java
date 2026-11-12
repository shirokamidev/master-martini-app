package cl.duoc.mastermartini.accesos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.accesos.dto.CambioClaveDTO;
import cl.duoc.mastermartini.accesos.dto.LoginDTO;
import cl.duoc.mastermartini.accesos.dto.RegistroDTO;
import cl.duoc.mastermartini.accesos.dto.SesionDTO;
import cl.duoc.mastermartini.accesos.model.Cuenta;
import cl.duoc.mastermartini.accesos.repository.CuentaRepository;
import cl.duoc.mastermartini.accesos.security.JwtUtil;
import cl.duoc.mastermartini.accesos.validation.ValidadorContrasena;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class AccesoService {

    private final CuentaRepository repositorio;
    private final AuthenticationManager autenticacion;
    private final PasswordEncoder codificador;
    private final JwtUtil jwtUtil;

    public AccesoService(
            CuentaRepository repositorio,
            AuthenticationManager autenticacion,
            PasswordEncoder codificador,
            JwtUtil jwtUtil
    ) {
        this.repositorio = repositorio;
        this.autenticacion = autenticacion;
        this.codificador = codificador;
        this.jwtUtil = jwtUtil;
    }

    public SesionDTO ingresar(LoginDTO datos) {
        log.info("Operación ingresar en Acceso");
        String correo = datos.getCorreo().trim().toLowerCase(Locale.ROOT);
        try {
            autenticacion.authenticate(new UsernamePasswordAuthenticationToken(correo, datos.getClave()));
        } catch (AuthenticationServiceException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "El servicio de autenticación no está disponible");
        } catch (org.springframework.security.authentication.DisabledException error) {
            Cuenta desactivada = repositorio.findByCorreoIgnoreCase(correo).orElse(null);
            if (desactivada != null && codificador.matches(datos.getClave(), desactivada.getClaveHash())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Tu cuenta está desactivada. Contacta con administración");
            }
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        } catch (AuthenticationException error) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }
        Cuenta cuenta = repositorio.findByCorreoIgnoreCase(correo).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));
        if (!cuenta.isActiva()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Tu cuenta está desactivada. Contacta con administración");
        }
        log.info("Inicio de sesión exitoso. Rol: {}", cuenta.getRol());
        return crearSesion(cuenta);
    }

    public SesionDTO registrar(RegistroDTO datos) {
        log.info("Operación registrar en Acceso");
        String correo = datos.getCorreo().trim().toLowerCase(Locale.ROOT);
        if (repositorio.findByCorreoIgnoreCase(correo).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }
        if (!ValidadorContrasena.esValida(datos.getClave())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La contraseña debe tener entre 6 y 72 caracteres, sin espacios, y no superar 72 bytes.");
        }
        String rol = datos.getRol();
        if (rol == null) {
            rol = "PERSONA";
        }
        if (!rol.equals("PERSONA") && !rol.equals("EMPRESA")) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "El tipo de cuenta no es válido");
        }
        Cuenta cuenta = new Cuenta(correo, datos.getNombre().trim(), codificador.encode(datos.getClave()), rol);
        Cuenta cuentaGuardada = repositorio.save(cuenta);

        return crearSesion(cuentaGuardada);
    }

    public void cambiarClave(String correo, CambioClaveDTO datos) {
        log.info("Operación cambiarClave en Acceso");
        try {
            autenticacion.authenticate(new UsernamePasswordAuthenticationToken(correo, datos.getActual()));
        } catch (AuthenticationServiceException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "El servicio de autenticación no está disponible");
        } catch (AuthenticationException error) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }
        if (!ValidadorContrasena.esValida(datos.getNueva()) || datos.getNueva().equals(datos.getActual())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La nueva contraseña no es válida");
        }
        Cuenta cuenta = repositorio.findByCorreoIgnoreCase(correo).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada"));
        cuenta.setClaveHash(codificador.encode(datos.getNueva()));
        repositorio.save(cuenta);
    }

    public void desactivarCuenta(String correo, String clave) {
        log.info("Operación desactivarCuenta en Acceso");
        try {
            autenticacion.authenticate(new UsernamePasswordAuthenticationToken(correo, clave));
        } catch (AuthenticationServiceException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "El servicio de autenticación no está disponible");
        } catch (AuthenticationException error) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }

        Cuenta cuenta = repositorio.findByCorreoIgnoreCase(correo).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuenta no encontrada"));

        if (!cuenta.isActiva()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "La cuenta está desactivada");
        }

        cuenta.setActiva(false);
        repositorio.save(cuenta);
    }

    private SesionDTO crearSesion(Cuenta cuenta) {
        String token = jwtUtil.generarToken(cuenta.getCorreo(), cuenta.getRol(), cuenta.getId());
        return new SesionDTO(token, cuenta.getId(), cuenta.getNombre(), cuenta.getCorreo(), cuenta.getRol());
    }
}
