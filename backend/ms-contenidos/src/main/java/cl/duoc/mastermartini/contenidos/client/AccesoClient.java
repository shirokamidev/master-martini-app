package cl.duoc.mastermartini.contenidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-accesos")
public interface AccesoClient {

    @GetMapping("/api/v1/referencias/cuentas/identificador")
    boolean existeCuenta(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
