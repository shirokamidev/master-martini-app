package cl.duoc.mastermartini.comunicaciones.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeguimientoConsultaDTO {

    private String asunto;
    private String mensaje;
    private Long fecha;
    private String estado;
    private String respuesta;
    private List<RespuestaSeguimientoDTO> respuestas;
    private String actividad;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String correo;
    private String telefono;
    private String razonSocial;
    private String codigoPostal;
    private String region;
    private Boolean comunicaciones;
}
