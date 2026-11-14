package cl.duoc.mastermartini.catalogo.model;

import cl.duoc.mastermartini.catalogo.validation.ValidadorCodigoBarras;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Document(collection = "productos")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Producto {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    private String nombre;

    @NotBlank(message = "El código SKU es obligatorio")
    @Size(max = 250, message = "El código SKU supera la longitud máxima permitida")
    private String sku;

    @NotBlank(message = "La línea es obligatoria")
    @Size(max = 250, message = "La línea supera la longitud máxima permitida")
    private String linea;

    @Size(max = 13, message = "El código de barras debe tener 13 dígitos.")
    @Pattern(regexp = "[0-9]{13}|^$", message = "El código de barras debe tener 13 dígitos.")
    private String codigoBarras;

    @Size(max = 12000, message = "La descripción supera la longitud máxima permitida")
    private String descripcion;

    @Size(max = 250, message = "El formato supera la longitud máxima permitida")
    private String formato;

    @Size(max = 250, message = "El punto de fusión supera la longitud máxima permitida")
    private String puntoFusion;

    @PositiveOrZero(message = "El valor no puede ser negativo")
    private Integer fluidez;

    private Integer idLocal;

    @DecimalMin(value = "0.0", message = "La valoración no puede ser negativa")
    @DecimalMax(value = "5.0", message = "La valoración no puede superar cinco estrellas")
    private Double valoracionBase;

    @PositiveOrZero(message = "El valor no puede ser negativo")
    private Integer votosBase;

    @Size(max = 2048, message = "La dirección de la imagen supera la longitud máxima permitida")
    private String imagenUri;

    @Size(max = 250, message = "El identificador de la categoría supera la longitud máxima permitida")
    private String categoriaId;

    @JsonIgnore
    @AssertTrue(message = "El dígito de control del código de barras EAN-13 no es válido.")
    public boolean isCodigoBarrasValido() {
        return ValidadorCodigoBarras.esValido(codigoBarras);
    }
}
