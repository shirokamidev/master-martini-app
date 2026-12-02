package cl.duoc.mastermartini.contenidos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.contenidos.dto.ModuloDTO;
import cl.duoc.mastermartini.contenidos.model.Modulo;
import cl.duoc.mastermartini.contenidos.repository.ModuloRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class ModuloService {

    private final ModuloRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ModuloService(ModuloRepository repositorio, IntegridadReferencial integridadReferencial) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ModuloDTO> listar() {
        List<Modulo> registros = repositorio.findAll();
        List<ModuloDTO> listado = new ArrayList<>();

        for (Modulo entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public ModuloDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ModuloDTO crear(ModuloDTO datos) {
        log.info("Operación crear en Modulo");
        validar(datos);
        Modulo entidad = new Modulo();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ModuloDTO actualizar(String id, ModuloDTO datos) {
        log.info("Operación actualizar en Modulo");
        Modulo entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Modulo");
        Modulo entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Modulo buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Modulo entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(ModuloDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Modulo entidad, ModuloDTO datos) {
        entidad.setCursoId(datos.getCursoId());
        entidad.setOrden(datos.getOrden());
        entidad.setTitulo(datos.getTitulo());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setDescripcion(datos.getDescripcion());
        entidad.setImagenUri(datos.getImagenUri());
        entidad.setVideoUri(datos.getVideoUri());
    }

    private ModuloDTO convertir(Modulo entidad) {
        ModuloDTO datos = new ModuloDTO();
        datos.setId(entidad.getId());
        datos.setCursoId(entidad.getCursoId());
        datos.setOrden(entidad.getOrden());
        datos.setTitulo(entidad.getTitulo());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setDescripcion(entidad.getDescripcion());
        datos.setImagenUri(entidad.getImagenUri());
        datos.setVideoUri(entidad.getVideoUri());

        return datos;
    }
}
