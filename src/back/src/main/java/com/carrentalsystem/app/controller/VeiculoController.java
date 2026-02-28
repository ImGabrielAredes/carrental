package com.carrentalsystem.app.controller;
import com.carrentalsystem.app.model.Veiculo;
import com.carrentalsystem.app.service.VeiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class VeiculoController {

    @Autowired
    private VeiculoService veiculoService;

    @GetMapping("/admin/veiculos/consultar")
    public ResponseEntity<List<Veiculo>> buscarTodosVeiculos(){
        List <Veiculo> veiculos = veiculoService.listarVeiculos();
        return new ResponseEntity<>(veiculos, HttpStatus.OK);
    }

    @GetMapping("/admin/veiculos/consultar/{id}")
    public ResponseEntity<Veiculo> buscarVeiculoPorId(@PathVariable Long id){
        Veiculo veiculo = veiculoService.buscarVeiculoPorId(id);
        return new ResponseEntity<>(veiculo, HttpStatus.OK);
    }

    @PutMapping("/admin/veiculos/editar/{id}")
    public ResponseEntity<Veiculo> editarVeiculo(@PathVariable Long id, @RequestBody Veiculo veiculoAtualizado){
        Veiculo veiculo = veiculoService.editarVeiculoPorId(id, veiculoAtualizado);
        return new ResponseEntity<>(veiculo, HttpStatus.OK);
    }

    @PostMapping("/admin/veiculos/cadastrar")
    public ResponseEntity<Veiculo> cadastrarVeiculo(@Valid @RequestBody Veiculo veiculo){
        Veiculo novoVeiculo = veiculoService.cadastrarVeiculo(veiculo);
        return new ResponseEntity<>(novoVeiculo, HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/veiculos/excluir/{id}")
    public ResponseEntity<Void> deletarVeiculoPorId(@PathVariable Long id){
         veiculoService.deletarVeiculoPorId(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
