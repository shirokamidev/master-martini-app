package cl.duoc.mastermartini.ubicaciones.service;

import cl.duoc.mastermartini.ubicaciones.repository.ComunaRepository;
import cl.duoc.mastermartini.ubicaciones.repository.PuntoVentaRepository;
import cl.duoc.mastermartini.ubicaciones.repository.RegionRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

@Service
public class ReferenciaService {

    private final ComunaRepository comunaRepository;
    private final PuntoVentaRepository puntoVentaRepository;
    private final RegionRepository regionRepository;

    public ReferenciaService(
            ComunaRepository comunaRepository,
            PuntoVentaRepository puntoVentaRepository,
            RegionRepository regionRepository
    ) {
        this.comunaRepository = comunaRepository;
        this.puntoVentaRepository = puntoVentaRepository;
        this.regionRepository = regionRepository;
    }

    public boolean tieneComunaPorRegionId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (valor.matches("[0-9]{1,9}") && comunaRepository.existsByRegionId(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }

    public boolean tienePuntoVentaPorEmpresaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (puntoVentaRepository.existsByEmpresaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existePuntoVenta(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && puntoVentaRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && puntoVentaRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }

    public boolean existeRegion(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && regionRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && regionRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }
}
