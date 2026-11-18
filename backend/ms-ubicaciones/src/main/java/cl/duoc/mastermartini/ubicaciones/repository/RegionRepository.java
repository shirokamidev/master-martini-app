package cl.duoc.mastermartini.ubicaciones.repository;

import cl.duoc.mastermartini.ubicaciones.model.Region;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RegionRepository extends MongoRepository<Region, String> {

    boolean existsByIdLocal(Integer idLocal);
}
