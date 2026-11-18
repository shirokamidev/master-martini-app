package cl.duoc.mastermartini.ubicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.ubicaciones.dto.PuntoVentaDTO;
import cl.duoc.mastermartini.ubicaciones.model.PuntoVenta;
import cl.duoc.mastermartini.ubicaciones.repository.PuntoVentaRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class PuntoVentaService {

    private final PuntoVentaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public PuntoVentaService(
            PuntoVentaRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<PuntoVentaDTO> listar() {
        List<PuntoVenta> registros = repositorio.findAll();
        List<PuntoVentaDTO> listado = new ArrayList<>();

        for (PuntoVenta entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public PuntoVentaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public PuntoVentaDTO crear(PuntoVentaDTO datos) {
        log.info("Operación crear en PuntoVenta");
        validar(datos);
        PuntoVenta entidad = new PuntoVenta();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public PuntoVentaDTO actualizar(String id, PuntoVentaDTO datos) {
        log.info("Operación actualizar en PuntoVenta");
        PuntoVenta entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en PuntoVenta");
        PuntoVenta entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private PuntoVenta buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        PuntoVenta entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(PuntoVentaDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(PuntoVenta entidad, PuntoVentaDTO datos) {
        entidad.setNombre(datos.getNombre());
        entidad.setDireccion(datos.getDireccion());
        entidad.setLatitud(datos.getLatitud());
        entidad.setLongitud(datos.getLongitud());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setEmpresaId(datos.getEmpresaId());
        entidad.setComuna(datos.getComuna());
        entidad.setComunaId(datos.getComunaId());
        entidad.setTelefono(datos.getTelefono());
    }

    private PuntoVentaDTO convertir(PuntoVenta entidad) {
        PuntoVentaDTO datos = new PuntoVentaDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());
        datos.setDireccion(entidad.getDireccion());
        datos.setLatitud(entidad.getLatitud());
        datos.setLongitud(entidad.getLongitud());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setEmpresaId(entidad.getEmpresaId());
        datos.setComuna(entidad.getComuna());
        datos.setComunaId(entidad.getComunaId());
        datos.setTelefono(entidad.getTelefono());

        return datos;
    }
}
