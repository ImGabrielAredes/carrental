package com.carrentalsystem.app.service;

import com.carrentalsystem.app.dto.AdicionarObservacaoDTO;
import com.carrentalsystem.app.model.*;
import com.carrentalsystem.app.repository.AluguelRepository;
import com.carrentalsystem.app.repository.ContratoRepository;
import com.carrentalsystem.app.repository.UsuarioRepository;
import com.carrentalsystem.app.repository.VeiculoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ContratoService {

    private final ContratoRepository contratoRepository;
    private final VeiculoRepository veiculoRepository;
    private final UsuarioRepository usuarioRepository;
    private final AluguelRepository aluguelRepository;

    @Autowired
    public ContratoService(ContratoRepository contratoRepository,
                           VeiculoRepository veiculoRepository,
                           UsuarioRepository usuarioRepository,
                           AluguelRepository aluguelRepository) {
        this.contratoRepository = contratoRepository;
        this.veiculoRepository = veiculoRepository;
        this.usuarioRepository = usuarioRepository;
        this.aluguelRepository = aluguelRepository;
    }


    @Transactional
    public void criarContratoParaAluguel(Aluguel aluguel) {
        Contrato novoContrato = new Contrato();

        novoContrato.setStatusContrato(StatusContrato.PENDENTE);
        novoContrato.setAluguel(aluguel);
        novoContrato.setUsuario(aluguel.getUsuario());
        novoContrato.setDataHora(LocalDate.from(aluguel.getDataRetirada()));
        novoContrato.setValorAdicional(aluguel.getValorTotal());

        contratoRepository.save(novoContrato);
    }

    @Transactional
    public Contrato aprovarContrato(Long idContrato) {
        String emailAdminLogado = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario admin = usuarioRepository.findByEmail(emailAdminLogado)
                .orElseThrow(() -> new IllegalStateException("Usuário responsável pela aprovação não encontrado: " + emailAdminLogado));

        Contrato contrato = contratoRepository.findById(idContrato)
                .orElseThrow(() -> new EntityNotFoundException("Contrato " + idContrato + " não encontrado."));

        if (contrato.getStatusContrato() != StatusContrato.PENDENTE) {
            throw new IllegalStateException("Só é possível aprovar contratos PENDENTES.");
        }

        Veiculo veiculo = contrato.getAluguel().getVeiculo();

        if (veiculo.getStatusVeiculo() != StatusVeiculo.DISPONIVEL) {
            throw new IllegalStateException("Este veículo não pode ser alugado, pois seu status é: " + veiculo.getStatusVeiculo());
        }

        contrato.setStatusContrato(StatusContrato.APROVADO);
        contrato.setAdministrador(admin);

        veiculoRepository.save(veiculo);

        return contratoRepository.save(contrato);
    }

    @Transactional
    public Contrato reprovarContrato(Long idContrato, String motivo) {
        String emailAdminLogado = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario admin = usuarioRepository.findByEmail(emailAdminLogado)
                .orElseThrow(() -> new IllegalStateException("Usuário responsável pela reprovação não encontrado: " + emailAdminLogado));

        Contrato contrato = contratoRepository.findById(idContrato)
                .orElseThrow(() -> new EntityNotFoundException("Contrato " + idContrato + " não encontrado."));

        if (contrato.getStatusContrato() != StatusContrato.PENDENTE) {
            throw new IllegalStateException("Só é possível reprovar contratos PENDENTES.");
        }

        contrato.setStatusContrato(StatusContrato.REPROVADO);
        contrato.setAdministrador(admin);
        contrato.setDescricaoObservacao(motivo);

        return contratoRepository.save(contrato);
    }


    public List<Contrato> buscarPendentes() {
        return contratoRepository.findByStatusContrato(StatusContrato.PENDENTE);
    }

    public List<Contrato> buscarAprovados() {
        return contratoRepository.findByStatusContrato(StatusContrato.APROVADO);
    }

    public List<Contrato> buscarFinalizados() {
        return contratoRepository.findByStatusContrato(StatusContrato.FINALIZADO);
    }

    public Contrato buscarPorId(Long idContrato) {
        return contratoRepository.findById(idContrato)
                .orElseThrow(() -> new EntityNotFoundException("Contrato " + idContrato + " não encontrado."));
    }

    @Transactional
    public Contrato finalizarContrato(Long idContrato, AdicionarObservacaoDTO data) {
        String emailAdminLogado = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario admin = usuarioRepository.findByEmail(emailAdminLogado).orElse(null);

        Contrato contrato = contratoRepository.findById(idContrato)
                .orElseThrow(() -> new EntityNotFoundException("Contrato " + idContrato + " não encontrado."));

        Aluguel aluguel = contrato.getAluguel();

        if (contrato.getStatusContrato() != StatusContrato.APROVADO) {
            throw new IllegalStateException("Só é possível finalizar contratos APROVADOS.");
        }

        contrato.setDescricaoObservacao(data.descricaoObservacao());
        contrato.setTipoObservacao(data.tipoObservacao());
        if(data.valorAdicional() != null){
            contrato.setValorAdicional(data.valorAdicional());
        }else{
            contrato.setValorAdicional(0.0);
        }

        aluguel.setValorTotal(aluguel.getValorTotal() + contrato.getValorAdicional());
        aluguel.setDataDevolucaoDefinitiva(LocalDateTime.now());
        aluguelRepository.save(aluguel);

        contrato.setStatusContrato(StatusContrato.FINALIZADO);
        if (admin != null) {
            contrato.setAdministrador(admin);
        }

        return contratoRepository.save(contrato);
    }
}
