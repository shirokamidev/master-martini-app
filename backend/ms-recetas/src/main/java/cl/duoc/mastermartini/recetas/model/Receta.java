package cl.duoc.mastermartini.recetas.model;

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
@Document(collection = "recetas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Receta {

    @Id
    private String id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 250, message = "El título supera la longitud máxima permitida")
    private String titulo;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 250, message = "La categoría supera la longitud máxima permitida")
    private String categoria;

    @NotBlank(message = "Los ingredientes son obligatorios")
    @Size(max = 12000, message = "Los ingredientes superan la longitud máxima permitida")
    private String ingredientes;

    @NotBlank(message = "El procedimiento es obligatorio")
    @Size(max = 12000, message = "El procedimiento supera la longitud máxima permitida")
    private String pasoAPaso;

    @Positive(message = "El valor debe ser mayor que cero")
    private Integer duracionMinutos;

    @Size(max = 250, message = "La dificultad supera la longitud máxima permitida")
    private String dificultad;

    @Size(max = 250, message = "El producto destacado supera la longitud máxima permitida")
    private String productoEstrella;

    @Size(max = 12000, message = "La descripción supera la longitud máxima permitida")
    private String descripcion;

    private Integer idLocal;

    @Size(max = 250, message = "El identificador de la categoría supera la longitud máxima permitida")
    private String categoriaId;

    @Positive(message = "El valor debe ser mayor que cero")
    private Integer rendimientoPorciones;

    @Size(max = 250, message = "El identificador del autor supera la longitud máxima permitida")
    private String autorUsuarioId;

    @Size(max = 2048, message = "La dirección de la imagen supera la longitud máxima permitida")
    private String imagenUri;

    @Size(max = 2048, message = "La dirección del video supera la longitud máxima permitida")
    private String videoUri;

    private Long fechaPublicacion;
}
