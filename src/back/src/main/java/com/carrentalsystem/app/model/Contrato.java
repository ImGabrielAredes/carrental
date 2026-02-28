package com.carrentalsystem.app.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "contrato")
@Table(name = "contrato")
public class Contrato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_contrato")
    private Long codigoContrato;

    @NotNull
    @Column(name = "data_hora")
    private LocalDate dataHora;

    @Column(name = "tipo_observacao")
    @Size(max = 50)
    private String tipoObservacao;

    @Column(name = "descricao_observacao")
    @Size(max = 200)
    private String descricaoObservacao;

    @PositiveOrZero
    @NotNull
    @Column(name = "valor_adicional")
    private double valorAdicional;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status_contrato", length = 20, columnDefinition = "VARCHAR(20)")
    private StatusContrato statusContrato;

    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_admin_usuario", nullable = true,
            foreignKey = @ForeignKey(name = "fk_contrato_admin_usuario"))
    private Usuario administrador;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_aluguel", unique = true, nullable = false,
            foreignKey = @ForeignKey(name = "fk_contrato_aluguel"))
    @JsonBackReference
    private Aluguel aluguel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false,
            foreignKey = @ForeignKey(name = "fk_contrato_usuario"))
    @JsonBackReference
    private Usuario usuario;
}