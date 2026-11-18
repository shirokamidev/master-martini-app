package cl.duoc.mastermartini.comunicaciones.repository;

import cl.duoc.mastermartini.comunicaciones.model.Consulta;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConsultaRepository extends MongoRepository<Consulta, String> {

    java.util.Optional<Consulta> findByCodigoAndUsuarioIdIsNull(String codigo);

    boolean existsByCodigo(String codigo);

    boolean existsByIdLocal(Integer idLocal);
}
