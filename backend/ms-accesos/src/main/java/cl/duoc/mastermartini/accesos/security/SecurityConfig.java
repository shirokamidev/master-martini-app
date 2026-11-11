package cl.duoc.mastermartini.accesos.security;

import lombok.extern.slf4j.Slf4j;
import cl.duoc.mastermartini.accesos.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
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
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            CustomUserDetailsService usuarios,
            PasswordEncoder encoder
    ) {
        DaoAuthenticationProvider proveedor = new DaoAuthenticationProvider(usuarios);
        proveedor.setPasswordEncoder(encoder);
        return new ProviderManager(proveedor);
    }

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
                        .requestMatchers(HttpMethod.POST, "/api/v1/accesos/login", "/api/v1/accesos/registro").permitAll()
                        .requestMatchers("/api/v1/cuentas", "/api/v1/cuentas/**").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .addFilterBefore(new JwtValidationFilter(secreto), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
