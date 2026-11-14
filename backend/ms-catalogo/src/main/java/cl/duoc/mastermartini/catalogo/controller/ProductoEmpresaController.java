package cl.duoc.mastermartini.catalogo.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.catalogo.dto.ProductoEmpresaDTO;
import cl.duoc.mastermartini.catalogo.service.ProductoEmpresaService;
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
@RequestMapping("/api/v1/productos-empresas")
@Tag(name = "Productos de empresas", description = "Gestión de productos, precios y ofertas de empresas")
public class ProductoEmpresaController {

    private final ProductoEmpresaService servicio;

    public ProductoEmpresaController(ProductoEmpresaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar productos de empresas")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<List<ProductoEmpresaDTO>> listar() {
        log.info("GET recibido en /api/v1/productos-empresas");
        List<ProductoEmpresaDTO> respuesta = servicio.listar();

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto de empresa por ID")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<ProductoEmpresaDTO> obtener(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("GET recibido en /api/v1/productos-empresas/{id}");
        ProductoEmpresaDTO respuesta = servicio.obtener(id);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MARKETING')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Crear producto de empresa")
    @ApiResponse(responseCode = "201", description = "Registro creado correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "409", description = "Conflicto con los datos existentes")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<ProductoEmpresaDTO> crear(@Valid @RequestBody ProductoEmpresaDTO datos) {
        log.info("POST recibido en /api/v1/productos-empresas");
        ProductoEmpresaDTO respuesta = servicio.crear(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MARKETING')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Actualizar producto de empresa")
    @ApiResponse(responseCode = "200", description = "Operación realizada correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<ProductoEmpresaDTO> actualizar(
            @Parameter(description = "Identificador del registro") @PathVariable String id,
            @Valid @RequestBody ProductoEmpresaDTO datos
    ) {
        log.info("PUT recibido en /api/v1/productos-empresas/{id}");
        ProductoEmpresaDTO respuesta = servicio.actualizar(id, datos);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MARKETING')")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Eliminar producto de empresa")
    @ApiResponse(responseCode = "204", description = "Operación realizada sin contenido")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    @ApiResponse(responseCode = "409", description = "Registro con dependencias")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Identificador del registro") @PathVariable String id) {
        log.info("DELETE recibido en /api/v1/productos-empresas/{id}");
        servicio.eliminar(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
