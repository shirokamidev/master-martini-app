package cl.duoc.mastermartini.catalogo.repository;

import cl.duoc.mastermartini.catalogo.model.ProductoEmpresa;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductoEmpresaRepository extends MongoRepository<ProductoEmpresa, String> {

    boolean existsByEmpresaId(String empresaId);

    boolean existsByProductoId(String productoId);
}
