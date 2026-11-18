package cl.duoc.mastermartini.ubicaciones.model;

import cl.duoc.mastermartini.ubicaciones.validation.ValidadorTelefonoComercial;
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
@Document(collection = "puntos_venta")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PuntoVenta {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 250, message = "El nombre supera la longitud máxima permitida")
    private String nombre;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 250, message = "La dirección supera la longitud máxima permitida")
    private String direccion;

    @NotNull(message = "La latitud es obligatoria")
    @DecimalMin(value = "-90.0", message = "La latitud no puede ser menor que -90")
    @DecimalMax(value = "90.0", message = "La latitud no puede superar 90")
    private Double latitud;

    @NotNull(message = "La longitud es obligatoria")
    @DecimalMin(value = "-180.0", message = "La longitud no puede ser menor que -180")
    @DecimalMax(value = "180.0", message = "La longitud no puede superar 180")
    private Double longitud;

    private Integer idLocal;

    @Size(max = 250, message = "El identificador de la empresa supera la longitud máxima permitida")
    private String empresaId;

    @Size(max = 250, message = "La comuna supera la longitud máxima permitida")
    private String comuna;

    private Integer comunaId;

    @Size(max = 20, message = "El teléfono comercial supera la longitud máxima permitida.")
    private String telefono;

    @JsonIgnore
    @AssertTrue(message = "El teléfono comercial debe incluir +56 y nueve dígitos válidos.")
    public boolean isTelefonoValido() {
        return ValidadorTelefonoComercial.esValido(telefono);
    }
}
