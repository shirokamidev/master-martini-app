package cl.duoc.mastermartini.comunicaciones.model;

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
@Document(collection = "lecturas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Lectura {

    @Id
    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    @NotBlank(message = "El identificador de la notificación es obligatorio")
    @Size(max = 250, message = "El identificador de la notificación supera la longitud máxima permitida")
    private String notificacionId;

    private Boolean leida;

    private Boolean entregadaSistema;

    private Boolean oculta;
}
