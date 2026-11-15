package cl.duoc.mastermartini.recetas.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoriaRecetaDTO {

    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String nombre;

    @Size(max = 250, message = "El identificador del creador supera la longitud máxima permitida")
    private String creadaPorUsuarioId;
}
