package cl.duoc.mastermartini.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpresaPublicaDTO {

    private String correo;
    private String razonSocial;
    private String comuna;
    private Integer comunaId;
}
