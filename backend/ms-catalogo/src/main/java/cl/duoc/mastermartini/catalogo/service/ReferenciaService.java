package cl.duoc.mastermartini.catalogo.service;

import cl.duoc.mastermartini.catalogo.repository.CategoriaProductoRepository;
import cl.duoc.mastermartini.catalogo.repository.ProductoEmpresaRepository;
import cl.duoc.mastermartini.catalogo.repository.ProductoRepository;
import cl.duoc.mastermartini.catalogo.repository.ValoracionProductoRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

@Service
public class ReferenciaService {

    private final CategoriaProductoRepository categoriaProductoRepository;
    private final ProductoEmpresaRepository productoEmpresaRepository;
    private final ProductoRepository productoRepository;
    private final ValoracionProductoRepository valoracionProductoRepository;

    public ReferenciaService(
            CategoriaProductoRepository categoriaProductoRepository,
            ProductoEmpresaRepository productoEmpresaRepository,
            ProductoRepository productoRepository,
            ValoracionProductoRepository valoracionProductoRepository
    ) {
        this.categoriaProductoRepository = categoriaProductoRepository;
        this.productoEmpresaRepository = productoEmpresaRepository;
        this.productoRepository = productoRepository;
        this.valoracionProductoRepository = valoracionProductoRepository;
    }

    public boolean existeCategoriaProducto(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && categoriaProductoRepository.existsById(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneProductoPorCategoriaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (productoRepository.existsByCategoriaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existeProducto(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && productoRepository.existsById(valor)) {
            return true;
        }

        if (productoRepository.existsBySku(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && productoRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }

    public boolean tieneProductoEmpresaPorEmpresaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (productoEmpresaRepository.existsByEmpresaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneProductoEmpresaPorProductoId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (productoEmpresaRepository.existsByProductoId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneValoracionProductoPorProductoId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valoracionProductoRepository.existsByProductoId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneValoracionProductoPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valoracionProductoRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }
}
