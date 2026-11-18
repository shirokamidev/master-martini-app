package cl.duoc.mastermartini.comunicaciones.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "notificaciones")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Notificacion {

    @Id
    private String id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 250, message = "El título supera la longitud máxima permitida")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 12000, message = "La descripción supera la longitud máxima permitida")
    private String descripcion;

    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @Pattern(regexp = "PERSONAL_CONTACTO", message = "Audiencia no válida")
    private String audiencia;

    @Size(max = 250, message = "El tipo supera la longitud máxima permitida")
    private String tipo;

    private Long fecha;

    private Boolean leida;

    private Boolean entregadaSistema;

    @Size(max = 250, message = "La ruta de destino supera la longitud máxima permitida")
    private String rutaDestino;

    private Boolean ocultaHistorialPublicacion;

    private Integer idLocal;
}
