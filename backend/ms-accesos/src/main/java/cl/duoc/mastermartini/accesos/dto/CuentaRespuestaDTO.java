package cl.duoc.mastermartini.accesos.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CuentaRespuestaDTO {

    private String id;

    private String correo;

    private String nombre;

    private String rol;

    private boolean activa;
}
