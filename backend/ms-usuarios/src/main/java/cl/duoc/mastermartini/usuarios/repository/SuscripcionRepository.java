package cl.duoc.mastermartini.usuarios.repository;

import cl.duoc.mastermartini.usuarios.model.Suscripcion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SuscripcionRepository extends MongoRepository<Suscripcion, String> {

    boolean existsByUsuarioId(String usuarioId);
}
