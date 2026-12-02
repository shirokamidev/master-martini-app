package cl.duoc.mastermartini.catalogo.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.catalogo.dto.ProductoEmpresaDTO;
import cl.duoc.mastermartini.catalogo.model.ProductoEmpresa;
import cl.duoc.mastermartini.catalogo.repository.ProductoEmpresaRepository;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class ProductoEmpresaService {

    private final ProductoEmpresaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;

    public ProductoEmpresaService(
            ProductoEmpresaRepository repositorio,
            IntegridadReferencial integridadReferencial
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
    }

    public List<ProductoEmpresaDTO> listar() {
        List<ProductoEmpresa> registros = repositorio.findAll();
        List<ProductoEmpresaDTO> listado = new ArrayList<>();

        for (ProductoEmpresa entidad : registros) {
            listado.add(convertir(entidad));
        }

        return listado;
    }

    public ProductoEmpresaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ProductoEmpresaDTO crear(ProductoEmpresaDTO datos) {
        log.info("Operación crear en ProductoEmpresa");
        validar(datos);
        ProductoEmpresa entidad = new ProductoEmpresa();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public ProductoEmpresaDTO actualizar(String id, ProductoEmpresaDTO datos) {
        log.info("Operación actualizar en ProductoEmpresa");
        ProductoEmpresa entidad = buscar(id);
        validar(datos);
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en ProductoEmpresa");
        ProductoEmpresa entidad = buscar(id);

        repositorio.deleteById(id);
    }

    private ProductoEmpresa buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        ProductoEmpresa entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));

        return entidad;
    }

    private void validar(ProductoEmpresaDTO datos) {
        integridadReferencial.validar(datos);
    }

    private void asignar(ProductoEmpresa entidad, ProductoEmpresaDTO datos) {
        entidad.setEmpresaId(datos.getEmpresaId());
        entidad.setProductoId(datos.getProductoId());
        entidad.setEmpresaCorreo(datos.getEmpresaCorreo());
        entidad.setProductoSku(datos.getProductoSku());
        entidad.setPrecioReferencial(datos.getPrecioReferencial());
        entidad.setObservaciones(datos.getObservaciones());
    }

    private ProductoEmpresaDTO convertir(ProductoEmpresa entidad) {
        ProductoEmpresaDTO datos = new ProductoEmpresaDTO();
        datos.setId(entidad.getId());
        datos.setEmpresaId(entidad.getEmpresaId());
        datos.setProductoId(entidad.getProductoId());
        datos.setEmpresaCorreo(entidad.getEmpresaCorreo());
        datos.setProductoSku(entidad.getProductoSku());
        datos.setPrecioReferencial(entidad.getPrecioReferencial());
        datos.setObservaciones(entidad.getObservaciones());

        return datos;
    }
}
