package com.carrentalsystem.app.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.carrentalsystem.app.model.Veiculo;
import com.carrentalsystem.app.model.StatusVeiculo; 
import com.carrentalsystem.app.repository.VeiculoRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor 
@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    public List<Veiculo> listarVeiculos() {
        return (List<Veiculo>) veiculoRepository.findAll();
    }

    public Veiculo buscarVeiculoPorId(Long id) {

        return veiculoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Veiculo não Encontrado com o ID %s", id)));
    }

   
    public Veiculo cadastrarVeiculo(Veiculo veiculo) {
        if (veiculo.getStatusVeiculo() == null) {
            veiculo.setStatusVeiculo(StatusVeiculo.DISPONIVEL);
        }
        return veiculoRepository.save(veiculo);
    }
  
    @Transactional
    public Veiculo editarVeiculoPorId(Long id, Veiculo veiculoAtualizado) {
        Veiculo veiculo = buscarVeiculoPorId(id); 
        if (veiculoAtualizado.getNome() != null)
            veiculo.setNome(veiculoAtualizado.getNome());
        if (veiculoAtualizado.getDescricao() != null)
            veiculo.setDescricao(veiculoAtualizado.getDescricao());
        
        if (veiculoAtualizado.getStatusVeiculo() != null)
            veiculo.setStatusVeiculo(veiculoAtualizado.getStatusVeiculo());
        
        if (veiculoAtualizado.getValorDiaria() != null)
            veiculo.setValorDiaria(veiculoAtualizado.getValorDiaria());
        if (veiculoAtualizado.getValorHora() != null)
            veiculo.setValorHora(veiculoAtualizado.getValorHora());
        
        if (veiculoAtualizado.getEspecificacao() != null)
            veiculo.setEspecificacao(veiculoAtualizado.getEspecificacao());
        
        if (veiculoAtualizado.getModelo() != null)
            veiculo.setModelo(veiculoAtualizado.getModelo());

        return veiculoRepository.save(veiculo);
    }

    @Transactional
    public void deletarVeiculoPorId(Long id) {
        if (!veiculoRepository.existsById(id)) {
            throw new IllegalArgumentException(String.format("Veiculo não Encontrado com o ID %s", id));
        }
        veiculoRepository.deleteById(id);
    }
}