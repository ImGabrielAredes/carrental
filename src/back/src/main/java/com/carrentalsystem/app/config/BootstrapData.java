package com.carrentalsystem.app.config;

import com.carrentalsystem.app.model.TipoUsuario;
import com.carrentalsystem.app.model.Usuario;
import com.carrentalsystem.app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.boot.context.event.ApplicationReadyEvent;

@Component
public class BootstrapData {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @EventListener(ApplicationReadyEvent.class)
    public void ensureDefaultAdmin() {
        long admins = usuarioRepository.countByTipoUsuario(TipoUsuario.ADMINISTRADOR);
        if (admins == 0) {
            Usuario admin = new Usuario();
            admin.setNome("Administrador");
            admin.setEmail("admin@gmail.com");
            admin.setCpf("00000000000");
            admin.setTelefone("00000000000");
            admin.setSenha(passwordEncoder.encode("Admin123"));
            admin.setTipoUsuario(TipoUsuario.ADMINISTRADOR);
            usuarioRepository.save(admin);
        }
    }
}