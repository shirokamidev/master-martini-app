package cl.duoc.mastermartini.comunicaciones.service;

import cl.duoc.mastermartini.comunicaciones.repository.ConsultaRepository;
import cl.duoc.mastermartini.comunicaciones.repository.LecturaRepository;
import cl.duoc.mastermartini.comunicaciones.repository.MensajeRepository;
import cl.duoc.mastermartini.comunicaciones.repository.NotificacionRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

@Service
public class ReferenciaService {

    private final ConsultaRepository consultaRepository;
    private final LecturaRepository lecturaRepository;
    private final MensajeRepository mensajeRepository;
    private final NotificacionRepository notificacionRepository;

    public ReferenciaService(
            ConsultaRepository consultaRepository,
            LecturaRepository lecturaRepository,
            MensajeRepository mensajeRepository,
            NotificacionRepository notificacionRepository
    ) {
        this.consultaRepository = consultaRepository;
        this.lecturaRepository = lecturaRepository;
        this.mensajeRepository = mensajeRepository;
        this.notificacionRepository = notificacionRepository;
    }

    public boolean existeConsulta(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && consultaRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && consultaRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        if (consultaRepository.existsByCodigo(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneLecturaPorNotificacionId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (lecturaRepository.existsByNotificacionId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneLecturaPorUsuarioId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (lecturaRepository.existsByUsuarioId(valor)) {
            return true;
        }

        return false;
    }

    public boolean tieneMensajePorConsultaId(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (mensajeRepository.existsByConsultaId(valor)) {
            return true;
        }

        return false;
    }

    public boolean existeNotificacion(String valor) {
        if (valor == null || valor.isBlank()) {
            return false;
        }

        if (ObjectId.isValid(valor) && notificacionRepository.existsById(valor)) {
            return true;
        }

        if (valor.matches("[0-9]{1,9}") && notificacionRepository.existsByIdLocal(Integer.valueOf(valor))) {
            return true;
        }

        return false;
    }
}
