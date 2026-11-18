package cl.duoc.mastermartini.ubicaciones.model;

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
@Document(collection = "comunas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Comuna {

    @Id
    private String id;

    @NotNull(message = "El identificador de la región es obligatorio")
    private Integer regionId;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    private String nombre;

    private Integer idLocal;

    @Size(max = 250, message = "La región supera la longitud máxima permitida")
    private String region;
}
