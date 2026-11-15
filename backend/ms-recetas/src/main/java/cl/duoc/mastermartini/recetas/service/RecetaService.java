package cl.duoc.mastermartini.recetas.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.recetas.dto.RecetaDTO;
import cl.duoc.mastermartini.recetas.model.CategoriaReceta;
import cl.duoc.mastermartini.recetas.model.Receta;
import cl.duoc.mastermartini.recetas.repository.CategoriaRecetaRepository;
import cl.duoc.mastermartini.recetas.repository.RecetaRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class RecetaService {

    private final RecetaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;
    private final CategoriaRecetaRepository categorias;

    public RecetaService(
            RecetaRepository repositorio,
            IntegridadReferencial integridadReferencial,
            CategoriaRecetaRepository categorias
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
        this.categorias = categorias;
    }

    public List<RecetaDTO> listar() {
        List<Receta> registros = repositorio.findAll();
        List<RecetaDTO> listado = new ArrayList<>();

        for (Receta entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public RecetaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public RecetaDTO crear(RecetaDTO datos) {
        log.info("Operación crear en Receta");
        validar(datos);
        Receta entidad = new Receta();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public RecetaDTO actualizar(String id, RecetaDTO datos) {
        log.info("Operación actualizar en Receta");
        Receta entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Receta");
        Receta entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Receta buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Receta entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(RecetaDTO datos) {
        if (datos.getCategoriaId() == null) {
            CategoriaReceta categoria = categorias.findByNombre(datos.getCategoria()).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La categoría indicada no existe"));
            datos.setCategoriaId(categoria.getId());
        } else {
            CategoriaReceta categoria = categorias.findById(datos.getCategoriaId()).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La categoría indicada no existe"));
            datos.setCategoria(categoria.getNombre());
        }
        integridadReferencial.validar(datos);
    }

    private void asignar(Receta entidad, RecetaDTO datos) {
        entidad.setTitulo(datos.getTitulo());
        entidad.setCategoria(datos.getCategoria());
        entidad.setIngredientes(datos.getIngredientes());
        entidad.setPasoAPaso(datos.getPasoAPaso());
        entidad.setDuracionMinutos(datos.getDuracionMinutos());
        entidad.setDificultad(datos.getDificultad());
        entidad.setProductoEstrella(datos.getProductoEstrella());
        entidad.setDescripcion(datos.getDescripcion());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setCategoriaId(datos.getCategoriaId());
        entidad.setRendimientoPorciones(datos.getRendimientoPorciones());
        entidad.setAutorUsuarioId(datos.getAutorUsuarioId());
        entidad.setImagenUri(datos.getImagenUri());
        entidad.setVideoUri(datos.getVideoUri());
        entidad.setFechaPublicacion(datos.getFechaPublicacion());
    }

    private RecetaDTO convertir(Receta entidad) {
        RecetaDTO datos = new RecetaDTO();
        datos.setId(entidad.getId());
        datos.setTitulo(entidad.getTitulo());
        datos.setCategoria(entidad.getCategoria());
        datos.setIngredientes(entidad.getIngredientes());
        datos.setPasoAPaso(entidad.getPasoAPaso());
        datos.setDuracionMinutos(entidad.getDuracionMinutos());
        datos.setDificultad(entidad.getDificultad());
        datos.setProductoEstrella(entidad.getProductoEstrella());
        datos.setDescripcion(entidad.getDescripcion());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setCategoriaId(entidad.getCategoriaId());
        datos.setRendimientoPorciones(entidad.getRendimientoPorciones());
        datos.setAutorUsuarioId(entidad.getAutorUsuarioId());
        datos.setImagenUri(entidad.getImagenUri());
        datos.setVideoUri(entidad.getVideoUri());
        datos.setFechaPublicacion(entidad.getFechaPublicacion());

        return datos;
    }
}
