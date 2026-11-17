package cl.duoc.mastermartini.contenidos.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.contenidos.dto.ContenidoDTO;
import cl.duoc.mastermartini.contenidos.model.Contenido;
import cl.duoc.mastermartini.contenidos.repository.ContenidoRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class ContenidoService {

    private final ContenidoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ContenidoService(
            ContenidoRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ContenidoDTO> listar() {
        List<Contenido> registros = repositorio.findAll();
        List<ContenidoDTO> listado = new ArrayList<>();

        for (Contenido entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public ContenidoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ContenidoDTO crear(ContenidoDTO datos) {
        log.info("Operación crear en Contenido");
        validar(datos);
        Contenido entidad = new Contenido();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ContenidoDTO actualizar(String id, ContenidoDTO datos) {
        log.info("Operación actualizar en Contenido");
        Contenido entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Contenido");
        Contenido entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Contenido buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Contenido entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(ContenidoDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Contenido entidad, ContenidoDTO datos) {
        entidad.setTipo(datos.getTipo());
        entidad.setTitulo(datos.getTitulo());
        entidad.setCategoria(datos.getCategoria());
        entidad.setDescripcion(datos.getDescripcion());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setDuracionMinutos(datos.getDuracionMinutos());
        entidad.setDificultad(datos.getDificultad());
        entidad.setImagenUri(datos.getImagenUri());
        entidad.setVideoUri(datos.getVideoUri());
        entidad.setCategoriaId(datos.getCategoriaId());
        entidad.setPublicado(datos.getPublicado());
        entidad.setAutorUsuarioId(datos.getAutorUsuarioId());
        entidad.setContenidoDetallado(datos.getContenidoDetallado());
    }

    private ContenidoDTO convertir(Contenido entidad) {
        ContenidoDTO datos = new ContenidoDTO();
        datos.setId(entidad.getId());
        datos.setTipo(entidad.getTipo());
        datos.setTitulo(entidad.getTitulo());
        datos.setCategoria(entidad.getCategoria());
        datos.setDescripcion(entidad.getDescripcion());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setDuracionMinutos(entidad.getDuracionMinutos());
        datos.setDificultad(entidad.getDificultad());
        datos.setImagenUri(entidad.getImagenUri());
        datos.setVideoUri(entidad.getVideoUri());
        datos.setCategoriaId(entidad.getCategoriaId());
        datos.setPublicado(entidad.getPublicado());
        datos.setAutorUsuarioId(entidad.getAutorUsuarioId());
        datos.setContenidoDetallado(entidad.getContenidoDetallado());

        return datos;
    }
}
