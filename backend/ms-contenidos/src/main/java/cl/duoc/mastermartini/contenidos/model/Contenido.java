package cl.duoc.mastermartini.contenidos.model;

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
@Document(collection = "contenidos")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Contenido {

    @Id
    private String id;

    @NotBlank(message = "El tipo es obligatorio")
    @Size(max = 250, message = "El tipo supera la longitud máxima permitida")
    private String tipo;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 250, message = "El título supera la longitud máxima permitida")
    private String titulo;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 250, message = "La categoría supera la longitud máxima permitida")
    private String categoria;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 12000, message = "La descripción supera la longitud máxima permitida")
    private String descripcion;

    private Integer idLocal;

    @Positive(message = "El valor debe ser mayor que cero")
    private Integer duracionMinutos;

    @Size(max = 250, message = "La dificultad supera la longitud máxima permitida")
    private String dificultad;

    @Size(max = 2048, message = "La dirección de la imagen supera la longitud máxima permitida")
    private String imagenUri;

    @Size(max = 2048, message = "La dirección del video supera la longitud máxima permitida")
    private String videoUri;

    @Size(max = 250, message = "El identificador de la categoría supera la longitud máxima permitida")
    private String categoriaId;

    private Boolean publicado;

    @Size(max = 250, message = "El identificador del autor supera la longitud máxima permitida")
    private String autorUsuarioId;

    @Size(max = 12000, message = "El contenido detallado supera la longitud máxima permitida")
    private String contenidoDetallado;
}
