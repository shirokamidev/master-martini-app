package cl.duoc.mastermartini.recetas.repository;

import cl.duoc.mastermartini.recetas.model.Receta;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RecetaRepository extends MongoRepository<Receta, String> {

    List<Receta> findAllByCategoriaId(String categoriaId);

    boolean existsByCategoriaId(String categoriaId);

    boolean existsByIdLocal(Integer idLocal);
}
