package cl.duoc.mastermartini.contenidos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.contenidos.dto.CategoriaContenidoDTO;
import cl.duoc.mastermartini.contenidos.model.CategoriaContenido;
import cl.duoc.mastermartini.contenidos.repository.CategoriaContenidoRepository;
import cl.duoc.mastermartini.contenidos.model.Contenido;
import cl.duoc.mastermartini.contenidos.repository.ContenidoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class CategoriaContenidoService {

    private final CategoriaContenidoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;
    private final ContenidoRepository contenidoRepository;

    public CategoriaContenidoService(
            CategoriaContenidoRepository repositorio,
            IntegridadReferencial integridadReferencial,
            ContenidoRepository contenidoRepository
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
        this.contenidoRepository = contenidoRepository;
    }

    public List<CategoriaContenidoDTO> listar() {
        List<CategoriaContenido> registros = repositorio.findAll();
        List<CategoriaContenidoDTO> listado = new ArrayList<>();

        for (CategoriaContenido entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public CategoriaContenidoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public CategoriaContenidoDTO crear(CategoriaContenidoDTO datos) {
        log.info("Operación crear en CategoriaContenido");
        CategoriaContenido entidad = new CategoriaContenido();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public CategoriaContenidoDTO actualizar(String id, CategoriaContenidoDTO datos) {
        log.info("Operación actualizar en CategoriaContenido");
        CategoriaContenido entidad = buscar(id);
        String nombreAnterior = entidad.getNombre();
        asignar(entidad, datos);
        CategoriaContenido guardada = repositorio.save(entidad);

        if (!Objects.equals(nombreAnterior, guardada.getNombre())) {
            List<Contenido> registros = contenidoRepository.findAllByCategoriaId(id);

            for (Contenido registro : registros) {
                registro.setCategoria(guardada.getNombre());
            }

            contenidoRepository.saveAll(registros);
        }

        return convertir(guardada);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en CategoriaContenido");
        CategoriaContenido entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private CategoriaContenido buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        CategoriaContenido entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void asignar(CategoriaContenido entidad, CategoriaContenidoDTO datos) {
        entidad.setNombre(datos.getNombre());
        entidad.setTipo(datos.getTipo());
    }

    private CategoriaContenidoDTO convertir(CategoriaContenido entidad) {
        CategoriaContenidoDTO datos = new CategoriaContenidoDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());
        datos.setTipo(entidad.getTipo());

        return datos;
    }
}
