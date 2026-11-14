package cl.duoc.mastermartini.catalogo.repository;

import cl.duoc.mastermartini.catalogo.model.ValoracionProducto;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ValoracionProductoRepository extends MongoRepository<ValoracionProducto, String> {

    boolean existsByProductoId(String productoId);

    boolean existsByUsuarioId(String usuarioId);
}
