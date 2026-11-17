package cl.duoc.mastermartini.contenidos.service;

import cl.duoc.mastermartini.contenidos.dto.ContenidoDTO;
import cl.duoc.mastermartini.contenidos.dto.ModuloDTO;
import cl.duoc.mastermartini.contenidos.dto.ProgresoModuloDTO;
import cl.duoc.mastermartini.contenidos.dto.ValoracionContenidoDTO;
import cl.duoc.mastermartini.contenidos.model.CategoriaContenido;
import cl.duoc.mastermartini.contenidos.model.Contenido;
import cl.duoc.mastermartini.contenidos.model.Modulo;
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

    public void validar(ContenidoDTO datos) {
        if (datos.getCategoriaId() != null && !referenciasLocales.existeCategoriaContenido(datos.getCategoriaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: categoriaId");
        }
    }

    public void validar(ModuloDTO datos) {
        if (datos.getCursoId() != null && !referenciasLocales.existeContenidoCurso(datos.getCursoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: cursoId");
        }
    }

    public void validar(ProgresoModuloDTO datos) {
        if (datos.getModuloId() != null && !referenciasLocales.existeModulo(datos.getModuloId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: moduloId");
        }

        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validar(ValoracionContenidoDTO datos) {
        if (datos.getContenidoId() != null && !referenciasLocales.existeContenido(datos.getContenidoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: contenidoId");
        }

        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validarEliminacion(CategoriaContenido entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneContenidoPorCategoriaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }

    public void validarEliminacion(Contenido entidad) {
        if (entidad.getId() != null && referenciasRemotas.tieneFavoritoPorContenidoIdCurso(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasRemotas.tieneFavoritoPorContenidoIdCurso(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasRemotas.tieneFavoritoPorContenidoIdVideo(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasRemotas.tieneFavoritoPorContenidoIdVideo(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasLocales.tieneModuloPorCursoId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneModuloPorCursoId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasLocales.tieneValoracionContenidoPorContenidoId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneValoracionContenidoPorContenidoId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }

    public void validarEliminacion(Modulo entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneProgresoModuloPorModuloId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneProgresoModuloPorModuloId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }
}
