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
@Document(collection = "modulos")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Modulo {

    @Id
    private String id;

    @NotBlank(message = "El identificador del curso es obligatorio")
    @Size(max = 250, message = "El identificador del curso supera la longitud máxima permitida")
    private String cursoId;

    @NotNull(message = "El orden es obligatorio")
    @Positive(message = "El orden debe ser mayor que cero")
    private Integer orden;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 250, message = "El título supera la longitud máxima permitida")
    private String titulo;

    private Integer idLocal;

    @Size(max = 12000, message = "La descripción supera la longitud máxima permitida")
    private String descripcion;

    @Size(max = 2048, message = "La dirección de la imagen supera la longitud máxima permitida")
    private String imagenUri;

    @Size(max = 2048, message = "La dirección del video supera la longitud máxima permitida")
    private String videoUri;
}
