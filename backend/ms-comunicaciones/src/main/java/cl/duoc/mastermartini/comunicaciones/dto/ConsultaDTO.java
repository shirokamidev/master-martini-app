package cl.duoc.mastermartini.comunicaciones.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConsultaDTO {

    private String id;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo no es válido")
    @Size(max = 254, message = "El correo electrónico es demasiado largo.")
    @Pattern(
        regexp = "^(?:[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})?$",
        message = "Revisa el formato del correo, por ejemplo chef@correo.cl."
    )
    private String correo;

    @NotBlank(message = "El asunto es obligatorio")
    @Size(max = 250, message = "El asunto supera la longitud máxima permitida")
    private String asunto;

    @NotBlank(message = "El mensaje es obligatorio")
    @Size(max = 600, message = "El mensaje supera la longitud máxima permitida")
    private String mensaje;

    private Long fecha;

    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @Size(max = 250, message = "La actividad supera la longitud máxima permitida")
    private String actividad;

    @Size(max = 250, message = "El estado supera la longitud máxima permitida")
    private String estado;

    @Size(max = 600, message = "La respuesta supera la longitud máxima permitida")
    private String respuesta;

    private Boolean ocultaHistorial;

    private Integer idLocal;

    @Size(max = 250, message = "El código supera la longitud máxima permitida")
    private String codigo;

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

    @Size(max = 12, message = "El teléfono debe tener 12 caracteres, incluido el prefijo +56.")
    @Pattern(
        regexp = "^(?:\\+56[29][0-9]{8})?$",
        message = "Debe iniciar con +569 (móvil) o +562 (fijo RM) y tener 8 dígitos adicionales."
    )
    private String telefono;

    @Size(max = 250, message = "La razón social supera la longitud máxima permitida")
    @Pattern(regexp = "[^<>\\p{Cc}]*", message = "El nombre contiene caracteres no permitidos.")
    private String razonSocial;

    @Size(max = 250, message = "El código postal supera la longitud máxima permitida")
    private String codigoPostal;

    @Size(max = 250, message = "La región supera la longitud máxima permitida")
    private String region;

    private Boolean comunicaciones;
}
