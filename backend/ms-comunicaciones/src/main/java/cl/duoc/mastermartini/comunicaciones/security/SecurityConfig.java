package cl.duoc.mastermartini.comunicaciones.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Slf4j
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Value("${jwt.secret}")
    private String secreto;

    @Bean
    public SecurityFilterChain filtroDeSeguridad(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .sessionManagement(sesiones -> sesiones.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(errores -> errores
                        .authenticationEntryPoint((solicitud, respuesta, error) -> {
                            log.warn("Solicitud rechazada: autenticación requerida");
                            respuesta.setStatus(401);
                            respuesta.setContentType("application/json;charset=UTF-8");
                            respuesta.getWriter().write("{\"error\":\"Autenticación requerida\"}");
                        })
                        .accessDeniedHandler((solicitud, respuesta, error) -> {
                            log.warn("Solicitud rechazada: acceso denegado");
                            respuesta.setStatus(403);
                            respuesta.setContentType("application/json;charset=UTF-8");
                            respuesta.getWriter().write("{\"error\":\"Acceso denegado\"}");
                        }))
                .authorizeHttpRequests(autorizaciones -> autorizaciones
                        .requestMatchers("/api/v1/referencias", "/api/v1/referencias/**").authenticated()
                        .requestMatchers("/actuator/health", "/swagger-ui/**", "/swagger-ui.html", "/api-docs", "/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/novedades/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/consultas", "/api/v1/consultas/seguimiento").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/consultas/**", "/api/v1/mensajes/**", "/api/v1/notificaciones/**", "/api/v1/lecturas/**").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/v1/mensajes", "/api/v1/lecturas", "/api/v1/notificaciones").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/api/v1/lecturas/**", "/api/v1/consultas/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/lecturas/**").authenticated()
                        .anyRequest().hasAnyRole("ADMIN", "MARKETING"))
                .addFilterBefore(new JwtValidationFilter(secreto), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
