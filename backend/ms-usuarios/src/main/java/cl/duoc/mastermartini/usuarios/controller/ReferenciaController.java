package cl.duoc.mastermartini.usuarios.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.usuarios.service.ReferenciaService;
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

    @GetMapping("/favoritos/contenido-id/curso")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorContenidoIdCurso(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/contenido-id/curso");
        boolean respuesta = servicio.tieneFavoritoPorContenidoIdCurso(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/favoritos/contenido-id/producto")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorContenidoIdProducto(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/contenido-id/producto");
        boolean respuesta = servicio.tieneFavoritoPorContenidoIdProducto(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/favoritos/contenido-id/punto")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorContenidoIdPunto(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/contenido-id/punto");
        boolean respuesta = servicio.tieneFavoritoPorContenidoIdPunto(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/favoritos/contenido-id/punto-venta")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorContenidoIdPuntoventa(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/contenido-id/punto-venta");
        boolean respuesta = servicio.tieneFavoritoPorContenidoIdPuntoventa(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/favoritos/contenido-id/receta")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorContenidoIdReceta(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/contenido-id/receta");
        boolean respuesta = servicio.tieneFavoritoPorContenidoIdReceta(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/favoritos/contenido-id/video")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorContenidoIdVideo(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/contenido-id/video");
        boolean respuesta = servicio.tieneFavoritoPorContenidoIdVideo(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/favoritos/usuario-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Favorito")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneFavoritoPorUsuarioId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/favoritos/usuario-id");
        boolean respuesta = servicio.tieneFavoritoPorUsuarioId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/intereses/usuario-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Interes")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneInteresPorUsuarioId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/intereses/usuario-id");
        boolean respuesta = servicio.tieneInteresPorUsuarioId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/perfiles/usuario-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Usuario")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneUsuarioPorUsuarioId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/perfiles/usuario-id");
        boolean respuesta = servicio.tieneUsuarioPorUsuarioId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/perfiles/identificador")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Usuario")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> existeUsuario(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/perfiles/identificador");
        boolean respuesta = servicio.existeUsuario(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/preferencias/usuario-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Preferencia")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tienePreferenciaPorUsuarioId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/preferencias/usuario-id");
        boolean respuesta = servicio.tienePreferenciaPorUsuarioId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/suscripciones/usuario-id")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Comprueba la relación con Suscripcion")
    @ApiResponse(responseCode = "200", description = "Comprobación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    public ResponseEntity<Boolean> tieneSuscripcionPorUsuarioId(@RequestParam("valor") String valor) {
        log.info("GET recibido en /api/v1/referencias/suscripciones/usuario-id");
        boolean respuesta = servicio.tieneSuscripcionPorUsuarioId(valor);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }
}
