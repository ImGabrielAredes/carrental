package com.carrentalsystem.app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "indicadores_desempenho")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class IndicadorDesempenho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dataDeCalculo;
    private double taxaAprovacaoContratos;
    private double indiceDevolucaoNoPrazo;
    private double receitaMediaPorAluguel;
    private double taxaContratosComObservacoes;
    private double utilizacaoMediaFrota;
}
