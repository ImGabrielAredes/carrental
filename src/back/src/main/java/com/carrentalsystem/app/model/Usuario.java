package com.carrentalsystem.app.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Entity
@Table(name = "usuario")
public class Usuario{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Size(min=11, max=11)
    @NotBlank
    @Column(name = "cpf")
    private String cpf;

    @NotBlank
    @Size(min=8, max=255)
    @Column(name = "senha")
    private String senha;

    @NotBlank
    @Size(min=3, max=100)
    @Column(name = "nome")
    private String nome;

    @NotBlank
    @Size(max=40)
    @Email
    @Column(name = "email")
    private String email;

    @NotBlank
    @Size(min=11, max=11)
    @Column(name = "telefone")
    private String telefone;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(name="tipo_usuario", nullable=false)
    private TipoUsuario tipoUsuario;

    @OneToMany(mappedBy = "administrador", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Contrato> contratos = new ArrayList<>();

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Aluguel> alugueis = new ArrayList<>();

    public void adicionarAluguel(Aluguel aluguel){
        alugueis.add(aluguel);
        aluguel.setUsuario(this);
    }
}



