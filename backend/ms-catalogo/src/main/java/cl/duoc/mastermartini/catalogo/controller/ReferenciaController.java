package cl.duoc.mastermartini.catalogo.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.catalogo.service.ReferenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/referencias")
@Tag(name = "Referencias", description = "Validación de relaciones entre microservicios")
@SecurityRequirement(name = "bearerAuth")
public class ReferenciaController {

    private final ReferenciaService servicio;

    public ReferenciaController(ReferenciaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/productos/identificador")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Producto")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> existeProducto(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/productos/identificador");
        boolean respuesta = servicio.existeProducto(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/productos-empresas/empresa-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con ProductoEmpresa")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneProductoEmpresaPorEmpresaId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/productos-empresas/empresa-id");
        boolean respuesta = servicio.tieneProductoEmpresaPorEmpresaId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/valoraciones-productos/usuario-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con ValoracionProducto")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneValoracionProductoPorUsuarioId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/valoraciones-productos/usuario-id");
        boolean respuesta = servicio.tieneValoracionProductoPorUsuarioId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }
}
