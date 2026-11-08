package cl.duoc.mastermartini.usuarios.repository;

import cl.duoc.mastermartini.usuarios.model.Favorito;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FavoritoRepository extends MongoRepository<Favorito, String> {

    boolean existsByContenidoIdAndTipoIgnoreCase(String contenidoId, String tipo);

    boolean existsByUsuarioId(String usuarioId);
}
