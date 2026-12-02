package cl.duoc.mastermartini.usuarios.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-ubicaciones")
public interface UbicacionesClient {

    @GetMapping("/api/v1/referencias/puntos-venta/empresa-id")
    boolean tienePuntoVentaPorEmpresaId(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );

    @GetMapping("/api/v1/referencias/puntos-venta/identificador")
    boolean existePuntoVenta(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
