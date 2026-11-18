package cl.duoc.mastermartini.comunicaciones.service;

import cl.duoc.mastermartini.comunicaciones.dto.LecturaDTO;
import cl.duoc.mastermartini.comunicaciones.dto.MensajeDTO;
import cl.duoc.mastermartini.comunicaciones.model.Consulta;
import cl.duoc.mastermartini.comunicaciones.model.Notificacion;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class IntegridadReferencial {

    private final ReferenciaService referenciasLocales;
    private final ReferenciaRemotaService referenciasRemotas;

    public IntegridadReferencial(
            ReferenciaService referenciasLocales,
            ReferenciaRemotaService referenciasRemotas
    ) {
        this.referenciasLocales = referenciasLocales;
        this.referenciasRemotas = referenciasRemotas;
    }

    public void validar(LecturaDTO datos) {
        if (datos.getNotificacionId() != null && !referenciasLocales.existeNotificacion(datos.getNotificacionId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: notificacionId");
        }

        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validar(MensajeDTO datos) {
        if (datos.getConsultaId() != null && !referenciasLocales.existeConsulta(datos.getConsultaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: consultaId");
        }
    }

    public void validarEliminacion(Consulta entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneMensajePorConsultaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneMensajePorConsultaId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getCodigo() != null && referenciasLocales.tieneMensajePorConsultaId(entidad.getCodigo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }

    public void validarEliminacion(Notificacion entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneLecturaPorNotificacionId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneLecturaPorNotificacionId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }
}
