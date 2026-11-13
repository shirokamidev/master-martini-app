package cl.duoc.mastermartini.accesos.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.accesos.dto.CuentaAdministracionDTO;
import cl.duoc.mastermartini.accesos.dto.CuentaRespuestaDTO;
import cl.duoc.mastermartini.accesos.service.CuentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/cuentas")
@Tag(name = "Cuentas", description = "Administración de cuentas, roles y estados de acceso")
@SecurityRequirement(name = "bearerAuth")
public class CuentaController {

    private final CuentaService servicio;

    public CuentaController(CuentaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Lista las cuentas sin credenciales")
    @ApiResponse(responseCode = "200", description = "Cuentas obtenidas")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<List<CuentaRespuestaDTO>> listar() {
        log.info("GET recibido en /api/v1/cuentas");
        List<CuentaRespuestaDTO> respuesta = servicio.listar();

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Obtiene una cuenta")
    @ApiResponse(responseCode = "200", description = "Cuenta obtenida")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Cuenta inexistente")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<CuentaRespuestaDTO> obtener(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("GET recibido en /api/v1/cuentas/{id}");
        CuentaRespuestaDTO respuesta = servicio.obtener(id);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Crea una cuenta administrativa o comercial")
    @ApiResponse(responseCode = "201", description = "Cuenta creada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "409", description = "Correo registrado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<CuentaRespuestaDTO> crear(@Valid @RequestBody CuentaAdministracionDTO datos) {
        log.info("POST recibido en /api/v1/cuentas");
        CuentaRespuestaDTO respuesta = servicio.crear(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Actualiza el nombre o la contraseña de una cuenta")
    @ApiResponse(responseCode = "200", description = "Cuenta actualizada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "409", description = "Identidad o rol no modificable")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<CuentaRespuestaDTO> actualizar(
            @Parameter(description = "Identificador del registro") @PathVariable String id,
            @Valid @RequestBody CuentaAdministracionDTO datos
    ) {
        log.info("PUT recibido en /api/v1/cuentas/{id}");
        CuentaRespuestaDTO respuesta = servicio.actualizar(id, datos);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Desactiva una cuenta conservando sus relaciones históricas")
    @ApiResponse(responseCode = "204", description = "Cuenta desactivada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acción no permitida")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> desactivar(
            @Parameter(description = "Identificador del registro") @PathVariable String id,
            Principal principal
    ) {
        log.info("DELETE recibido en /api/v1/cuentas/{id}");
        servicio.desactivar(id, principal.getName());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
