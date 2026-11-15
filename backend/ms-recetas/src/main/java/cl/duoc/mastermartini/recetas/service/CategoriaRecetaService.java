package cl.duoc.mastermartini.recetas.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.recetas.dto.CategoriaRecetaDTO;
import cl.duoc.mastermartini.recetas.model.CategoriaReceta;
import cl.duoc.mastermartini.recetas.repository.CategoriaRecetaRepository;
import cl.duoc.mastermartini.recetas.model.Receta;
import cl.duoc.mastermartini.recetas.repository.RecetaRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class CategoriaRecetaService {

    private final CategoriaRecetaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;
    private final RecetaRepository recetaRepository;

    public CategoriaRecetaService(
            CategoriaRecetaRepository repositorio,
            IntegridadReferencial integridadReferencial,
            RecetaRepository recetaRepository
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
        this.recetaRepository = recetaRepository;
    }

    public List<CategoriaRecetaDTO> listar() {
        List<CategoriaReceta> registros = repositorio.findAll();
        List<CategoriaRecetaDTO> listado = new ArrayList<>();

        for (CategoriaReceta entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public CategoriaRecetaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public CategoriaRecetaDTO crear(CategoriaRecetaDTO datos) {
        log.info("Operación crear en CategoriaReceta");
        CategoriaReceta entidad = new CategoriaReceta();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public CategoriaRecetaDTO actualizar(String id, CategoriaRecetaDTO datos) {
        log.info("Operación actualizar en CategoriaReceta");
        CategoriaReceta entidad = buscar(id);
        String nombreAnterior = entidad.getNombre();
        asignar(entidad, datos);
        CategoriaReceta guardada = repositorio.save(entidad);

        if (!Objects.equals(nombreAnterior, guardada.getNombre())) {
            List<Receta> registros = recetaRepository.findAllByCategoriaId(id);

            for (Receta registro : registros) {
                registro.setCategoria(guardada.getNombre());
            }

            recetaRepository.saveAll(registros);
        }

        return convertir(guardada);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en CategoriaReceta");
        CategoriaReceta entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private CategoriaReceta buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        CategoriaReceta entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void asignar(CategoriaReceta entidad, CategoriaRecetaDTO datos) {
        entidad.setNombre(datos.getNombre());
        entidad.setCreadaPorUsuarioId(datos.getCreadaPorUsuarioId());
    }

    private CategoriaRecetaDTO convertir(CategoriaReceta entidad) {
        CategoriaRecetaDTO datos = new CategoriaRecetaDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());
        datos.setCreadaPorUsuarioId(entidad.getCreadaPorUsuarioId());

        return datos;
    }
}
