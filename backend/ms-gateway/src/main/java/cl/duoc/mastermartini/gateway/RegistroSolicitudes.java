package cl.duoc.mastermartini.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;

@Configuration
public class RegistroSolicitudes {

    private static final Logger log = LoggerFactory.getLogger(RegistroSolicitudes.class);

    @Bean
    public GlobalFilter registrarSolicitudes() {
        return (intercambio, cadena) -> {
            Route ruta = intercambio.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
            String servicio = ruta == null ? "desconocido" : ruta.getId();
            log.info("Solicitud {} dirigida a {}", intercambio.getRequest().getMethod(), servicio);
            return cadena.filter(intercambio)
                    .doOnError(error -> log.warn("No se pudo completar la solicitud a {}", servicio));
        };
    }
}
