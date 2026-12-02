package cl.duoc.mastermartini.usuarios.model;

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
@Document(collection = "preferencias")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Preferencia {

    @Id
    private String id;

    @NotBlank(message = "El identificador del usuario es obligatorio")
    @Size(max = 250, message = "El identificador del usuario supera la longitud máxima permitida")
    private String usuarioId;

    private Boolean avisosFavoritos;

    private Boolean avisosIntereses;

    private Boolean avisosNovedades;
}
