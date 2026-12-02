package cl.duoc.mastermartini.accesos.service;

import cl.duoc.mastermartini.accesos.model.Cuenta;
import cl.duoc.mastermartini.accesos.repository.CuentaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final CuentaRepository repositorio;

    public CustomUserDetailsService(CuentaRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) {
        Cuenta cuenta = repositorio.findByCorreoIgnoreCase(correo).orElseThrow(() ->
                new UsernameNotFoundException("Credenciales incorrectas"));
        return User.withUsername(cuenta.getCorreo())
                .password(cuenta.getClaveHash())
                .roles(cuenta.getRol())
                .disabled(!cuenta.isActiva())
                .build();
    }
}
