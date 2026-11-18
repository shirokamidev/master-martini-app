package cl.duoc.mastermartini.comunicaciones.service;

import cl.duoc.mastermartini.comunicaciones.client.AccesoClient;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReferenciaRemotaService {

    private final AccesoClient accesoClient;

    public ReferenciaRemotaService(AccesoClient accesoClient) {
        this.accesoClient = accesoClient;
    }

    public boolean existeCuenta(String valor) {
        try {
            return accesoClient.existeCuenta(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Cuenta");
        }
    }

    public String nombreAdministrador() {
        try {
            String nombre = accesoClient.nombreAdministrador(obtenerAutorizacion());
            if (nombre == null || nombre.isBlank()) {
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                        "No fue posible identificar al administrador de la consulta");
            }
            return nombre;
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible identificar al administrador de la consulta");
        }
    }

    private String obtenerAutorizacion() {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();

        if (autenticacion == null || !(autenticacion.getCredentials() instanceof String autorizacion)
                || !autorizacion.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Se requiere autenticación");
        }

        return autorizacion;
    }
}
