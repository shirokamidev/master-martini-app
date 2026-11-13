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
public class InteresDTO {

    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String nombre;

    private Boolean personalizado;

    private Boolean activo;
}
