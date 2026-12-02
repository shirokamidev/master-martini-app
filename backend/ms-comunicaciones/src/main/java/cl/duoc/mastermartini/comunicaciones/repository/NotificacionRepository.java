package cl.duoc.mastermartini.comunicaciones.repository;

import cl.duoc.mastermartini.comunicaciones.model.Notificacion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificacionRepository extends MongoRepository<Notificacion, String> {

    boolean existsByIdLocal(Integer idLocal);
}
