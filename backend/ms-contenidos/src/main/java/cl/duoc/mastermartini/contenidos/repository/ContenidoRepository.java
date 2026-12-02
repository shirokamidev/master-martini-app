package cl.duoc.mastermartini.contenidos.repository;

import cl.duoc.mastermartini.contenidos.model.Contenido;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ContenidoRepository extends MongoRepository<Contenido, String> {

    List<Contenido> findAllByCategoriaId(String categoriaId);

    boolean existsByCategoriaId(String categoriaId);

    boolean existsByIdAndTipoIgnoreCase(String id, String tipo);

    boolean existsByIdLocal(Integer idLocal);

    boolean existsByIdLocalAndTipoIgnoreCase(Integer idLocal, String tipo);
}
