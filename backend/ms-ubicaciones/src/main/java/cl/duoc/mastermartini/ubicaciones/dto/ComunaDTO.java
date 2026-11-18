package cl.duoc.mastermartini.ubicaciones.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ComunaDTO {

    private String id;

    @NotNull(message = "El identificador de la región es obligatorio")
    private Integer regionId;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String nombre;

    private Integer idLocal;

    @Size(max = 250, message = "La región supera la longitud máxima permitida")
    private String region;
}
