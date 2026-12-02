package cl.duoc.mastermartini.recetas.service;

import cl.duoc.mastermartini.recetas.dto.RecetaDTO;
import cl.duoc.mastermartini.recetas.dto.ValoracionRecetaDTO;
import cl.duoc.mastermartini.recetas.model.CategoriaReceta;
import cl.duoc.mastermartini.recetas.model.Receta;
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

    public void validar(RecetaDTO datos) {
        if (datos.getCategoriaId() != null && !referenciasLocales.existeCategoriaReceta(datos.getCategoriaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: categoriaId");
        }
    }

    public void validar(ValoracionRecetaDTO datos) {
        if (datos.getRecetaId() != null && !referenciasLocales.existeReceta(datos.getRecetaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: recetaId");
        }

        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validarEliminacion(CategoriaReceta entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneRecetaPorCategoriaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }

    public void validarEliminacion(Receta entidad) {
        if (entidad.getId() != null && referenciasRemotas.tieneFavoritoPorContenidoIdReceta(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasRemotas.tieneFavoritoPorContenidoIdReceta(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasLocales.tieneValoracionRecetaPorRecetaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneValoracionRecetaPorRecetaId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }
}
