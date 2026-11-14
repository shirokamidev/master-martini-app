package cl.duoc.mastermartini.usuarios.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ms-catalogo")
public interface CatalogoClient {

    @GetMapping("/api/v1/referencias/productos/identificador")
    boolean existeProducto(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );

    @GetMapping("/api/v1/referencias/productos-empresas/empresa-id")
    boolean tieneProductoEmpresaPorEmpresaId(
            @RequestHeader("Authorization") String autorizacion,
            @RequestParam("valor") String valor
    );
}
