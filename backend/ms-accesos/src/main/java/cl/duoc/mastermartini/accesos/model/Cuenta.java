package cl.duoc.mastermartini.accesos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "cuentas")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Cuenta {

    @Id
    @Setter(AccessLevel.NONE)
    private String id;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El correo electrónico no es válido")
    @Indexed(unique = true)
    @Size(max = 254, message = "El correo electrónico es demasiado largo.")
    @Pattern(
        regexp = "^(?:[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,})?$",
        message = "Revisa el formato del correo, por ejemplo chef@correo.cl."
    )
    @Setter(AccessLevel.NONE)
    private String correo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre supera la longitud máxima permitida")
    private String nombre;

    @JsonIgnore
    @NotBlank(message = "La contraseña cifrada es obligatoria")
    @Size(min = 60, max = 60, message = "La contraseña cifrada no tiene una longitud válida")
    @ToString.Exclude
    private String claveHash;

    @NotBlank(message = "El rol es obligatorio")
    @Pattern(regexp = "PERSONA|EMPRESA|ADMIN|CHEF_INTERNO|MARKETING", message = "El rol no es válido")
    @Setter(AccessLevel.NONE)
    private String rol;

    private boolean activa = true;

    public Cuenta(String correo, String nombre, String claveHash, String rol) {
        this.correo = correo;
        this.nombre = nombre;
        this.claveHash = claveHash;
        this.rol = rol;
    }
}
