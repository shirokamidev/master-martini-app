package cl.duoc.mastermartini.ubicaciones.repository;

import cl.duoc.mastermartini.ubicaciones.model.Comuna;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ComunaRepository extends MongoRepository<Comuna, String> {

    boolean existsByRegionId(Integer regionId);
}
