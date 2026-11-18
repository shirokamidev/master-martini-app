package cl.duoc.mastermartini.comunicaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RespuestaSeguimientoDTO {

    private String nombreAutor;
    private String texto;
    private Long fecha;
}
