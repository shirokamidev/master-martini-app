package cl.duoc.mastermartini.usuarios.repository;

import cl.duoc.mastermartini.usuarios.model.Preferencia;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PreferenciaRepository extends MongoRepository<Preferencia, String> {

    boolean existsByUsuarioId(String usuarioId);
}
