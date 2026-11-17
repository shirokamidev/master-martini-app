package cl.duoc.mastermartini.contenidos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProgresoModuloDTO {

    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @NotBlank(message = "El identificador del módulo es obligatorio")
    @Size(max = 250, message = "El identificador del módulo supera la longitud máxima permitida")
    private String moduloId;

    private Boolean completado;

    private Long fechaActualizacion;
}
