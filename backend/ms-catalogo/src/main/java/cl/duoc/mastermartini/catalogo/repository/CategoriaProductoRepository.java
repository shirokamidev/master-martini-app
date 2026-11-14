package cl.duoc.mastermartini.catalogo.repository;

import cl.duoc.mastermartini.catalogo.model.CategoriaProducto;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoriaProductoRepository extends MongoRepository<CategoriaProducto, String> {
}
