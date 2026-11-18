package cl.duoc.mastermartini.comunicaciones.repository;

import cl.duoc.mastermartini.comunicaciones.model.Novedad;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NovedadRepository extends MongoRepository<Novedad, String> {
}
