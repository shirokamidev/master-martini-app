package cl.duoc.mastermartini.ubicaciones.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-usuarios")
public interface UsuarioClient {

    @GetMapping("/api/v1/referencias/favoritos/contenido-id/punto")
    boolean tieneFavoritoPorContenidoIdPunto(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );

    @GetMapping("/api/v1/referencias/favoritos/contenido-id/punto-venta")
    boolean tieneFavoritoPorContenidoIdPuntoventa(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );

    @GetMapping("/api/v1/referencias/perfiles/identificador")
    boolean existeUsuario(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
