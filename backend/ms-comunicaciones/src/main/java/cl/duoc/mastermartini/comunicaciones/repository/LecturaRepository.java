package cl.duoc.mastermartini.comunicaciones.repository;

import cl.duoc.mastermartini.comunicaciones.model.Lectura;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LecturaRepository extends MongoRepository<Lectura, String> {

    boolean existsByNotificacionId(String notificacionId);

    boolean existsByUsuarioId(String usuarioId);
}
