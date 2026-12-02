package cl.duoc.mastermartini.recetas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-usuarios")
public interface UsuarioClient {

    @GetMapping("/api/v1/referencias/favoritos/contenido-id/receta")
    boolean tieneFavoritoPorContenidoIdReceta(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
