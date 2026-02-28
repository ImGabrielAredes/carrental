package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.dto.AluguelRequestDTO;
import com.carrentalsystem.app.service.AluguelService;
import org.springframework.ui.Model;
import com.carrentalsystem.app.model.Veiculo;
import com.carrentalsystem.app.service.VeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/aluguel")
public class AluguelController {
    @Autowired
    private VeiculoService veiculoService;

    @Autowired
    private AluguelService aluguelService;

    @GetMapping("/alugarveiculo")
    public String paginaAluguel(@RequestParam("id") Long id, Model model) {
        Veiculo veiculo = veiculoService.buscarVeiculoPorId(id);
        model.addAttribute("veiculo", veiculo);
        return "alugarveiculo";
    }

    @GetMapping("/agendar-retirada")
    public String paginaAgendarRetirada(@RequestParam("id") Long id, Model model) {
        Veiculo veiculo = veiculoService.buscarVeiculoPorId(id);
        model.addAttribute("veiculo", veiculo);
        model.addAttribute("aluguelRequest", new AluguelRequestDTO(id, null, null));
        return "agendar-retirada";
    }

    @PostMapping("/finalizar")
    public String finalizarAluguel(@ModelAttribute AluguelRequestDTO dadosAluguel, RedirectAttributes redirectAttributes) {
        try {
            aluguelService.criarAluguel(dadosAluguel);
            redirectAttributes.addFlashAttribute("mensagem", "Aluguel realizado com sucesso!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
            return "redirect:/aluguel/agendar-retirada?id=" + dadosAluguel.idVeiculo();
        }
    }
}
