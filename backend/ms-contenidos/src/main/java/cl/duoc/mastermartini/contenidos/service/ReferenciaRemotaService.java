package cl.duoc.mastermartini.contenidos.service;

import cl.duoc.mastermartini.contenidos.client.AccesoClient;
import cl.duoc.mastermartini.contenidos.client.UsuarioClient;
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

    public boolean tieneFavoritoPorContenidoIdCurso(String valor) {
        try {
            return usuarioClient.tieneFavoritoPorContenidoIdCurso(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Favorito");
        }
    }

    public boolean tieneFavoritoPorContenidoIdVideo(String valor) {
        try {
            return usuarioClient.tieneFavoritoPorContenidoIdVideo(obtenerAutorizacion(), valor);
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
