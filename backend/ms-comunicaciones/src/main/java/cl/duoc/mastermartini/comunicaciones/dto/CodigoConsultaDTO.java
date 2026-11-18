package cl.duoc.mastermartini.comunicaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CodigoConsultaDTO {

    @NotBlank(message = "Ingresa el código de consulta")
    @Pattern(regexp = "[A-Fa-f0-9]{24}", message = "El código debe tener 24 caracteres hexadecimales")
    private String codigo;
}
