package cl.duoc.mastermartini.ubicaciones.repository;

import cl.duoc.mastermartini.ubicaciones.model.PuntoVenta;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PuntoVentaRepository extends MongoRepository<PuntoVenta, String> {

    boolean existsByEmpresaId(String empresaId);

    boolean existsByIdLocal(Integer idLocal);
}
