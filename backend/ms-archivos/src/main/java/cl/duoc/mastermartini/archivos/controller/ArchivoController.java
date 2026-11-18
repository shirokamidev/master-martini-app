package cl.duoc.mastermartini.archivos.controller;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.archivos.service.ArchivoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import java.util.Map;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@Slf4j
@RestController
@RequestMapping("/api/v1/archivos")
@Tag(name = "Medios", description = "Gestión de imágenes y videos")
public class ArchivoController {

    private final ArchivoService servicio;

    public ArchivoController(ArchivoService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Sube una imagen o video")
    @ApiResponse(responseCode = "201", description = "Archivo almacenado")
    @ApiResponse(responseCode = "400", description = "Archivo vacío")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("isAuthenticated()")
    @ApiResponse(responseCode = "401", description = "Autenticación requerida")
    @ApiResponse(responseCode = "403", description = "Acceso no autorizado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<Map<String, String>> subir(@RequestParam("archivo") MultipartFile archivo) throws IOException {
        log.info("POST recibido en /api/v1/archivos");
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.subir(archivo));
    }

    @GetMapping("/video-ejemplo")
    @Operation(summary = "Reproduce el video de demostración")
    @ApiResponse(responseCode = "200", description = "Video disponible")
    @ApiResponse(responseCode = "206", description = "Contenido parcial del video")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<Resource> videoEjemplo() {
        log.info("GET recibido en /api/v1/archivos/video-ejemplo");
        Resource video = servicio.videoEjemplo();
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("video/mp4"))
                .body(video);
    }

    @Operation(summary = "Obtiene un archivo")
    @ApiResponse(responseCode = "200", description = "Archivo obtenido")
    @ApiResponse(responseCode = "206", description = "Contenido parcial del archivo")
    @ApiResponse(responseCode = "404", description = "Archivo no encontrado")
    @GetMapping("/{id}")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public ResponseEntity<Resource> obtener(@Parameter(description = "Identificador del registro") @PathVariable String id) throws IOException {
        log.info("GET recibido en /api/v1/archivos/{id}");
        return servicio.obtener(id);
    }
}
