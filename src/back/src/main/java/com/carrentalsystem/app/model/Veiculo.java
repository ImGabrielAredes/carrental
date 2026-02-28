package com.carrentalsystem.app.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "veiculo")
@Table(name = "veiculo")
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", length = 50)
    @NotBlank
    private String nome;

    @Column(name = "descricao", length = 400)
    private String descricao;

    @Column(name = "valor_diaria")
    @Positive
    private Double valorDiaria;

    @Column(name = "valor_hora")
    @Positive
    private Double valorHora;

    @Column(name = "especificacao", length = 200)
    private String especificacao;

    @Column(name = "modelo",  length = 50)
    private String modelo;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_veiculo", nullable= false)
    private StatusVeiculo statusVeiculo;

    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Aluguel> alugueis = new ArrayList<>();

    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<ImagemVeiculo> imagens = new ArrayList<>();

    public void adicionarAluguel(Aluguel aluguel){
        alugueis.add(aluguel);
        aluguel.setVeiculo(this);
    }
}