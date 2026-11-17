package cl.duoc.mastermartini.contenidos.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "progreso_modulos")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProgresoModulo {

    @Id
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
