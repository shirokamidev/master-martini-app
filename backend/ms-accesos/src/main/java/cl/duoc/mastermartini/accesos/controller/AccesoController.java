package cl.duoc.mastermartini.accesos.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.accesos.dto.CambioClaveDTO;
import cl.duoc.mastermartini.accesos.dto.DesactivarCuentaDTO;
import cl.duoc.mastermartini.accesos.dto.LoginDTO;
import cl.duoc.mastermartini.accesos.dto.RegistroDTO;
import cl.duoc.mastermartini.accesos.dto.SesionDTO;
import cl.duoc.mastermartini.accesos.service.AccesoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/accesos")
@Tag(name = "Acceso", description = "Autenticación, registro y cambio de contraseña")
public class AccesoController {

    private final AccesoService servicio;

    public AccesoController(AccesoService servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/login")
    @Operation(summary = "Inicia sesión y genera un JWT")
    @ApiResponse(responseCode = "200", description = "Sesión iniciada")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Credenciales incorrectas")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<SesionDTO> ingresar(@Valid @RequestBody LoginDTO datos) {
        log.info("POST recibido en /api/v1/accesos/login");
        SesionDTO respuesta = servicio.ingresar(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @PostMapping("/registro")
    @Operation(summary = "Registra una cuenta de persona o empresa")
    @ApiResponse(responseCode = "201", description = "Cuenta creada")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "409", description = "Correo registrado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<SesionDTO> registrar(@Valid @RequestBody RegistroDTO datos) {
        log.info("POST recibido en /api/v1/accesos/registro");
        SesionDTO respuesta = servicio.registrar(datos);

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    @PutMapping("/clave")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Cambia la contraseña de la cuenta autenticada")
    @ApiResponse(responseCode = "204", description = "Contraseña actualizada")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Credenciales incorrectas o sesión requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> cambiarClave(
            Principal principal,
            @Valid @RequestBody CambioClaveDTO datos
    ) {
        log.info("PUT recibido en /api/v1/accesos/clave");
        servicio.cambiarClave(principal.getName(), datos);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/desactivacion")
    @PreAuthorize("isAuthenticated()")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Desactiva la cuenta autenticada después de verificar su contraseña")
    @ApiResponse(responseCode = "204", description = "Cuenta desactivada")
    @ApiResponse(responseCode = "400", description = "Solicitud mal formada")
    @ApiResponse(responseCode = "401", description = "Credenciales incorrectas o sesión requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "404", description = "Cuenta no encontrada")
    @ApiResponse(responseCode = "422", description = "Datos inválidos")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @ApiResponse(responseCode = "503", description = "Servicio requerido no disponible")
    public ResponseEntity<Void> desactivarCuenta(
            Principal principal,
            @Valid @RequestBody DesactivarCuentaDTO datos
    ) {
        log.info("POST recibido en /api/v1/accesos/desactivacion");
        servicio.desactivarCuenta(principal.getName(), datos.getClave());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
