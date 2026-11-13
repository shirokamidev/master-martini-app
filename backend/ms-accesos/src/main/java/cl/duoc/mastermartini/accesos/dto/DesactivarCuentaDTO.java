package cl.duoc.mastermartini.accesos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DesactivarCuentaDTO {

    @NotBlank(message = "Ingresa tu contraseña para desactivar la cuenta.")
    @Size(max = 72, message = "La contraseña no debe superar los 72 caracteres.")
    @ToString.Exclude
    private String clave;
}
