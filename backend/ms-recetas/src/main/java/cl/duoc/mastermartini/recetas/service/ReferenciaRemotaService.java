package cl.duoc.mastermartini.recetas.service;

import cl.duoc.mastermartini.recetas.client.AccesoClient;
import cl.duoc.mastermartini.recetas.client.UsuarioClient;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReferenciaRemotaService {

    private final AccesoClient accesoClient;
    private final UsuarioClient usuarioClient;

    public ReferenciaRemotaService(
            AccesoClient accesoClient,
            UsuarioClient usuarioClient
    ) {
        this.accesoClient = accesoClient;
        this.usuarioClient = usuarioClient;
    }

    public boolean existeCuenta(String valor) {
        try {
            return accesoClient.existeCuenta(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Cuenta");
        }
    }

    public boolean tieneFavoritoPorContenidoIdReceta(String valor) {
        try {
            return usuarioClient.tieneFavoritoPorContenidoIdReceta(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Favorito");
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
