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
@Document(collection = "mensajes")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Mensaje {

    @Id
    private String id;

    @NotBlank(message = "El identificador de la consulta es obligatorio")
    @Size(max = 250, message = "El identificador de la consulta supera la longitud máxima permitida")
    private String consultaId;

    @NotBlank(message = "El texto es obligatorio")
    @Size(max = 600, message = "El texto supera la longitud máxima permitida")
    private String texto;

    @Size(max = 250, message = "El identificador del autor supera la longitud máxima permitida")
    private String autorUsuarioId;

    private Long fecha;

    @Size(max = 250, message = "El nombre del autor supera la longitud máxima permitida")
    private String nombreAutor;
}
