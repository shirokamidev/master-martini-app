package cl.duoc.mastermartini.catalogo.repository;

import cl.duoc.mastermartini.catalogo.model.Producto;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductoRepository extends MongoRepository<Producto, String> {

    List<Producto> findAllByCategoriaId(String categoriaId);

    boolean existsByCategoriaId(String categoriaId);

    boolean existsByIdLocal(Integer idLocal);

    boolean existsBySku(String sku);
}
