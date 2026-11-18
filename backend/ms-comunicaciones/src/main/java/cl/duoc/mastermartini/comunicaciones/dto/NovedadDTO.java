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
public class NovedadDTO {

    private String id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 250, message = "El título supera la longitud máxima permitida")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 12000, message = "La descripción supera la longitud máxima permitida")
    private String descripcion;

    @Size(max = 250, message = "El tipo supera la longitud máxima permitida")
    private String tipo;

    private Long fecha;

    @Size(max = 250, message = "La ruta de destino supera la longitud máxima permitida")
    private String rutaDestino;

    private Integer idLocal;
}
