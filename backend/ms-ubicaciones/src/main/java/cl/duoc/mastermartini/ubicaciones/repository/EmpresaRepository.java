package cl.duoc.mastermartini.ubicaciones.repository;

import cl.duoc.mastermartini.ubicaciones.model.Empresa;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmpresaRepository extends MongoRepository<Empresa, String> {
}
