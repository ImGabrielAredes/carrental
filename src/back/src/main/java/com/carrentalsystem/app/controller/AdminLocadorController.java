package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.model.Usuario;
import com.carrentalsystem.app.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@PreAuthorize("hasRole('ADMIN')")
public class AdminLocadorController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/admin/locadores/{id}/editar")
    public String editarLocador(@PathVariable Long id, Model model) {
        Usuario locador = usuarioService.buscarUsuarioPorId(id).orElseThrow();
        model.addAttribute("locador", locador);
        return "editar-locador";
    }

    @PostMapping("/admin/locadores/{id}/editar")
    public String salvarLocador(@PathVariable Long id,
                                @RequestParam(required = false) String nome,
                                @RequestParam(required = false) String telefone,
                                @RequestParam(required = false) String senha) {
        Usuario atualizado = new Usuario();
        atualizado.setNome(nome);
        atualizado.setTelefone(telefone);
        atualizado.setSenha(senha);
        usuarioService.atualizarUsuarioPorId(id, atualizado);
        return "redirect:/painel-administrativo";
    }

    @GetMapping("/admin/locadores/{id}/excluir")
    public String confirmarExclusao(@PathVariable Long id, Model model) {
        Usuario locador = usuarioService.buscarUsuarioPorId(id).orElseThrow();
        model.addAttribute("locador", locador);
        return "confirm-delete";
    }

    @PostMapping("/admin/locadores/{id}/excluir")
    public String excluirLocador(@PathVariable Long id) {
        usuarioService.deletarUsuarioPorId(id);
        return "redirect:/painel-administrativo";
    }

    @RequestMapping(value = "/cadastro2", method = RequestMethod.POST)
    public String cadastroLocador(@Valid Usuario profissional, BindingResult result, org.springframework.ui.Model model) {
        if (result.hasErrors()) {
            model.addAttribute("erro", "Verifique os campos informados e tente novamente.");
            return "cadastro2";
        }
        usuarioService.cadastrarProfissional(profissional);
        model.addAttribute("mensagem", "Cadastro de locador realizado com sucesso!");
        return "cadastro2";
    }
}