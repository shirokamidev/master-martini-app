package cl.duoc.mastermartini.accesos.repository;

import cl.duoc.mastermartini.accesos.model.Cuenta;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CuentaRepository extends MongoRepository<Cuenta,String> {

    Optional<Cuenta> findByCorreoIgnoreCase(String correo);

    boolean existsByCorreoIgnoreCase(String correo);
}
