package com.carrentalsystem.app.service; // <--- GARANTA QUE ESTA É A PRIMEIRA LINHA

// IMPORTANTE: Importar o Model que você acabou de me mostrar
import com.carrentalsystem.app.model.IndicadorDesempenho; 

import com.carrentalsystem.app.repository.AluguelRepository;
import com.carrentalsystem.app.repository.ContratoRepository;
import com.carrentalsystem.app.repository.IndicadorDesempenhoRepository;
import com.carrentalsystem.app.repository.VeiculoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class IndicadorDesempenhoService {

    @Autowired
    private AluguelRepository aluguelRepository;
    @Autowired
    private VeiculoRepository veiculoRepository;
    @Autowired
    private ContratoRepository contratoRepository;
    @Autowired
    private IndicadorDesempenhoRepository indicadorDesempenhoRepository;

    @Scheduled(fixedRate = 3600000)
    @Transactional
    public void atualizarIndicadoresNoBanco(){
        LocalDate fim = LocalDate.now();
        LocalDate inicio = fim.minusDays(30);

        LocalDateTime dataInicio = inicio.atStartOfDay();
        LocalDateTime dataFim = fim.atTime(LocalTime.MAX);

        long totalAlugueis = aluguelRepository.count();
        long totalAlugueisFinalizados = aluguelRepository.countAlugueisFinalizados();
        long totalContratos = contratoRepository.count();
        long totalVeiculos = veiculoRepository.count();

        long contratosAprovados = contratoRepository.countContratosAprovados();
        double taxaAprovacao = (totalContratos > 0) ? ((double)contratosAprovados/totalContratos)*100 : 0;

        long alugueisDevolvidosNoPrazo = aluguelRepository.countDevolucoesNoPrazo();
        double indiceDevolucao = (totalAlugueisFinalizados > 0) ? ((double)alugueisDevolvidosNoPrazo/totalAlugueisFinalizados)*100 : 0;

        double somaAdicionais = contratoRepository.somaValoresAdicionais();
        double totalValorAlugueis = aluguelRepository.somaValorTotalAlugueis();
        double somatorioValorTotal = somaAdicionais + totalValorAlugueis;
        double receitaMedia = (totalAlugueisFinalizados > 0) ? (somatorioValorTotal/totalAlugueisFinalizados) : 0;

        long contratosComObservacoes = contratoRepository.countContratosComObservacoes();
        double taxaContratoComObservacoes = (totalContratos > 0) ? ((double)contratosComObservacoes/totalContratos)*100 : 0;

        long diasDoPeriodo = java.time.temporal.ChronoUnit.DAYS.between(inicio, fim);
        if (diasDoPeriodo == 0) diasDoPeriodo = 1;

        LocalDateTime inicioDateTime = inicio.atStartOfDay(); 
        LocalDateTime fimDateTime = fim.atTime(LocalTime.MAX);

        long alugueisNoPeriodo = aluguelRepository.countAlugueisPorPeriodo(inicioDateTime, fimDateTime);

        double denominadorFrota = totalVeiculos * diasDoPeriodo;
        double utilizacaoFrota = (denominadorFrota > 0) ? ((double) alugueisNoPeriodo / denominadorFrota) * 100 : 0;

        IndicadorDesempenho novoRegistro = new IndicadorDesempenho();
        novoRegistro.setDataDeCalculo(LocalDate.now());
        novoRegistro.setIndiceDevolucaoNoPrazo(arredondar(indiceDevolucao));
        novoRegistro.setReceitaMediaPorAluguel(arredondar(receitaMedia));
        novoRegistro.setTaxaAprovacaoContratos(arredondar(taxaAprovacao));
        novoRegistro.setTaxaContratosComObservacoes(arredondar(taxaContratoComObservacoes));
        novoRegistro.setUtilizacaoMediaFrota(arredondar(utilizacaoFrota));

        indicadorDesempenhoRepository.save(novoRegistro);
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}