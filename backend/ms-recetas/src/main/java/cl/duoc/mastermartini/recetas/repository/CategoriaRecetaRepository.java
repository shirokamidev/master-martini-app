package cl.duoc.mastermartini.recetas.repository;

import cl.duoc.mastermartini.recetas.model.CategoriaReceta;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoriaRecetaRepository extends MongoRepository<CategoriaReceta, String> {

    java.util.Optional<CategoriaReceta> findByNombre(String nombre);
}
