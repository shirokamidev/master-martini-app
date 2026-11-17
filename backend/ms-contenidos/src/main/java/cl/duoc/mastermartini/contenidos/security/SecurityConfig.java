package cl.duoc.mastermartini.contenidos.security;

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
                        .requestMatchers("/api/v1/progreso-modulos/**", "/api/v1/valoraciones-contenidos/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/v1/**").permitAll()
                        .anyRequest().hasAnyRole("ADMIN", "CHEF_INTERNO"))
                .addFilterBefore(new JwtValidationFilter(secreto), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
