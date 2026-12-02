package cl.duoc.mastermartini.comunicaciones.service;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.comunicaciones.dto.ConsultaDTO;
import cl.duoc.mastermartini.comunicaciones.model.Consulta;
import cl.duoc.mastermartini.comunicaciones.repository.ConsultaRepository;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import cl.duoc.mastermartini.comunicaciones.dto.SeguimientoConsultaDTO;
import cl.duoc.mastermartini.comunicaciones.dto.RespuestaSeguimientoDTO;
import cl.duoc.mastermartini.comunicaciones.repository.MensajeRepository;
import java.util.List;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Slf4j
@Service
public class ConsultaService {

    private final ConsultaRepository repositorio;
    private final IntegridadReferencial integridadReferencial;
    private final MensajeRepository mensajes;

    public ConsultaService(
            ConsultaRepository repositorio,
            IntegridadReferencial integridadReferencial,
            MensajeRepository mensajes
    ) {
        this.repositorio = repositorio;
        this.integridadReferencial = integridadReferencial;
        this.mensajes = mensajes;
    }

    public List<ConsultaDTO> listar() {
        List<Consulta> registros = repositorio.findAll();
        List<ConsultaDTO> listado = new ArrayList<>();

        for (Consulta entidad : registros) {
            if (puedeConsultar(entidad)) {
                listado.add(convertir(entidad));
            }
        }

        return listado;
    }

    public ConsultaDTO obtener(String id) {
        return convertir(buscar(id));
    }

    public ConsultaDTO crear(ConsultaDTO datos) {
        log.info("Operación crear en Consulta");
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion != null && autenticacion.getCredentials() instanceof String token && token.startsWith("Bearer ")) {
            datos.setCorreo(autenticacion.getName());
            datos.setUsuarioId(autenticacion.getName());
        } else {
            datos.setUsuarioId(null);
        }
        datos.setCodigo(null);
        datos.setIdLocal(null);
        if (datos.getUsuarioId() == null) {
            String codigo;
            do {
                codigo = UUID.randomUUID().toString().replace("-", "").substring(0, 24).toUpperCase(Locale.ROOT);
            } while (repositorio.existsByCodigo(codigo));
            datos.setCodigo(codigo);
        }
        datos.setEstado("Recibida");
        datos.setRespuesta(null);
        datos.setOcultaHistorial(false);
        datos.setFecha(System.currentTimeMillis());
        Consulta entidad = new Consulta();
        asignar(entidad, datos);
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public SeguimientoConsultaDTO consultarCodigo(String codigo) {
        log.info("Operación consultar código de invitado");
        Consulta consulta = repositorio.findByCodigoAndUsuarioIdIsNull(codigo.toUpperCase(Locale.ROOT))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró una consulta con ese código"));
        List<RespuestaSeguimientoDTO> respuestas = new ArrayList<>();
        for (var mensaje : mensajes.findByConsultaIdOrderByFechaAsc(consulta.getId())) {
            String nombre = mensaje.getNombreAutor();
            if (nombre == null || nombre.isBlank()) {
                nombre = "Administrador (nombre no registrado)";
            }
            respuestas.add(new RespuestaSeguimientoDTO(nombre, mensaje.getTexto(), mensaje.getFecha()));
        }
        return new SeguimientoConsultaDTO(consulta.getAsunto(), consulta.getMensaje(), consulta.getFecha(),
                consulta.getEstado(), consulta.getRespuesta(), respuestas, consulta.getActividad(),
                consulta.getPrimerNombre(), consulta.getSegundoNombre(), consulta.getPrimerApellido(),
                consulta.getSegundoApellido(), ocultarCorreo(consulta.getCorreo()), ocultarTelefono(consulta.getTelefono()),
                consulta.getRazonSocial(), consulta.getCodigoPostal(), consulta.getRegion(), consulta.getComunicaciones());
    }

    private String ocultarCorreo(String correo) {
        if (correo == null || correo.isBlank()) {
            return null;
        }
        int separador = correo.indexOf('@');
        if (separador < 1) {
            return "***";
        }
        return correo.substring(0, Math.min(2, separador)) + "***" + correo.substring(separador);
    }

