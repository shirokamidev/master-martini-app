package cl.duoc.mastermartini.recetas.model;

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
@Document(collection = "categorias_recetas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoriaReceta {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    private String nombre;

    @Size(max = 250, message = "El identificador del creador supera la longitud máxima permitida")
    private String creadaPorUsuarioId;
}
