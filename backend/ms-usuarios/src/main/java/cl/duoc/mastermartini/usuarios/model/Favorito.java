package cl.duoc.mastermartini.usuarios.model;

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
@Document(collection = "favoritos")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Favorito {

    @Id
    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @NotBlank(message = "El tipo es obligatorio")
    @Size(max = 250, message = "El tipo supera la longitud máxima permitida")
    private String tipo;

    @NotBlank(message = "El identificador del contenido es obligatorio")
    @Size(max = 250, message = "El identificador del contenido supera la longitud máxima permitida")
    private String contenidoId;
}
