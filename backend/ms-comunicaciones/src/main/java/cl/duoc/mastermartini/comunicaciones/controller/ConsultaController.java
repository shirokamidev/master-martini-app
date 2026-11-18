package cl.duoc.mastermartini.comunicaciones.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.ConsultaDTO;
import cl.duoc.mastermartini.comunicaciones.service.ConsultaService;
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
@RequestMapping("/api/v1/consultas")
@Tag(name = "Consultas", description = "Gestión de las consultas de contacto y su historial")
public class ConsultaController {

    private final ConsultaService servicio;

    public ConsultaController(ConsultaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Listar consultas")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<List<ConsultaDTO>> listar() {
        log.info("GET recibido en /api/v1/consultas");
        List<ConsultaDTO> respuesta = servicio.listar();

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Buscar consulta por ID")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<ConsultaDTO> obtener(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("GET recibido en /api/v1/consultas/{id}");
        ConsultaDTO respuesta = servicio.obtener(id);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Crear consulta")
    @ApiResponse(responseCode = "201", description = "Registro creado correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "409", description = "Conflicto con los datos existentes")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<ConsultaDTO> crear(@Valid @RequestBody ConsultaDTO datos) {
        log.info("POST recibido en /api/v1/consultas");
        ConsultaDTO respuesta = servicio.crear(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @PostMapping("/seguimiento")
    @Operation(summary = "Consultar una solicitud de invitado por su código privado")
    @ApiResponse(responseCode = "200", description = "Consulta encontrada")
    @ApiResponse(responseCode = "404", description = "Código no encontrado")
    public ResponseEntity<cl.duoc.mastermartini.comunicaciones.dto.SeguimientoConsultaDTO> consultarCodigo(
            @Valid @RequestBody cl.duoc.mastermartini.comunicaciones.dto.CodigoConsultaDTO datos) {
        log.info("POST recibido en /api/v1/consultas/seguimiento");
        return new ResponseEntity<>(servicio.consultarCodigo(datos.getCodigo()), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Actualizar consulta")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<ConsultaDTO> actualizar(
            @Parameter(description = "Identificador del registro") @PathVariable String id,
            @Valid @RequestBody ConsultaDTO datos
    ) {
        log.info("PUT recibido en /api/v1/consultas/{id}");
        ConsultaDTO respuesta = servicio.actualizar(id, datos);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Eliminar consulta")
    @ApiResponse(responseCode = "204", description = "Operación realizada sin contenido")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "409", description = "Registro con dependencias")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("DELETE recibido en /api/v1/consultas/{id}");
        servicio.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
