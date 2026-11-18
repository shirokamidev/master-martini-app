package cl.duoc.mastermartini.ubicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.ubicaciones.dto.ComunaDTO;
import cl.duoc.mastermartini.ubicaciones.model.Comuna;
import cl.duoc.mastermartini.ubicaciones.repository.ComunaRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class ComunaService {

    private final ComunaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ComunaService(ComunaRepository repositorio, IntegridadReferencial integridadReferencial) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ComunaDTO> listar() {
        List<Comuna> registros = repositorio.findAll();
        List<ComunaDTO> listado = new ArrayList<>();

        for (Comuna entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public ComunaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ComunaDTO crear(ComunaDTO datos) {
        log.info("Operación crear en Comuna");
        validar(datos);
        Comuna entidad = new Comuna();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ComunaDTO actualizar(String id, ComunaDTO datos) {
        log.info("Operación actualizar en Comuna");
        Comuna entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Comuna");
        Comuna entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Comuna buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Comuna entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(ComunaDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Comuna entidad, ComunaDTO datos) {
        entidad.setRegionId(datos.getRegionId());
        entidad.setNombre(datos.getNombre());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setRegion(datos.getRegion());
    }

    private ComunaDTO convertir(Comuna entidad) {
        ComunaDTO datos = new ComunaDTO();
        datos.setId(entidad.getId());
        datos.setRegionId(entidad.getRegionId());
        datos.setNombre(entidad.getNombre());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setRegion(entidad.getRegion());

        return datos;
    }
}
