package cl.duoc.mastermartini.archivos.exception;

import cl.duoc.mastermartini.archivos.dto.ErrorResponseDTO;
import jakarta.validation.ConstraintViolationException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.context.request.async.AsyncRequestNotUsableException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import org.springframework.web.servlet.NoHandlerFoundException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> manejarErroresDeValidacion(MethodArgumentNotValidException excepcion) {
        log.warn("Solicitud rechazada: ErroresDeValidacion");
        FieldError errorDeValidacion = excepcion.getBindingResult().getFieldError();
        String mensajeDeError = "Los datos ingresados no son válidos";

        if (errorDeValidacion != null && errorDeValidacion.getDefaultMessage() != null) {
            mensajeDeError = errorDeValidacion.getDefaultMessage();
        }

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDTO> manejarErroresDeModelo(ConstraintViolationException excepcion) {
        log.warn("Solicitud rechazada: ErroresDeModelo");
        String mensajeDeError = "Los datos ingresados no son válidos";

        if (!excepcion.getConstraintViolations().isEmpty()) {
            mensajeDeError = excepcion.getConstraintViolations().iterator().next().getMessage();
        }

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDTO> manejarJsonMalFormado(HttpMessageNotReadableException excepcion) {
        log.warn("Solicitud rechazada: JsonMalFormado");
        String mensajeDeError = "El cuerpo de la solicitud no es válido";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponseDTO> manejarMetodoHttpNoSoportado(HttpRequestMethodNotSupportedException excepcion) {
        log.warn("Solicitud rechazada: MetodoHttpNoSoportado");
        String mensajeDeError = "El método HTTP no está permitido";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponseDTO> manejarParametroFaltante(MissingServletRequestParameterException excepcion) {
        log.warn("Solicitud rechazada: ParametroFaltante");
        String mensajeDeError = "Falta un parámetro obligatorio";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> manejarTipoDeDatoIncorrecto(MethodArgumentTypeMismatchException excepcion) {
        log.warn("Solicitud rechazada: TipoDeDatoIncorrecto");
        String mensajeDeError = "El tipo de dato del parámetro no es válido";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErrorResponseDTO> manejarFormatoNoSoportado(HttpMediaTypeNotSupportedException excepcion) {
        log.warn("Solicitud rechazada: FormatoNoSoportado");
        String mensajeDeError = "El formato de la solicitud no está permitido";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler({NoResourceFoundException.class, NoHandlerFoundException.class})
    public ResponseEntity<ErrorResponseDTO> manejarRutaNoEncontrada(Exception excepcion) {
        log.warn("Solicitud rechazada: RutaNoEncontrada");
        String mensajeDeError = "El recurso solicitado no existe";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponseDTO> manejarConflictoDeDatos(DataIntegrityViolationException excepcion) {
        log.warn("Solicitud rechazada: ConflictoDeDatos");
        String mensajeDeError = "La operación entra en conflicto con los datos existentes";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.CONFLICT).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ErrorResponseDTO> manejarRegistroDuplicado(DuplicateKeyException excepcion) {
        log.warn("Solicitud rechazada: RegistroDuplicado");
        String mensajeDeError = "El registro ya existe";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.CONFLICT).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDTO> manejarAccesoDenegado(AccessDeniedException excepcion) {
        log.warn("Solicitud rechazada: AccesoDenegado");
        String mensajeDeError = "No tiene permiso para realizar esta operación";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.FORBIDDEN).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponseDTO> manejarAutenticacion(AuthenticationException excepcion) {
        log.warn("Solicitud rechazada: Autenticacion");
        String mensajeDeError = "Autenticación requerida";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(DataAccessResourceFailureException.class)
    public ResponseEntity<ErrorResponseDTO> manejarBaseDeDatosNoDisponible(DataAccessResourceFailureException excepcion) {
        log.error("Dependencia no disponible: {}", excepcion.getClass().getSimpleName());
        String mensajeDeError = "La base de datos no está disponible";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ErrorResponseDTO> manejarArchivoExcedido(MaxUploadSizeExceededException excepcion) {
        log.warn("Solicitud rechazada: ArchivoExcedido");
        String mensajeDeError = "El archivo supera el tamaño permitido";

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(HttpStatus.CONTENT_TOO_LARGE).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponseDTO> manejarErrorDeNegocio(ResponseStatusException excepcion) {
        log.warn("Solicitud rechazada: HTTP {}", excepcion.getStatusCode().value());
        String mensajeDeError = excepcion.getReason();

        if (mensajeDeError == null || mensajeDeError.isBlank()) {
            mensajeDeError = "No fue posible realizar la operación";
        }

        if (excepcion.getStatusCode().is5xxServerError()) {
            mensajeDeError = "No fue posible completar la operación";
        }

        ErrorResponseDTO respuestaError = new ErrorResponseDTO(mensajeDeError);

        return ResponseEntity.status(excepcion.getStatusCode()).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }

    @ExceptionHandler(AsyncRequestNotUsableException.class)
    public void manejarTransmisionInterrumpida(AsyncRequestNotUsableException excepcion) {
        log.warn("Transmisión de archivo interrumpida; la respuesta ya no está disponible");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> manejarErrorInesperado(Exception excepcion, HttpServletResponse respuesta) {
        log.error("Error inesperado al procesar la solicitud: {}", excepcion.getClass().getSimpleName());
        if (respuesta.isCommitted()) {
            return null;
        }

        ErrorResponseDTO respuestaError = new ErrorResponseDTO("Error interno del servidor");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON).body(respuestaError);
    }
}
