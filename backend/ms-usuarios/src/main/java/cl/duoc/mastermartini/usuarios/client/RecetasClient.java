package cl.duoc.mastermartini.usuarios.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-recetas")
public interface RecetasClient {

    @GetMapping("/api/v1/referencias/recetas/identificador")
    boolean existeReceta(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
