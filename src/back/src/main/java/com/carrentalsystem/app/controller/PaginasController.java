package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.model.StatusVeiculo;
import com.carrentalsystem.app.model.Veiculo;
import com.carrentalsystem.app.service.VeiculoService;
import com.carrentalsystem.app.service.ImagemVeiculoService;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PaginasController {

    @Autowired
    private VeiculoService veiculoService;

    @Autowired
    private ImagemVeiculoService imagemService;

    @GetMapping("/addveiculo")
    public String addVeiculo(Model model){
        model.addAttribute("veiculo", new Veiculo());
        model.addAttribute("statusOptions", StatusVeiculo.values());
        return "addveiculo";
    }

    

    @GetMapping("/alugarveiculo")
    public String alugarVeiculo(@RequestParam("id") Long id, Model model){
        Veiculo veiculo = veiculoService.buscarVeiculoPorId(id);
        model.addAttribute("veiculo", veiculo);
        return "alugarveiculo";
    }

    @GetMapping("/detalhes-veiculo")
    public String detalhesVeiculo(@RequestParam(value = "id", required = false) Long id,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        if (id == null) {
            redirectAttributes.addFlashAttribute("erro", "Selecione um veículo para visualizar detalhes.");
            return "redirect:/painel-administrativo";
        }
        try {
            Veiculo veiculo = veiculoService.buscarVeiculoPorId(id);
            model.addAttribute("veiculo", veiculo);
            return "detalhes-veiculo";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("erro", ex.getMessage());
            return "redirect:/painel-administrativo";
        }
    }

    @GetMapping("/cadastro2")
    public String cadastro2(){
        return "cadastro2";
    }

    @GetMapping("/contratos-pendentes")
    public String contratosPendentes(){
        return "contratos-pendentes";
    }

    @GetMapping("/editveiculo")
    public String editVeiculo(@RequestParam(value = "id", required = false) Long id,
                              Model model,
                              RedirectAttributes redirectAttributes){
        if (id == null) {
            redirectAttributes.addFlashAttribute("erro", "Selecione um veículo para editar.");
            return "redirect:/painel-administrativo";
        }
        try {
            Veiculo veiculo = veiculoService.buscarVeiculoPorId(id);
            model.addAttribute("veiculo", veiculo);
            model.addAttribute("statusOptions", StatusVeiculo.values());
            return "editveiculo";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("erro", ex.getMessage());
            return "redirect:/painel-administrativo";
        }
    }


    @GetMapping("/finalizar-contrato")
    public String finalizarContrato(){
        return "finalizar-contrato";
    }

    @GetMapping("/pagamento")
    public String pagamento(){
        return "pagamento";
    }

    @GetMapping("/visualizar-finalizados")
    public String visualizarFinalizados(){
        return "visualizar-finalizados";
    }

    @GetMapping("/painel-administrativo")
    public String painelAdministrativo(Model model){
        model.addAttribute("veiculos", veiculoService.listarVeiculos());
        return "painel-administrativo";
    }

    @PostMapping("/salvar-veiculo")
    public String salvarVeiculo(Veiculo veiculo,
                                @RequestParam(value = "imagem", required = false) MultipartFile imagem,
                                RedirectAttributes redirectAttributes){
        Veiculo novo = veiculoService.cadastrarVeiculo(veiculo);
        if (imagem != null && !imagem.isEmpty()) {
            try {
                imagemService.salvar(novo.getId(), imagem);
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("erro", "Veículo salvo, mas houve falha ao salvar a imagem.");
            }
        }
        redirectAttributes.addFlashAttribute("mensagem","Veículo cadastrado com sucesso!");
        return "redirect:/painel-administrativo";
    }

    @PostMapping("/atualizar-veiculo")
    public String atualizarVeiculo(@RequestParam("id") Long id, Veiculo veiculoAtualizado, RedirectAttributes redirectAttributes){
        veiculoService.editarVeiculoPorId(id, veiculoAtualizado);
        redirectAttributes.addFlashAttribute("mensagem","Veículo atualizado com sucesso!");
        return "redirect:/painel-administrativo";
    }

    @PostMapping("/excluir-veiculo")
    public String excluirVeiculo(@RequestParam("id") Long id, RedirectAttributes redirectAttributes){
        veiculoService.deletarVeiculoPorId(id);
        redirectAttributes.addFlashAttribute("mensagem","Veículo excluído com sucesso!");
        return "redirect:/painel-administrativo";
    }

    @GetMapping("/visualizar-detalhes-contrato")
    public String visualizarDetalhesContrato(){
        return "visualizar-detalhes-contrato";
    }

    @GetMapping("/visualizar-ativos")
    public String visualizarAtivos(){
        return "visualizar-ativos";
    }

}
