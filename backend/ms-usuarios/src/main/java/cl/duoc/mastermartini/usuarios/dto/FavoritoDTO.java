package cl.duoc.mastermartini.usuarios.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FavoritoDTO {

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
