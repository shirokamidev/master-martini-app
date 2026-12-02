package cl.duoc.mastermartini.comunicaciones.repository;

import cl.duoc.mastermartini.comunicaciones.model.Mensaje;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MensajeRepository extends MongoRepository<Mensaje, String> {

    java.util.List<Mensaje> findByConsultaIdOrderByFechaAsc(String consultaId);

    boolean existsByConsultaId(String consultaId);
}
