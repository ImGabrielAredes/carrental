package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.model.Usuario;
import com.carrentalsystem.app.service.UsuarioService;
import com.carrentalsystem.app.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.beans.PropertyEditorSupport;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private VeiculoService veiculoService;

    // Este @InitBinder garante que os dados do formulário sejam limpos antes de serem processados:
    // 1. Remove espaços em branco de todas as Strings (e "   " vira null).
    // 2. Remove máscaras (pontos, hífens, etc.) dos campos 'cpf' e 'telefone'.
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, new StringTrimmerEditor(true));
        PropertyEditorSupport digitsOnlyEditor = new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                setValue(text == null ? null : text.replaceAll("\\D+", ""));
            }
        };
        binder.registerCustomEditor(String.class, "cpf", digitsOnlyEditor);
        binder.registerCustomEditor(String.class, "telefone", digitsOnlyEditor);
    }

    // O POST de login é tratado pelo Spring Security (formLogin)

    @RequestMapping(value = "/cadastro1", method = RequestMethod.POST)
    public String cadastroCliente(@Valid Usuario cliente, BindingResult result, RedirectAttributes redirectAttributes, org.springframework.ui.Model model) {

        // Se a validação (@Valid) encontrar erros, volta para a página de cadastro
        if (result.hasErrors()) {
            // Mantém valores submetidos e exibe mensagens de erro no formulário
            model.addAttribute("usuario", cliente);
            return "cadastro1";
        }

        // Se estiver tudo OK, chama o serviço para salvar o cliente
        usuarioService.cadastrarCliente(cliente);

        // Adiciona uma mensagem de sucesso que aparecerá na próxima página (login)
        redirectAttributes.addFlashAttribute("mensagem", "Cadastro realizado com sucesso! Faça o login.");

        // Redireciona o usuário para a página de login
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/cadastro-cliente")
    public String cadastro(org.springframework.ui.Model model) {
        model.addAttribute("usuario", new Usuario());
        return "cadastro1";
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("veiculos", veiculoService.listarVeiculos());
        return "home";
    }
}
