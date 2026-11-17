package cl.duoc.mastermartini.contenidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-usuarios")
public interface UsuarioClient {

    @GetMapping("/api/v1/referencias/favoritos/contenido-id/curso")
    boolean tieneFavoritoPorContenidoIdCurso(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );

    @GetMapping("/api/v1/referencias/favoritos/contenido-id/video")
    boolean tieneFavoritoPorContenidoIdVideo(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