    private String ocultarTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            return null;
        }
        if (telefono.length() < 7) {
            return "***";
        }
        return telefono.substring(0, 4) + "****" + telefono.substring(telefono.length() - 4);
    }

    public ConsultaDTO actualizar(String id, ConsultaDTO datos) {
        log.info("Operación actualizar en Consulta");
        Consulta entidad = buscar(id);
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        boolean personal = autenticacion != null && autenticacion.getAuthorities().stream()
                .anyMatch(autoridad -> "ROLE_ADMIN".equals(autoridad.getAuthority()));
        if (personal) {
            if ("Cerrada".equalsIgnoreCase(datos.getEstado())) {
                entidad.setEstado("Cerrada");
            } else if ("Respondida".equalsIgnoreCase(datos.getEstado()) && !"Cerrada".equalsIgnoreCase(entidad.getEstado())) {
                entidad.setEstado("Respondida");
            }
        } else {
            entidad.setOcultaHistorial(Boolean.TRUE.equals(datos.getOcultaHistorial()));
        }
        entidad = repositorio.save(entidad);

        return convertir(entidad);
    }

    public void eliminar(String id) {
        log.info("Operación eliminar en Consulta");
        Consulta entidad = buscar(id);
        integridadReferencial.validarEliminacion(entidad);
        repositorio.deleteById(id);
    }

    private Consulta buscar(String id) {
        if (!ObjectId.isValid(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID no válido");
        }
        Consulta entidad = repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro no encontrado"));
        if (!puedeConsultar(entidad)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tiene permiso para esta consulta");
        }

        return entidad;
    }

    private boolean puedeConsultar(Consulta consulta) {
        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion == null) {
            return false;
        }
        if (autenticacion.getAuthorities().stream().anyMatch(autoridad -> "ROLE_ADMIN".equals(autoridad.getAuthority()))) {
            return true;
        }
        return consulta.getUsuarioId() != null && autenticacion.getName().equalsIgnoreCase(consulta.getUsuarioId());
    }

    private void asignar(Consulta entidad, ConsultaDTO datos) {
        entidad.setCorreo(datos.getCorreo());
        entidad.setAsunto(datos.getAsunto());
        entidad.setMensaje(datos.getMensaje());
        entidad.setFecha(datos.getFecha());
        entidad.setUsuarioId(datos.getUsuarioId());
        entidad.setActividad(datos.getActividad());
        entidad.setEstado(datos.getEstado());
        entidad.setRespuesta(datos.getRespuesta());
        entidad.setOcultaHistorial(datos.getOcultaHistorial());
        entidad.setIdLocal(datos.getIdLocal());
        entidad.setCodigo(datos.getCodigo());
        entidad.setPrimerNombre(datos.getPrimerNombre());
        entidad.setSegundoNombre(datos.getSegundoNombre());
        entidad.setPrimerApellido(datos.getPrimerApellido());
        entidad.setSegundoApellido(datos.getSegundoApellido());
        entidad.setTelefono(datos.getTelefono());
        entidad.setRazonSocial(datos.getRazonSocial());
        entidad.setCodigoPostal(datos.getCodigoPostal());
        entidad.setRegion(datos.getRegion());
        entidad.setComunicaciones(datos.getComunicaciones());
    }

    private ConsultaDTO convertir(Consulta entidad) {
        ConsultaDTO datos = new ConsultaDTO();
        datos.setId(entidad.getId());
        datos.setCorreo(entidad.getCorreo());
        datos.setAsunto(entidad.getAsunto());
        datos.setMensaje(entidad.getMensaje());
        datos.setFecha(entidad.getFecha());
        datos.setUsuarioId(entidad.getUsuarioId());
        datos.setActividad(entidad.getActividad());
        datos.setEstado(entidad.getEstado());
        datos.setRespuesta(entidad.getRespuesta());
        datos.setOcultaHistorial(entidad.getOcultaHistorial());
        datos.setIdLocal(entidad.getIdLocal());
        datos.setCodigo(entidad.getCodigo());
        datos.setPrimerNombre(entidad.getPrimerNombre());
        datos.setSegundoNombre(entidad.getSegundoNombre());
        datos.setPrimerApellido(entidad.getPrimerApellido());
        datos.setSegundoApellido(entidad.getSegundoApellido());
        datos.setTelefono(entidad.getTelefono());
        datos.setRazonSocial(entidad.getRazonSocial());
        datos.setCodigoPostal(entidad.getCodigoPostal());
        datos.setRegion(entidad.getRegion());
        datos.setComunicaciones(entidad.getComunicaciones());

        return datos;
    }
}
