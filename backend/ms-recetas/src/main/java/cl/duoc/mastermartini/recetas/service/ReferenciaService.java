package cl.duoc.mastermartini.recetas.service;

import cl.duoc.mastermartini.recetas.repository.CategoriaRecetaRepository;
import cl.duoc.mastermartini.recetas.repository.RecetaRepository;
import cl.duoc.mastermartini.recetas.repository.ValoracionRecetaRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

@Service
public class ReferenciaService {

    private final CategoriaRecetaRepository categoriaRecetaRepository;
    private final RecetaRepository recetaRepository;
    private final ValoracionRecetaRepository valoracionRecetaRepository;

    public ReferenciaService(
            CategoriaRecetaRepository categoriaRecetaRepository,
            RecetaRepository recetaRepository,
            ValoracionRecetaRepository valoracionRecetaRepository
    ) {
        this.categoriaRecetaRepository = categoriaRecetaRepository;
        this.recetaRepository = recetaRepository;
        this.valoracionRecetaRepository = valoracionRecetaRepository;
    }

    public boolean existeCategoriaReceta(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && categoriaRecetaRepository.existsById(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneRecetaPorCategoriaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (recetaRepository.existsByCategoriaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existeReceta(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && recetaRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && recetaRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }

    public boolean tieneValoracionRecetaPorRecetaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valoracionRecetaRepository.existsByRecetaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneValoracionRecetaPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valoracionRecetaRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }
}
