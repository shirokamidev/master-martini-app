package cl.duoc.mastermartini.usuarios.dto;

import cl.duoc.mastermartini.usuarios.validation.RutChileno;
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
public class UsuarioDTO {

    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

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

    @Size(max = 80, message = "El campo no debe superar los 80 caracteres.")
    @Pattern(regexp = "[^0-9]*", message = "Los nombres y apellidos no deben contener números.")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String primerNombre;

    @Size(max = 60, message = "El campo no debe superar los 60 caracteres.")
    @Pattern(regexp = "[^0-9]*", message = "Los nombres y apellidos no deben contener números.")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String segundoNombre;

    @Size(max = 60, message = "El campo no debe superar los 60 caracteres.")
    @Pattern(regexp = "[^0-9]*", message = "Los nombres y apellidos no deben contener números.")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String primerApellido;

    @Size(max = 60, message = "El campo no debe superar los 60 caracteres.")
    @Pattern(regexp = "[^0-9]*", message = "Los nombres y apellidos no deben contener números.")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String segundoApellido;

    @Email(message = "El correo no es válido")
    @Size(max = 254, message = "El correo electrónico es demasiado largo.")
    @Pattern(
        regexp = "^(?:[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})?$",
        message = "Revisa el formato del correo, por ejemplo chef@correo.cl."
    )
    private String email;

    @Size(max = 12, message = "El teléfono debe tener 12 caracteres, incluido el prefijo +56.")
    @Pattern(
        regexp = "^(?:\\+56[29][0-9]{8})?$",
        message = "Debe iniciar con +569 (móvil) o +562 (fijo RM) y tener 8 dígitos adicionales."
    )
    private String telefono;

    @Size(max = 100, message = "La comuna supera la longitud máxima permitida")
    private String comuna;

    private Integer comunaId;

    @Size(max = 8, message = "El número de RUT no debe superar 8 dígitos.")
    @Pattern(regexp = "[0-9]{7,8}|^$", message = "Ingresa 7 u 8 números para el RUT.")
    private String rutNumero;

    @Size(max = 1, message = "El dígito verificador debe tener un carácter.")
    @Pattern(regexp = "[0-9Kk]|^$", message = "El dígito verificador del RUT no es válido.")
    private String rutDv;

    @Size(max = 20, message = "El tipo de cuenta supera la longitud máxima permitida")
    @Pattern(regexp = "PERSONA|EMPRESA|ADMIN|CHEF_INTERNO|MARKETING", message = "El tipo de cuenta no es válido")
    private String tipoCuenta;

    @Size(max = 60, message = "El tamaño del negocio supera la longitud máxima permitida")
    private String tamanoNegocio;

    @Size(max = 100, message = "La razón social no debe superar los 100 caracteres.")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String razonSocial;

    @Size(max = 150, message = "El giro comercial supera la longitud máxima permitida")
    private String giroComercial;

    @Size(max = 2048, message = "La dirección de la imagen supera la longitud máxima permitida")
    private String imagenUri;

    @JsonIgnore
    @AssertTrue(message = "El dígito verificador no corresponde al RUT ingresado.")
    public boolean isRutValido() {
        return RutChileno.esValido(rutNumero, rutDv);
    }

    @JsonIgnore
    @AssertTrue(message = "Debes completar el RUT, teléfono y comuna para registrar una persona o empresa.")
    public boolean isDatosRegistroValidos() {
        if (!"PERSONA".equals(tipoCuenta) && !"EMPRESA".equals(tipoCuenta)) {
            return true;
        }

        return rutNumero != null && !rutNumero.isBlank() && rutDv != null && !rutDv.isBlank()
                && telefono != null && !telefono.isBlank() && comuna != null && !comuna.isBlank();
    }

    @JsonIgnore
    @AssertTrue(message = "Ingresa el nombre y primer apellido, o la razón social de tu empresa.")
    public boolean isNombreRegistroValido() {
        if ("PERSONA".equals(tipoCuenta)) {
            return primerNombre != null && !primerNombre.isBlank()
                    && primerApellido != null && !primerApellido.isBlank();
        }

        if ("EMPRESA".equals(tipoCuenta)) {
            return razonSocial != null && !razonSocial.isBlank();
        }

        return true;
    }
}
