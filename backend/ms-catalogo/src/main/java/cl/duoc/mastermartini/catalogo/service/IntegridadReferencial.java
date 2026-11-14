package cl.duoc.mastermartini.catalogo.service;

import cl.duoc.mastermartini.catalogo.dto.ProductoDTO;
import cl.duoc.mastermartini.catalogo.dto.ProductoEmpresaDTO;
import cl.duoc.mastermartini.catalogo.dto.ValoracionProductoDTO;
import cl.duoc.mastermartini.catalogo.model.CategoriaProducto;
import cl.duoc.mastermartini.catalogo.model.Producto;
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

    public void validar(ProductoDTO datos) {
        if (datos.getCategoriaId() != null && !referenciasLocales.existeCategoriaProducto(datos.getCategoriaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: categoriaId");
        }
    }

    public void validar(ProductoEmpresaDTO datos) {
        if (datos.getProductoId() != null && !referenciasLocales.existeProducto(datos.getProductoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: productoId");
        }

        if (datos.getEmpresaId() != null && !referenciasRemotas.existeUsuario(datos.getEmpresaId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: empresaId");
        }
    }

    public void validar(ValoracionProductoDTO datos) {
        if (datos.getProductoId() != null && !referenciasLocales.existeProducto(datos.getProductoId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: productoId");
        }

        if (datos.getUsuarioId() != null && !referenciasRemotas.existeCuenta(datos.getUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT,
                    "No existe el registro relacionado: usuarioId");
        }
    }

    public void validarEliminacion(CategoriaProducto entidad) {
        if (entidad.getId() != null && referenciasLocales.tieneProductoPorCategoriaId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }

    public void validarEliminacion(Producto entidad) {
        if (entidad.getId() != null && referenciasRemotas.tieneFavoritoPorContenidoIdProducto(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getSku() != null && referenciasRemotas.tieneFavoritoPorContenidoIdProducto(entidad.getSku())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasRemotas.tieneFavoritoPorContenidoIdProducto(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasLocales.tieneValoracionProductoPorProductoId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getSku() != null && referenciasLocales.tieneValoracionProductoPorProductoId(entidad.getSku())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneValoracionProductoPorProductoId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getId() != null && referenciasLocales.tieneProductoEmpresaPorProductoId(entidad.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getSku() != null && referenciasLocales.tieneProductoEmpresaPorProductoId(entidad.getSku())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }

        if (entidad.getIdLocal() != null && referenciasLocales.tieneProductoEmpresaPorProductoId(entidad.getIdLocal().toString())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el registro porque tiene elementos relacionados");
        }
    }
}
