package cl.duoc.mastermartini.contenidos.repository;

import cl.duoc.mastermartini.contenidos.model.CategoriaContenido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoriaContenidoRepository extends MongoRepository<CategoriaContenido, String> {
}
