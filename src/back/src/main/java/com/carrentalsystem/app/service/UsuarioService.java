package com.carrentalsystem.app.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.carrentalsystem.app.model.TipoUsuario;
import com.carrentalsystem.app.model.Usuario;
import com.carrentalsystem.app.repository.UsuarioRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;


@AllArgsConstructor
@Service
public class UsuarioService{

    @Autowired
    private final UsuarioRepository usuariorepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario login(String email, String senha) {
        Usuario usuario = usuariorepository.findByEmailAndSenha(email, senha); // Exemplo
        return usuario;
    }

    public Usuario cadastrarCliente(Usuario usuario){
        usuario.setTipoUsuario(TipoUsuario.CLIENTE);
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuariorepository.save(usuario);
    }


    public Usuario cadastrarProfissional(Usuario usuario){
        usuario.setTipoUsuario(usuario.getTipoUsuario());
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuariorepository.save(usuario);
    }




public Usuario atualizarLocadorPorId(Long id, Usuario usuarioAtualizado, Usuario usuarioAutenticado){

        if (usuarioAutenticado.getTipoUsuario() != TipoUsuario.ADMINISTRADOR) {
        throw new SecurityException("Apenas administradores podem atualizar locadores.");
        }

        Usuario usuario = usuariorepository.findById(id).orElseThrow(() -> new IllegalArgumentException(String.format("Usuario não Encontrado com o ID %s", id)));
        
        if (usuarioAtualizado.getNome() != null)
            usuario.setNome(usuarioAtualizado.getNome());
        if (usuarioAtualizado.getEmail() != null)
            usuario.setEmail(usuarioAtualizado.getEmail());
        if (usuarioAtualizado.getSenha() != null && !usuarioAtualizado.getSenha().isBlank())
            usuario.setSenha(passwordEncoder.encode(usuarioAtualizado.getSenha()));
        if (usuarioAtualizado.getTelefone() != null)
            usuario.setTelefone(usuarioAtualizado.getTelefone());

        return usuariorepository.save(usuario);
    }

    public List<Usuario> listarUsuarios(){
        return (List<Usuario>) usuariorepository.findAll();
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id){
            return usuariorepository.findById(id);
    }

    @Transactional
    public void deletarUsuarioPorId(Long id){
        usuariorepository.deleteById(id);
    }

    public Usuario atualizarUsuarioPorId(Long id, Usuario usuarioAtualizado){
        Usuario usuario = usuariorepository.findById(id).orElseThrow(() -> new IllegalArgumentException(String.format("Usuario não Encontrado com o ID %s", id)));
        
        if (usuarioAtualizado.getNome() != null)
            usuario.setNome(usuarioAtualizado.getNome());
        if (usuarioAtualizado.getEmail() != null)
            usuario.setEmail(usuarioAtualizado.getEmail());
        if (usuarioAtualizado.getSenha() != null && !usuarioAtualizado.getSenha().isBlank())
            usuario.setSenha(passwordEncoder.encode(usuarioAtualizado.getSenha()));
        if (usuarioAtualizado.getTelefone() != null)
            usuario.setTelefone(usuarioAtualizado.getTelefone());

        return usuariorepository.save(usuario);
    }

    


}