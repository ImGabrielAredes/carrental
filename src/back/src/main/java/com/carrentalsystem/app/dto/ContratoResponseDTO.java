package com.carrentalsystem.app.dto;

import com.carrentalsystem.app.model.Contrato;
import com.carrentalsystem.app.model.StatusContrato;
import com.carrentalsystem.app.model.StatusVeiculo;

import java.time.LocalDateTime;


public record ContratoResponseDTO(

        Long codigoContrato,
        StatusContrato statusContrato,
        String descricaoObservacao,

        LocalDateTime dataRetirada,
        LocalDateTime dataDevolucao,
        LocalDateTime dataFinalizacao,
        double valorTotal,
        double valorIndividual,
        Double valorAdicional,
        String item,

        String veiculoNome,
        StatusVeiculo statusVeiculo,

        String clienteNome,
        String clienteTelefone,
        String adminNome
        , String imageUrl
) {


    public static ContratoResponseDTO fromEntity(Contrato contrato) {
        var aluguel = contrato.getAluguel();
        var veiculo = aluguel.getVeiculo();
        var cliente = aluguel.getUsuario();
        var admin = contrato.getAdministrador();

        String imageUrl = null;
        if (veiculo.getImagens() != null && !veiculo.getImagens().isEmpty()) {
            var first = veiculo.getImagens().get(0);
            imageUrl = "/veiculos/" + veiculo.getId() + "/imagens/" + first.getId();
        }

        return new ContratoResponseDTO(
                contrato.getCodigoContrato(),
                contrato.getStatusContrato(),
                contrato.getDescricaoObservacao(),

                aluguel.getDataRetirada(),
                aluguel.getDataDevolucaoEsperada(),
                aluguel.getDataDevolucaoDefinitiva(),
                aluguel.getValorTotal(),
                aluguel.getValorIndividual(),
                contrato.getValorAdicional(),
                aluguel.getItem(),

                veiculo.getNome(),
                veiculo.getStatusVeiculo(),

                cliente.getNome(),
                cliente.getTelefone(),

                admin != null ? admin.getNome() : null,
                imageUrl
        );
    }
}
