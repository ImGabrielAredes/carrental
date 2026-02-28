package com.carrentalsystem.app.security;

import com.carrentalsystem.app.model.TipoUsuario;
import com.carrentalsystem.app.model.Usuario;
import com.carrentalsystem.app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<Usuario> opt = usuarioRepository.findByEmail(email);
        Usuario usuario = opt.orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + email));

        List<GrantedAuthority> authorities = new ArrayList<>();
        if (usuario.getTipoUsuario() == TipoUsuario.ADMINISTRADOR) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        } else if (usuario.getTipoUsuario() == TipoUsuario.LOCADOR) {
            authorities.add(new SimpleGrantedAuthority("ROLE_LOCADOR"));
        } else {
            authorities.add(new SimpleGrantedAuthority("ROLE_CLIENTE"));
        }

        return User
                .withUsername(usuario.getEmail())
                .password(usuario.getSenha())
                .authorities(authorities)
                .build();
    }
}