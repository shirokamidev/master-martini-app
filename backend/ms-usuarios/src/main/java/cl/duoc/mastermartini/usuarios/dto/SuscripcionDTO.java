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
public class SuscripcionDTO {

    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 250, message = "La categoría supera la longitud máxima permitida")
    private String categoria;

    @Size(max = 250, message = "El primer nombre supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String primerNombre;

    @Size(max = 250, message = "El segundo nombre supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String segundoNombre;

    @Size(max = 250, message = "El apellido paterno supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String primerApellido;

    @Size(max = 250, message = "El apellido materno supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String segundoApellido;

    @Email(message = "El correo no es válido")
    @Size(max = 254, message = "El correo electrónico es demasiado largo.")
    @Pattern(
        regexp = "^(?:[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})?$",
        message = "Revisa el formato del correo, por ejemplo chef@correo.cl."
    )
    private String correo;

    @Size(max = 250, message = "El interés supera la longitud máxima permitida")
    private String interes;

    private Boolean aceptoPrivacidad;

    private Boolean aceptoComunicaciones;

    private Long fecha;
}
