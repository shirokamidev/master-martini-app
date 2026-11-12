package cl.duoc.mastermartini.accesos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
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
public class CuentaAdministracionDTO {

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo electrónico no es válido")
    @Size(max = 254, message = "El correo electrónico es demasiado largo.")
    @Pattern(
        regexp = "^(?:[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})?$",
        message = "Revisa el formato del correo, por ejemplo chef@correo.cl."
    )
    private String correo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no cumple con la longitud permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String nombre;

    @Size(max = 72, message = "La contraseña debe tener entre 6 y 72 caracteres.")
    @Pattern(
        regexp = "(?U)^(?:\\S{6,72})?$",
        message = "La contraseña debe tener al menos 6 caracteres y no debe contener espacios."
    )
    @ToString.Exclude
    private String clave;

    @NotBlank(message = "El rol es obligatorio")
    @Pattern(regexp = "PERSONA|EMPRESA|ADMIN|CHEF_INTERNO|MARKETING", message = "El rol no tiene un formato válido")
    private String rol;
}
