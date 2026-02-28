package com.carrentalsystem.app.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity(name = "aluguel")
@Table(name = "aluguel")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Aluguel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "data_retirada")
    @FutureOrPresent
    private LocalDateTime dataRetirada;

    @NotBlank
    @Column(name = "item", length = 50)
    private String item;

    @Positive
    @Column(name = "valor_individual", nullable = false)
    private double valorIndividual;

    @Positive
    @Column(name = "valor_total", nullable = true)
    private double valorTotal;

    @PastOrPresent
    @Column(name = "data_devolucao_definitiva")
    private LocalDateTime dataDevolucaoDefinitiva;

    @NotNull
    @Column(name = "data_devolucao_esperada")
    private LocalDateTime dataDevolucaoEsperada;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false, foreignKey = @ForeignKey(name = "fk_aluguel_usuario"))
    @JsonBackReference
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_veiculo", nullable = false, foreignKey = @ForeignKey(name = "fk_aluguel_veiculo"))
    @JsonBackReference
    private Veiculo veiculo;

    @OneToOne(mappedBy = "aluguel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Contrato contrato;
}
