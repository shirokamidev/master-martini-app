package cl.duoc.mastermartini.comunicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.NovedadDTO;
import cl.duoc.mastermartini.comunicaciones.model.Novedad;
import cl.duoc.mastermartini.comunicaciones.repository.NovedadRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class NovedadService {

    private final NovedadRepository repositorio;

    public NovedadService(NovedadRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<NovedadDTO> listar() {
        List<Novedad> registros = repositorio.findAll();
        List<NovedadDTO> listado = new ArrayList<>();

        for (Novedad entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public NovedadDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public NovedadDTO crear(NovedadDTO datos) {
        log.info("Operación crear en Novedad");
        Novedad entidad = new Novedad();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public NovedadDTO actualizar(String id, NovedadDTO datos) {
        log.info("Operación actualizar en Novedad");
        Novedad entidad = buscar(id);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Novedad");
        Novedad entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Novedad buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Novedad entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void asignar(Novedad entidad, NovedadDTO datos) {
        entidad.setTitulo(datos.getTitulo());
        entidad.setDescripcion(datos.getDescripcion());
        entidad.setTipo(datos.getTipo());
        entidad.setFecha(datos.getFecha());
        entidad.setRutaDestino(datos.getRutaDestino());
        entidad.setIdLocal(datos.getIdLocal());
    }

    private NovedadDTO convertir(Novedad entidad) {
        NovedadDTO datos = new NovedadDTO();
        datos.setId(entidad.getId());
        datos.setTitulo(entidad.getTitulo());
        datos.setDescripcion(entidad.getDescripcion());
        datos.setTipo(entidad.getTipo());
        datos.setFecha(entidad.getFecha());
        datos.setRutaDestino(entidad.getRutaDestino());
        datos.setIdLocal(entidad.getIdLocal());

        return datos;
    }
}
