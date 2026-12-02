package cl.duoc.mastermartini.accesos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CambioClaveDTO {

    @NotBlank(message = "La contraseña actual es obligatoria")
    @Size(min = 6, max = 72, message = "La contraseña debe tener entre 6 y 72 caracteres.")
    @Pattern(
        regexp = "(?U)^\\S{6,72}$",
        message = "La contraseña debe tener al menos 6 caracteres y no debe contener espacios."
    )
    @ToString.Exclude
    private String actual;

    @NotBlank(message = "La nueva contraseña es obligatoria")
    @Size(min = 6, max = 72, message = "La contraseña debe tener entre 6 y 72 caracteres.")
    @Pattern(
        regexp = "(?U)^\\S{6,72}$",
        message = "La contraseña debe tener al menos 6 caracteres y no debe contener espacios."
    )
    @ToString.Exclude
    private String nueva;
}
