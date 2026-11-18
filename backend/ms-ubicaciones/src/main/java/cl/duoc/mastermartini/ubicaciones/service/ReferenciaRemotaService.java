package cl.duoc.mastermartini.ubicaciones.service;

import cl.duoc.mastermartini.ubicaciones.client.UsuarioClient;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReferenciaRemotaService {

    private final UsuarioClient usuarioClient;

    public ReferenciaRemotaService(UsuarioClient usuarioClient) {
        this.usuarioClient = usuarioClient;
    }

    public boolean tieneFavoritoPorContenidoIdPunto(String valor) {
        try {
            return usuarioClient.tieneFavoritoPorContenidoIdPunto(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Favorito");
        }
    }

    public boolean tieneFavoritoPorContenidoIdPuntoventa(String valor) {
        try {
            return usuarioClient.tieneFavoritoPorContenidoIdPuntoventa(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Favorito");
        }
    }

    public boolean existeUsuario(String valor) {
        try {
            return usuarioClient.existeUsuario(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Usuario");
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
