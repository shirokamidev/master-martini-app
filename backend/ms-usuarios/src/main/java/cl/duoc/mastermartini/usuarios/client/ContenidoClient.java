package cl.duoc.mastermartini.usuarios.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-contenidos")
public interface ContenidoClient {

    @GetMapping("/api/v1/referencias/contenidos/identificador/curso")
    boolean existeContenidoCurso(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );

    @GetMapping("/api/v1/referencias/contenidos/identificador/video")
    boolean existeContenidoVideo(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
