package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.model.Usuario;
import com.carrentalsystem.app.repository.UsuarioRepository;
import com.carrentalsystem.app.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PerfilController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/perfil")
    public String perfil(Authentication authentication, Model model) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = ((User) authentication.getPrincipal()).getUsername();
            Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow();
            model.addAttribute("usuario", usuario);
            return "perfil";
        }
        return "redirect:/login";
    }

    @GetMapping("/perfil/editar")
    public String editarPerfil(Authentication authentication, Model model) {
        String email = ((User) authentication.getPrincipal()).getUsername();
        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow();
        model.addAttribute("usuario", usuario);
        return "perfil-editar";
    }

    @PostMapping("/perfil/editar")
    public String salvarPerfil(Authentication authentication,
                               @RequestParam(required = false) String nome,
                               @RequestParam(required = false) String telefone,
                               @RequestParam(required = false) String senha,
                               Model model) {
        String email = ((User) authentication.getPrincipal()).getUsername();
        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow();

        Usuario atualizado = new Usuario();
        atualizado.setNome(nome);
        atualizado.setTelefone(telefone);
        
        if (senha != null && !senha.trim().isEmpty()) {
            atualizado.setSenha(senha);
        }

        usuarioService.atualizarUsuarioPorId(usuario.getId(), atualizado);

        model.addAttribute("usuario", usuario);
        return "redirect:/perfil";
    }

    @PostMapping("/perfil/excluir")
    public String excluirConta(Authentication authentication, HttpServletRequest request, HttpServletResponse response) {
        try {
            String email = ((User) authentication.getPrincipal()).getUsername();
            Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow();

            usuarioRepository.delete(usuario);

            SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();
            logoutHandler.logout(request, response, authentication);

            return "redirect:/?mensagem=conta_excluida";

        } catch (Exception e) {
            return "redirect:/perfil?erro=erro_ao_excluir";
        }
    }
}