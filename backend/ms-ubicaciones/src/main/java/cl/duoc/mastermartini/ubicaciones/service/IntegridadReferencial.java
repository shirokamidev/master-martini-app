package cl.duoc.mastermartini.ubicaciones.service;

import cl.duoc.mastermartini.ubicaciones.dto.ComunaDTO;
import cl.duoc.mastermartini.ubicaciones.dto.PuntoVentaDTO;
import cl.duoc.mastermartini.ubicaciones.model.PuntoVenta;
import cl.duoc.mastermartini.ubicaciones.model.Region;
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

    public void validar(ComunaDTO datos) {
        if (datos.getRegionId() != null && !referenciasLocales.existeRegion(datos.getRegionId().toString())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: regionId");
        }
    }

    public void validar(PuntoVentaDTO datos) {
        if (datos.getEmpresaId() != null && !referenciasRemotas.existeUsuario(datos.getEmpresaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: empresaId");
        }
    }

    public void validarEliminacion(PuntoVenta entidad) {
        if (entidad.getId() != null && referenciasRemotas.tieneFavoritoPorContenidoIdPunto(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasRemotas.tieneFavoritoPorContenidoIdPunto(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasRemotas.tieneFavoritoPorContenidoIdPuntoventa(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasRemotas.tieneFavoritoPorContenidoIdPuntoventa(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }

    public void validarEliminacion(Region entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneComunaPorRegionId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneComunaPorRegionId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }
}
