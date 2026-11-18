package cl.duoc.mastermartini.comunicaciones.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.NotificacionDTO;
import cl.duoc.mastermartini.comunicaciones.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/notificaciones")
@Tag(name = "Notificaciones", description = "Gestión de las notificaciones de la aplicación")
public class NotificacionController {

    private final NotificacionService servicio;

    public NotificacionController(NotificacionService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Listar notificaciones")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<List<NotificacionDTO>> listar() {
        log.info("GET recibido en /api/v1/notificaciones");
        List<NotificacionDTO> respuesta = servicio.listar();

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Buscar notificación por ID")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<NotificacionDTO> obtener(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("GET recibido en /api/v1/notificaciones/{id}");
        NotificacionDTO respuesta = servicio.obtener(id);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Crear notificación")
    @ApiResponse(responseCode = "201", description = "Registro creado correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "409", description = "Conflicto con los datos existentes")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<NotificacionDTO> crear(@Valid @RequestBody NotificacionDTO datos) {
        log.info("POST recibido en /api/v1/notificaciones");
        NotificacionDTO respuesta = servicio.crear(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MARKETING')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Actualizar notificación")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<NotificacionDTO> actualizar(
            @Parameter(description = "Identificador del registro") @PathVariable String id,
            @Valid @RequestBody NotificacionDTO datos
    ) {
        log.info("PUT recibido en /api/v1/notificaciones/{id}");
        NotificacionDTO respuesta = servicio.actualizar(id, datos);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MARKETING')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Eliminar notificación")
    @ApiResponse(responseCode = "204", description = "Operación realizada sin contenido")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "409", description = "Registro con dependencias")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("DELETE recibido en /api/v1/notificaciones/{id}");
        servicio.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
