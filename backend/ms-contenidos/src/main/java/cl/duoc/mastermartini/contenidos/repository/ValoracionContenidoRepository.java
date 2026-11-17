package cl.duoc.mastermartini.contenidos.repository;

import cl.duoc.mastermartini.contenidos.model.ValoracionContenido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ValoracionContenidoRepository extends MongoRepository<ValoracionContenido, String> {

    boolean existsByContenidoId(String contenidoId);

    boolean existsByUsuarioId(String usuarioId);
}
