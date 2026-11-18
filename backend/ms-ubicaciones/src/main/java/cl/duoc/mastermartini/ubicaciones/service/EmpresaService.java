package cl.duoc.mastermartini.ubicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.ubicaciones.dto.EmpresaDTO;
import cl.duoc.mastermartini.ubicaciones.model.Empresa;
import cl.duoc.mastermartini.ubicaciones.repository.EmpresaRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class EmpresaService {

    private final EmpresaRepository repositorio;

    public EmpresaService(EmpresaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<EmpresaDTO> listar() {
        List<Empresa> registros = repositorio.findAll();
        List<EmpresaDTO> listado = new ArrayList<>();

        for (Empresa entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public EmpresaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public EmpresaDTO crear(EmpresaDTO datos) {
        log.info("Operación crear en Empresa");
        Empresa entidad = new Empresa();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public EmpresaDTO actualizar(String id, EmpresaDTO datos) {
        log.info("Operación actualizar en Empresa");
        Empresa entidad = buscar(id);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Empresa");
        Empresa entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private Empresa buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Empresa entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void asignar(Empresa entidad, EmpresaDTO datos) {
        entidad.setNombre(datos.getNombre());
        entidad.setCorreo(datos.getCorreo());
        entidad.setRazonSocial(datos.getRazonSocial());
        entidad.setRutNumero(datos.getRutNumero());
        entidad.setRutDv(datos.getRutDv());
        entidad.setGiroComercial(datos.getGiroComercial());
        entidad.setTelefono(datos.getTelefono());
    }

    private EmpresaDTO convertir(Empresa entidad) {
        EmpresaDTO datos = new EmpresaDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());
        datos.setCorreo(entidad.getCorreo());
        datos.setRazonSocial(entidad.getRazonSocial());
        datos.setRutNumero(entidad.getRutNumero());
        datos.setRutDv(entidad.getRutDv());
        datos.setGiroComercial(entidad.getGiroComercial());
        datos.setTelefono(entidad.getTelefono());

        return datos;
    }
}
