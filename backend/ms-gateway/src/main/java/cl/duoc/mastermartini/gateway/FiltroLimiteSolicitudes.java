package cl.duoc.mastermartini.gateway;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class FiltroLimiteSolicitudes implements WebFilter {

    private final LimiteSolicitudes limites = new LimiteSolicitudes(10000);

    @Override
    public Mono<Void> filter(ServerWebExchange intercambio, WebFilterChain cadena) {
        String ruta = intercambio.getRequest().getURI().getPath();
        if (!ruta.startsWith("/api/")) {
            return cadena.filter(intercambio);
        }
        InetSocketAddress remota = intercambio.getRequest().getRemoteAddress();
        String ip = remota == null || remota.getAddress() == null
                ? "desconocida" : remota.getAddress().getHostAddress();
        long ahora = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
        long espera = 10;
        boolean permitido = limites.permitir("general:" + ip, 240, 10000, ahora);
        if (permitido && HttpMethod.POST.equals(intercambio.getRequest().getMethod())) {
            String grupo = null;
            int maximo = 0;
            String normalizada = ruta.replaceAll("/+$", "");
            switch (normalizada) {
                case "/api/v1/accesos/login" -> { grupo = "login"; maximo = 10; }
                case "/api/v1/accesos/registro" -> { grupo = "registro"; maximo = 5; }
                case "/api/v1/consultas/seguimiento" -> { grupo = "seguimiento"; maximo = 15; }
                case "/api/v1/consultas" -> { grupo = "contacto"; maximo = 8; }
                case "/api/v1/archivos" -> { grupo = "archivos"; maximo = 20; }
                default -> { }
            }
            if (grupo != null) {
                permitido = limites.permitir(grupo + ":" + ip, maximo, 60000, ahora);
                espera = 60;
            }
        }
        if (permitido) {
            permitido = limites.permitir("global", 600, 10000, ahora);
            espera = 10;
        }
        if (permitido) {
            return cadena.filter(intercambio);
        }
        var respuesta = intercambio.getResponse();
        respuesta.setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
        respuesta.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        respuesta.getHeaders().set("Retry-After", Long.toString(espera));
        respuesta.getHeaders().setCacheControl("no-store");
        byte[] cuerpo = "{\"error\":\"Demasiados intentos. Inténtalo nuevamente más tarde.\"}"
                .getBytes(StandardCharsets.UTF_8);
        return respuesta.writeWith(Mono.just(respuesta.bufferFactory().wrap(cuerpo)));
    }
}
