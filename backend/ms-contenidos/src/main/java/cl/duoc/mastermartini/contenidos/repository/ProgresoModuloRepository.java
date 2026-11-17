package cl.duoc.mastermartini.contenidos.repository;

import cl.duoc.mastermartini.contenidos.model.ProgresoModulo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProgresoModuloRepository extends MongoRepository<ProgresoModulo, String> {

    boolean existsByModuloId(String moduloId);

    boolean existsByUsuarioId(String usuarioId);
}
