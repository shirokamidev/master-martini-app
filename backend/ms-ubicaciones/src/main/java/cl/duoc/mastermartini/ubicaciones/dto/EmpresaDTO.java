package cl.duoc.mastermartini.ubicaciones.dto;

import cl.duoc.mastermartini.ubicaciones.validation.RutChileno;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmpresaDTO {

    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String nombre;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo no es válido")
    @Size(max = 254, message = "El correo electrónico es demasiado largo.")
    @Pattern(
        regexp = "^(?:[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})?$",
        message = "Revisa el formato del correo, por ejemplo chef@correo.cl."
    )
    private String correo;

    @Size(max = 250, message = "La razón social supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String razonSocial;

    @Size(max = 8, message = "El número de RUT no debe superar 8 dígitos.")
    @Pattern(regexp = "[0-9]{7,8}|^$", message = "Ingresa 7 u 8 números para el RUT.")
    private String rutNumero;

    @Size(max = 1, message = "El dígito verificador debe tener un carácter.")
    @Pattern(regexp = "[0-9Kk]|^$", message = "El dígito verificador del RUT no es válido.")
    private String rutDv;

    @Size(max = 250, message = "El giro comercial supera la longitud máxima permitida")
    private String giroComercial;

    @Size(max = 12, message = "El teléfono debe tener 12 caracteres, incluido el prefijo +56.")
    @Pattern(
        regexp = "^(?:\\+56[29][0-9]{8})?$",
        message = "Debe iniciar con +569 (móvil) o +562 (fijo RM) y tener 8 dígitos adicionales."
    )
    private String telefono;

    @JsonIgnore
    @AssertTrue(message = "El dígito verificador no corresponde al RUT ingresado.")
    public boolean isRutValido() {
        return RutChileno.esValido(rutNumero, rutDv);
    }
}
