package cl.duoc.mastermartini.contenidos.service;

import cl.duoc.mastermartini.contenidos.repository.CategoriaContenidoRepository;
import cl.duoc.mastermartini.contenidos.repository.ContenidoRepository;
import cl.duoc.mastermartini.contenidos.repository.ModuloRepository;
import cl.duoc.mastermartini.contenidos.repository.ProgresoModuloRepository;
import cl.duoc.mastermartini.contenidos.repository.ValoracionContenidoRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

@Service
public class ReferenciaService {

    private final CategoriaContenidoRepository categoriaContenidoRepository;
    private final ContenidoRepository contenidoRepository;
    private final ModuloRepository moduloRepository;
    private final ProgresoModuloRepository progresoModuloRepository;
    private final ValoracionContenidoRepository valoracionContenidoRepository;

    public ReferenciaService(
            CategoriaContenidoRepository categoriaContenidoRepository,
            ContenidoRepository contenidoRepository,
            ModuloRepository moduloRepository,
            ProgresoModuloRepository progresoModuloRepository,
            ValoracionContenidoRepository valoracionContenidoRepository
    ) {
        this.categoriaContenidoRepository = categoriaContenidoRepository;
        this.contenidoRepository = contenidoRepository;
        this.moduloRepository = moduloRepository;
        this.progresoModuloRepository = progresoModuloRepository;
        this.valoracionContenidoRepository = valoracionContenidoRepository;
    }

    public boolean existeCategoriaContenido(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && categoriaContenidoRepository.existsById(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneContenidoPorCategoriaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (contenidoRepository.existsByCategoriaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existeContenido(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && contenidoRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && contenidoRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }

    public boolean existeContenidoCurso(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && contenidoRepository.existsByIdAndTipoIgnoreCase(valor, "CURSO")) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && contenidoRepository.existsByIdLocalAndTipoIgnoreCase(Integer.valueOf(valor), "CURSO")) {
            return true;
        }

        return false;
    }

    public boolean existeContenidoVideo(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && contenidoRepository.existsByIdAndTipoIgnoreCase(valor, "VIDEO")) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && contenidoRepository.existsByIdLocalAndTipoIgnoreCase(Integer.valueOf(valor), "VIDEO")) {
            return true;
        }

        return false;
    }

    public boolean tieneModuloPorCursoId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (moduloRepository.existsByCursoId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existeModulo(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && moduloRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && moduloRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }

    public boolean tieneProgresoModuloPorModuloId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (progresoModuloRepository.existsByModuloId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneProgresoModuloPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (progresoModuloRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneValoracionContenidoPorContenidoId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valoracionContenidoRepository.existsByContenidoId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneValoracionContenidoPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valoracionContenidoRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }
}
