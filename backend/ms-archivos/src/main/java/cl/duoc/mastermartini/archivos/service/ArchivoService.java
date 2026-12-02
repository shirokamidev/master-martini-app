package cl.duoc.mastermartini.archivos.service;

import com.mongodb.client.gridfs.model.GridFSFile;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.data.mongodb.core.query.Criteria.where;
import static org.springframework.data.mongodb.core.query.Query.query;

@Slf4j
@Service
public class ArchivoService {

    private final GridFsTemplate archivos;

    public ArchivoService(GridFsTemplate archivos) {
        this.archivos = archivos;
    }

    public Map<String, String> subir(MultipartFile archivo) throws IOException {
        if (archivo.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Archivo vacío");
        }
        if (archivo.getSize() > 20L * 1024 * 1024) {
            throw new ResponseStatusException(HttpStatus.CONTENT_TOO_LARGE, "El archivo supera el tamaño permitido");
        }
        String tipo = FormatoArchivo.validar(archivo);
        String nombre = UUID.randomUUID() + "." + FormatoArchivo.extension(tipo);
        try (InputStream contenido = archivo.getInputStream()) {
            ObjectId id = archivos.store(contenido, nombre, tipo);
            log.info("Archivo almacenado correctamente");
            return Map.of("id", id.toHexString(), "url", "/api/v1/archivos/" + id.toHexString());
        }
    }

    public Resource videoEjemplo() {
        return new ClassPathResource("multimedia/video_ejemplo.mp4");
    }

    public ResponseEntity<Resource> obtener(String id) throws IOException {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        GridFSFile archivo = archivos.findOne(query(where("_id").is(new ObjectId(id))));
        if (archivo == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Archivo no encontrado");
        }
        GridFsResource recurso = archivos.getResource(archivo);
        String tipo = archivo.getMetadata() == null ? null : archivo.getMetadata().getString("_contentType");
        if (!FormatoArchivo.permitido(tipo)) {
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "El formato del archivo no está permitido");
        }
        if (archivo.getLength() > 20L * 1024 * 1024) {
            throw new ResponseStatusException(HttpStatus.CONTENT_TOO_LARGE, "El archivo supera el tamaño permitido");
        }
        try (InputStream contenido = recurso.getInputStream()) {
            return ResponseEntity.ok()
                    .header("X-Content-Type-Options", "nosniff")
                    .contentType(MediaType.parseMediaType(tipo))
                    .body(new ByteArrayResource(contenido.readAllBytes()));
        }
    }
}
