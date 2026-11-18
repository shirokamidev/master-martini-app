package cl.duoc.mastermartini.comunicaciones.security;

import lombok.extern.slf4j.Slf4j;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

@Slf4j
public class JwtValidationFilter extends OncePerRequestFilter {

    private final SecretKey clave;

    public JwtValidationFilter(String secreto) {
        this.clave = Keys.hmacShaKeyFor(secreto.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest solicitud, HttpServletResponse respuesta, FilterChain cadena)
            throws ServletException, IOException {
        String encabezado = solicitud.getHeader("Authorization");
        if (encabezado == null || !encabezado.startsWith("Bearer ")) {
            cadena.doFilter(solicitud, respuesta);
            return;
        }
        try {
            Claims datos = Jwts.parser()
                    .verifyWith(clave)
                    .build()
                    .parseSignedClaims(encabezado.substring(7))
                    .getPayload();
            String rol = datos.get("rol", String.class);
            String usuario = datos.getSubject();
            String usuarioId = datos.get("usuarioId", String.class);
            if (usuario == null || usuario.isBlank() || rol == null || usuarioId == null
                    || usuarioId.isBlank() || datos.getExpiration() == null
                    || !List.of("PERSONA", "EMPRESA", "ADMIN", "CHEF_INTERNO", "MARKETING").contains(rol)) {
                log.warn("JWT rechazado: token inválido o vencido");
                respuesta.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                respuesta.setContentType("application/json;charset=UTF-8");
                respuesta.getWriter().write("{\"error\":\"Token inválido o vencido\"}");
                return;
            }
            UsernamePasswordAuthenticationToken autenticacion = new UsernamePasswordAuthenticationToken(
                    usuario, encabezado, List.of(new SimpleGrantedAuthority("ROLE_" + rol)));
            autenticacion.setDetails(usuarioId);
            SecurityContextHolder.getContext().setAuthentication(autenticacion);
        } catch (JwtException | IllegalArgumentException error) {
            SecurityContextHolder.clearContext();
            log.warn("JWT rechazado: token inválido o vencido");
            respuesta.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            respuesta.setContentType("application/json;charset=UTF-8");
            respuesta.getWriter().write("{\"error\":\"Token inválido o vencido\"}");
            return;
        }
        cadena.doFilter(solicitud, respuesta);
    }
}
