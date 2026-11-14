package cl.duoc.mastermartini.catalogo.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.catalogo.dto.ProductoDTO;
import cl.duoc.mastermartini.catalogo.model.Producto;
import cl.duoc.mastermartini.catalogo.repository.ProductoRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class ProductoService {

    private final ProductoRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ProductoService(
            ProductoRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ProductoDTO> listar() {
        List<Producto> registros = repositorio.findAll();
        List<ProductoDTO> listado = new ArrayList<>();

        for (Producto entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public ProductoDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ProductoDTO crear(ProductoDTO datos) {
        log.info("Operación crear en Producto");
        validar(datos);
        Producto entidad = new Producto();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ProductoDTO actualizar(String id, ProductoDTO datos) {
        log.info("Operación actualizar en Producto");
        Producto entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Producto");
        Producto entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Producto buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Producto entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(ProductoDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(Producto entidad, ProductoDTO datos) {
        entidad.setNombre(datos.getNombre());
        entidad.setSku(datos.getSku());
        entidad.setLinea(datos.getLinea());
        entidad.setCodigoBarras(datos.getCodigoBarras());
        entidad.setDescripcion(datos.getDescripcion());
        entidad.setFormato(datos.getFormato());
        entidad.setPuntoFusion(datos.getPuntoFusion());
        entidad.setFluidez(datos.getFluidez());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setValoracionBase(datos.getValoracionBase());
        entidad.setVotosBase(datos.getVotosBase());
        entidad.setImagenUri(datos.getImagenUri());
        entidad.setCategoriaId(datos.getCategoriaId());
    }

    private ProductoDTO convertir(Producto entidad) {
        ProductoDTO datos = new ProductoDTO();
        datos.setId(entidad.getId());
        datos.setNombre(entidad.getNombre());
        datos.setSku(entidad.getSku());
        datos.setLinea(entidad.getLinea());
        datos.setCodigoBarras(entidad.getCodigoBarras());
        datos.setDescripcion(entidad.getDescripcion());
        datos.setFormato(entidad.getFormato());
        datos.setPuntoFusion(entidad.getPuntoFusion());
        datos.setFluidez(entidad.getFluidez());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setValoracionBase(entidad.getValoracionBase());
        datos.setVotosBase(entidad.getVotosBase());
        datos.setImagenUri(entidad.getImagenUri());
        datos.setCategoriaId(entidad.getCategoriaId());

        return datos;
    }
}
