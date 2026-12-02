package cl.duoc.mastermartini.usuarios.service;

import cl.duoc.mastermartini.usuarios.client.AccesoClient;
import cl.duoc.mastermartini.usuarios.client.CatalogoClient;
import cl.duoc.mastermartini.usuarios.client.ContenidoClient;
import cl.duoc.mastermartini.usuarios.client.UbicacionesClient;
import cl.duoc.mastermartini.usuarios.client.RecetasClient;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReferenciaRemotaService {

    private final AccesoClient accesoClient;
    private final CatalogoClient catalogoClient;
    private final ContenidoClient contenidoClient;
    private final UbicacionesClient localesClient;
    private final RecetasClient recetasClient;

    public ReferenciaRemotaService(
            AccesoClient accesoClient,
            CatalogoClient catalogoClient,
            ContenidoClient contenidoClient,
            UbicacionesClient localesClient,
            RecetasClient recetasClient
    ) {
        this.accesoClient = accesoClient;
        this.catalogoClient = catalogoClient;
        this.contenidoClient = contenidoClient;
        this.localesClient = localesClient;
        this.recetasClient = recetasClient;
    }

    public boolean existeCuenta(String valor) {
        try {
            return accesoClient.existeCuenta(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Cuenta");
        }
    }

    public boolean existeProducto(String valor) {
        try {
            return catalogoClient.existeProducto(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Producto");
        }
    }

    public boolean tieneProductoEmpresaPorEmpresaId(String valor) {
        try {
            return catalogoClient.tieneProductoEmpresaPorEmpresaId(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con ProductoEmpresa");
        }
    }

    public boolean existeContenidoCurso(String valor) {
        try {
            return contenidoClient.existeContenidoCurso(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Contenido");
        }
    }

    public boolean existeContenidoVideo(String valor) {
        try {
            return contenidoClient.existeContenidoVideo(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Contenido");
        }
    }

    public boolean tienePuntoVentaPorEmpresaId(String valor) {
        try {
            return localesClient.tienePuntoVentaPorEmpresaId(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con PuntoVenta");
        }
    }

    public boolean existePuntoVenta(String valor) {
        try {
            return localesClient.existePuntoVenta(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con PuntoVenta");
        }
    }

    public boolean existeReceta(String valor) {
        try {
            return recetasClient.existeReceta(obtenerAutorizacion(), valor);
        } catch (FeignException error) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "No fue posible comprobar la relación con Receta");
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
