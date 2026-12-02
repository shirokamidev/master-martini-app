package cl.duoc.mastermartini.usuarios.repository;

import cl.duoc.mastermartini.usuarios.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    boolean existsByCorreoIgnoreCase(String correo);

    boolean existsByUsuarioId(String usuarioId);

    List<Usuario> findByTipoCuenta(String tipoCuenta);
}
