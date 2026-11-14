package cl.duoc.mastermartini.catalogo.model;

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
@Document(collection = "productos_empresas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductoEmpresa {

    @Id
    private String id;

    @NotBlank(message = "El identificador de la empresa es obligatorio")
    @Size(max = 250, message = "El identificador de la empresa supera la longitud máxima permitida")
    private String empresaId;

    @NotBlank(message = "El identificador del producto es obligatorio")
    @Size(max = 250, message = "El identificador del producto supera la longitud máxima permitida")
    private String productoId;

    @Email(message = "El correo no es válido")
    @Size(max = 250, message = "El correo de la empresa supera la longitud máxima permitida")
    private String empresaCorreo;

    @Size(max = 250, message = "El código SKU del producto supera la longitud máxima permitida")
    private String productoSku;

    @PositiveOrZero(message = "El valor no puede ser negativo")
    private Integer precioReferencial;

    @Size(max = 600, message = "Las observaciones superan la longitud máxima permitida")
    private String observaciones;
}
