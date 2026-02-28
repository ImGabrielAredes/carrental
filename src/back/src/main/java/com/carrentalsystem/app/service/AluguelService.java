package com.carrentalsystem.app.service;

import java.time.Duration;
import java.time.LocalDateTime;

import com.carrentalsystem.app.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.carrentalsystem.app.dto.AluguelRequestDTO;
import com.carrentalsystem.app.repository.AluguelRepository;
import com.carrentalsystem.app.repository.UsuarioRepository;
import com.carrentalsystem.app.repository.VeiculoRepository;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AluguelService {

    private final AluguelRepository aluguelRepository;
    private final UsuarioRepository usuarioRepository;
    private final VeiculoRepository veiculoRepository;

    private final ContratoService contratoService;

    @Autowired
    public AluguelService(AluguelRepository aluguelRepository,
                          UsuarioRepository usuarioRepository,
                          VeiculoRepository veiculoRepository,
                          ContratoService contratoService) {
        this.aluguelRepository = aluguelRepository;
        this.usuarioRepository = usuarioRepository;
        this.veiculoRepository = veiculoRepository;
        this.contratoService = contratoService;
    }

    @Transactional
    public void criarAluguel(AluguelRequestDTO data) {
        LocalDateTime agora = LocalDateTime.now();
        if (data.dataRetirada().isBefore(agora)) {
            throw new DataAluguelInvalidaException("Data de retirada deve ser no presente ou no futuro.");
        }
        if (data.dataDevolucao().isBefore(agora)) {
            throw new DataAluguelInvalidaException("Data de devolução deve ser no presente ou no futuro.");
        }
        boolean isDataInvalida = conferirRetiradaEDevolucao(data.dataRetirada(), data.dataDevolucao());
        boolean isJaReservado = conferirDisponibilidadeVeiculo(data);

        if(isDataInvalida) {
            throw new DataAluguelInvalidaException("Data de devolução deve ser após a data de retirada.");
        }

        if (isJaReservado) {
            throw new VeiculoIndisponivelException("Veículo indisponível para este período.");
        }

        Veiculo veiculo = veiculoRepository.findById(data.idVeiculo()).orElseThrow(() -> new VeiculoNaoEncontradoException("Veículo não encontrado"));

        String emailUsuario = SecurityContextHolder.getContext().getAuthentication().getName();

        Usuario usuarioLogado = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario " + emailUsuario + " não encontrado"));

        Aluguel novoAluguel = new Aluguel();

        double horasUso = calcularDuracaoDoServico(data.dataRetirada(), data.dataDevolucao());
        novoAluguel.setDataDevolucaoEsperada(data.dataDevolucao());
        novoAluguel.setDataRetirada(data.dataRetirada());
        if(horasUso >= 24){
            double dias = Math.ceil(horasUso / 24);
            double valorTotal = dias * veiculo.getValorDiaria();

            novoAluguel.setValorIndividual(veiculo.getValorDiaria());
            novoAluguel.setValorTotal(valorTotal);
            novoAluguel.setItem("- Diária x " + (int)dias);
        } else {
            double valorTotal = horasUso * veiculo.getValorHora();
            novoAluguel.setValorIndividual(veiculo.getValorHora());
            novoAluguel.setValorTotal(valorTotal);
            novoAluguel.setItem("- Hora x " + (int)horasUso);
        }

        usuarioLogado.adicionarAluguel(novoAluguel);
        veiculo.adicionarAluguel(novoAluguel);

        Aluguel aluguelSalvo = aluguelRepository.save(novoAluguel);

        contratoService.criarContratoParaAluguel(aluguelSalvo);

    }

    private double calcularDuracaoDoServico(LocalDateTime dataRetirada, LocalDateTime dataDevolucao) {
        Duration duracao = Duration.between(dataRetirada, dataDevolucao);
        long minutosTotais = duracao.toMinutes();
        double horasUso = Math.ceil(minutosTotais / 60.0);
        return horasUso;
    }

    private boolean conferirRetiradaEDevolucao(LocalDateTime dataRetirada, LocalDateTime dataDevolucao) {
        return dataRetirada.isAfter(dataDevolucao);
    }

    private boolean conferirDisponibilidadeVeiculo(AluguelRequestDTO data){
            if (data.dataRetirada().isAfter(data.dataDevolucao()) || data.dataRetirada().isEqual(data.dataDevolucao())) {
            throw new RuntimeException("Data de devolução deve ser após a data de retirada.");
        }

        Veiculo veiculo = veiculoRepository.findById(data.idVeiculo()).orElseThrow(() -> new VeiculoNaoEncontradoException("Veículo não encontrado"));
        return aluguelRepository.existsOverlappingAluguel(
                veiculo.getId(),
                data.dataRetirada(),
                data.dataDevolucao()
        );
    }
}