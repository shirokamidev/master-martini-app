package cl.duoc.mastermartini.contenidos.repository;

import cl.duoc.mastermartini.contenidos.model.Modulo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ModuloRepository extends MongoRepository<Modulo, String> {

    boolean existsByCursoId(String cursoId);

    boolean existsByIdLocal(Integer idLocal);
}
