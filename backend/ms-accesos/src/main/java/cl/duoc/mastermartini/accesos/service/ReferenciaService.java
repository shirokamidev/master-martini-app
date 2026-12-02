package cl.duoc.mastermartini.accesos.service;

import cl.duoc.mastermartini.accesos.repository.CuentaRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReferenciaService {

    private final CuentaRepository cuentaRepository;

    public ReferenciaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public String nombreAdministrador(String correo) {
        return cuentaRepository.findByCorreoIgnoreCase(correo)
                .filter(cuenta -> cuenta.isActiva() && "ADMIN".equals(cuenta.getRol()))
                .map(cuenta -> cuenta.getNombre())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.FORBIDDEN, "No existe un administrador activo para esta sesión"));
    }

    public boolean existeCuenta(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && cuentaRepository.existsById(valor)) {
            return true;
        }

        if (cuentaRepository.existsByCorreoIgnoreCase(valor)) {
            return true;
        }

        return false;
    }
}
