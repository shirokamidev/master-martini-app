package cl.duoc.mastermartini.usuarios.service;

import cl.duoc.mastermartini.usuarios.repository.FavoritoRepository;
import cl.duoc.mastermartini.usuarios.repository.InteresRepository;
import cl.duoc.mastermartini.usuarios.repository.PreferenciaRepository;
import cl.duoc.mastermartini.usuarios.repository.SuscripcionRepository;
import cl.duoc.mastermartini.usuarios.repository.UsuarioRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

@Service
public class ReferenciaService {

    private final FavoritoRepository favoritoRepository;
    private final InteresRepository interesRepository;
    private final PreferenciaRepository preferenciaRepository;
    private final SuscripcionRepository suscripcionRepository;
    private final UsuarioRepository usuarioRepository;

    public ReferenciaService(
            FavoritoRepository favoritoRepository,
            InteresRepository interesRepository,
            PreferenciaRepository preferenciaRepository,
            SuscripcionRepository suscripcionRepository,
            UsuarioRepository usuarioRepository
    ) {
        this.favoritoRepository = favoritoRepository;
        this.interesRepository = interesRepository;
        this.preferenciaRepository = preferenciaRepository;
        this.suscripcionRepository = suscripcionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public boolean tieneFavoritoPorContenidoIdCurso(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByContenidoIdAndTipoIgnoreCase(valor, "CURSO")) {
            return true;
        }

        return false;
    }

    public boolean tieneFavoritoPorContenidoIdProducto(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByContenidoIdAndTipoIgnoreCase(valor, "PRODUCTO")) {
            return true;
        }

        return false;
    }

    public boolean tieneFavoritoPorContenidoIdPunto(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByContenidoIdAndTipoIgnoreCase(valor, "PUNTO")) {
            return true;
        }

        return false;
    }

    public boolean tieneFavoritoPorContenidoIdPuntoventa(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByContenidoIdAndTipoIgnoreCase(valor, "PUNTO_VENTA")) {
            return true;
        }

        return false;
    }

    public boolean tieneFavoritoPorContenidoIdReceta(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByContenidoIdAndTipoIgnoreCase(valor, "RECETA")) {
            return true;
        }

        return false;
    }

    public boolean tieneFavoritoPorContenidoIdVideo(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByContenidoIdAndTipoIgnoreCase(valor, "VIDEO")) {
            return true;
        }

        return false;
    }

    public boolean tieneFavoritoPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (favoritoRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneInteresPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (interesRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneUsuarioPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (usuarioRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existeUsuario(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && usuarioRepository.existsById(valor)) {
            return true;
        }

        if (usuarioRepository.existsByCorreoIgnoreCase(valor)) {
            return true;
        }

        if (usuarioRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tienePreferenciaPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (preferenciaRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneSuscripcionPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (suscripcionRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }
}
