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
@Document(collection = "valoraciones_contenidos")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ValoracionContenido {

    @Id
    private String id;

    @NotBlank(message = "El identificador del contenido es obligatorio")
    @Size(max = 250, message = "El identificador del contenido supera la longitud máxima permitida")
    private String contenidoId;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @NotNull(message = "La puntuación es obligatoria")
    @Min(value = -1, message = "La puntuación mínima es -1")
    @Max(value = 5, message = "La puntuación máxima es 5")
    private Integer puntuacion;

    @Size(max = 250, message = "El tipo supera la longitud máxima permitida")
    private String tipo;
}
