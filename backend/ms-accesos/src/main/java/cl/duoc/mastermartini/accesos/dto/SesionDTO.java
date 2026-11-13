package cl.duoc.mastermartini.accesos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SesionDTO {

    @ToString.Exclude
    private String token;

    private String usuarioId;

    private String nombre;

    private String correo;

    private String rol;
}
