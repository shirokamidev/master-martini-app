package cl.duoc.mastermartini.ubicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.ubicaciones.dto.RegionDTO;
import cl.duoc.mastermartini.ubicaciones.model.Region;
import cl.duoc.mastermartini.ubicaciones.repository.RegionRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class RegionService {

    private final RegionRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public RegionService(RegionRepository repositorio, IntegridadReferencial integridadReferencial) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<RegionDTO> listar() {
        List<Region> registros = repositorio.findAll();
        List<RegionDTO> listado = new ArrayList<>();

        for (Region entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public RegionDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public RegionDTO crear(RegionDTO datos) {
        log.info("Operación crear en Region");
        Region entidad = new Region();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public RegionDTO actualizar(String id, RegionDTO datos) {
        log.info("Operación actualizar en Region");
        Region entidad = buscar(id);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Region");
        Region entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Region buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Region entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void asignar(Region entidad, RegionDTO datos) {
        entidad.setNombre(datos.getNombre());
        entidad.setIdLocal(datos.getIdLocal());
    }

    private RegionDTO convertir(Region entidad) {
        RegionDTO datos = new RegionDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());
        datos.setIdLocal(entidad.getIdLocal());

        return datos;
    }
}
