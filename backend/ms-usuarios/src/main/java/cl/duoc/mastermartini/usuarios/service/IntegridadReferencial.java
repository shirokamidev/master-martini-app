package cl.duoc.mastermartini.usuarios.service;

import cl.duoc.mastermartini.usuarios.dto.FavoritoDTO;
import cl.duoc.mastermartini.usuarios.dto.InteresDTO;
import cl.duoc.mastermartini.usuarios.dto.PreferenciaDTO;
import cl.duoc.mastermartini.usuarios.dto.SuscripcionDTO;
import cl.duoc.mastermartini.usuarios.dto.UsuarioDTO;
import cl.duoc.mastermartini.usuarios.model.Usuario;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class IntegridadReferencial {

    private final ReferenciaRemotaService referenciasRemotas;

    public IntegridadReferencial(ReferenciaRemotaService referenciasRemotas) {
        this.referenciasRemotas = referenciasRemotas;
    }

    public void validar(FavoritoDTO datos) {
        if (datos.getTipo() == null || !List.of("PRODUCTO", "RECETA", "CURSO", "VIDEO", "PUNTO", "PUNTO_VENTA").contains(datos.getTipo().toUpperCase(java.util.Locale.ROOT))) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "El tipo de favorito no es válido");
        }

        if (datos.getContenidoId() != null && "PRODUCTO".equalsIgnoreCase(datos.getTipo()) && !referenciasRemotas.existeProducto(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getContenidoId() != null && "RECETA".equalsIgnoreCase(datos.getTipo()) && !referenciasRemotas.existeReceta(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getContenidoId() != null && "CURSO".equalsIgnoreCase(datos.getTipo()) && !referenciasRemotas.existeContenidoCurso(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getContenidoId() != null && "VIDEO".equalsIgnoreCase(datos.getTipo()) && !referenciasRemotas.existeContenidoVideo(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getContenidoId() != null && "PUNTO".equalsIgnoreCase(datos.getTipo()) && !referenciasRemotas.existePuntoVenta(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getContenidoId() != null && "PUNTO_VENTA".equalsIgnoreCase(datos.getTipo()) && !referenciasRemotas.existePuntoVenta(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validar(InteresDTO datos) {
        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validar(UsuarioDTO datos) {
        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validar(PreferenciaDTO datos) {
        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validar(SuscripcionDTO datos) {
        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validarEliminacion(Usuario entidad) {
        if (entidad.getId() != null && referenciasRemotas.tieneProductoEmpresaPorEmpresaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getCorreo() != null && referenciasRemotas.tieneProductoEmpresaPorEmpresaId(entidad.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getUsuarioId() != null && referenciasRemotas.tieneProductoEmpresaPorEmpresaId(entidad.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasRemotas.tienePuntoVentaPorEmpresaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getCorreo() != null && referenciasRemotas.tienePuntoVentaPorEmpresaId(entidad.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getUsuarioId() != null && referenciasRemotas.tienePuntoVentaPorEmpresaId(entidad.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }
}
