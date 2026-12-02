package cl.duoc.mastermartini.catalogo.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.catalogo.dto.CategoriaProductoDTO;
import cl.duoc.mastermartini.catalogo.model.CategoriaProducto;
import cl.duoc.mastermartini.catalogo.repository.CategoriaProductoRepository;
import cl.duoc.mastermartini.catalogo.model.Producto;
import cl.duoc.mastermartini.catalogo.repository.ProductoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class CategoriaProductoService {

    private final CategoriaProductoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;
    private final ProductoRepository productoRepository;

    public CategoriaProductoService(
            CategoriaProductoRepository repositorio,
            IntegridadReferencial integridadReferencial,
            ProductoRepository productoRepository
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
        this.productoRepository = productoRepository;
    }

    public List<CategoriaProductoDTO> listar() {
        List<CategoriaProducto> registros = repositorio.findAll();
        List<CategoriaProductoDTO> listado = new ArrayList<>();

        for (CategoriaProducto entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public CategoriaProductoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public CategoriaProductoDTO crear(CategoriaProductoDTO datos) {
        log.info("Operación crear en CategoriaProducto");
        CategoriaProducto entidad = new CategoriaProducto();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public CategoriaProductoDTO actualizar(String id, CategoriaProductoDTO datos) {
        log.info("Operación actualizar en CategoriaProducto");
        CategoriaProducto entidad = buscar(id);
        String nombreAnterior = entidad.getNombre();
        asignar(entidad, datos);
        CategoriaProducto guardada = repositorio.save(entidad);

        if (!Objects.equals(nombreAnterior, guardada.getNombre())) {
            List<Producto> registros = productoRepository.findAllByCategoriaId(id);

            for (Producto registro : registros) {
                registro.setLinea(guardada.getNombre());
            }

            productoRepository.saveAll(registros);
        }

        return convertir(guardada);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en CategoriaProducto");
        CategoriaProducto entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private CategoriaProducto buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        CategoriaProducto entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void asignar(CategoriaProducto entidad, CategoriaProductoDTO datos) {
        entidad.setNombre(datos.getNombre());
    }

    private CategoriaProductoDTO convertir(CategoriaProducto entidad) {
        CategoriaProductoDTO datos = new CategoriaProductoDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());

        return datos;
    }
}
