package cl.duoc.mastermartini.usuarios.repository;

import cl.duoc.mastermartini.usuarios.model.Interes;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface InteresRepository extends MongoRepository<Interes, String> {

    boolean existsByUsuarioId(String usuarioId);
}
