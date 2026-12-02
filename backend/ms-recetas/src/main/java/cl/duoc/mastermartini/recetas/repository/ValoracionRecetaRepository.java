package cl.duoc.mastermartini.recetas.repository;

import cl.duoc.mastermartini.recetas.model.ValoracionReceta;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ValoracionRecetaRepository extends MongoRepository<ValoracionReceta, String> {

    boolean existsByRecetaId(String recetaId);

    boolean existsByUsuarioId(String usuarioId);
}
