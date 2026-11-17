package cl.duoc.mastermartini.contenidos.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.contenidos.dto.ModuloDTO;
import cl.duoc.mastermartini.contenidos.service.ModuloService;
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
@RequestMapping("/api/v1/modulos")
@Tag(name = "Módulos", description = "Gestión de los módulos de los cursos")
public class ModuloController {

    private final ModuloService servicio;

    public ModuloController(ModuloService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar módulos")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<List<ModuloDTO>> listar() {
        log.info("GET recibido en /api/v1/modulos");
        List<ModuloDTO> respuesta = servicio.listar();

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar módulo por ID")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<ModuloDTO> obtener(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("GET recibido en /api/v1/modulos/{id}");
        ModuloDTO respuesta = servicio.obtener(id);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CHEF_INTERNO')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Crear módulo")
    @ApiResponse(responseCode = "201", description = "Registro creado correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "409", description = "Conflicto con los datos existentes")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<ModuloDTO> crear(@Valid @RequestBody ModuloDTO datos) {
        log.info("POST recibido en /api/v1/modulos");
        ModuloDTO respuesta = servicio.crear(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CHEF_INTERNO')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Actualizar módulo")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<ModuloDTO> actualizar(
            @Parameter(description = "Identificador del registro") @PathVariable String id,
            @Valid @RequestBody ModuloDTO datos
    ) {
        log.info("PUT recibido en /api/v1/modulos/{id}");
        ModuloDTO respuesta = servicio.actualizar(id, datos);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_CHEF_INTERNO')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Eliminar módulo")
    @ApiResponse(responseCode = "204", description = "Operación realizada sin contenido")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "409", description = "Registro con dependencias")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("DELETE recibido en /api/v1/modulos/{id}");
        servicio.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
