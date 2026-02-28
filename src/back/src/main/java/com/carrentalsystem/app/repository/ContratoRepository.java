package com.carrentalsystem.app.repository;

import com.carrentalsystem.app.model.Contrato;
import com.carrentalsystem.app.model.StatusContrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    List<Contrato> findByStatusContrato(StatusContrato status);
    @Query("SELECT COUNT(c) FROM contrato c WHERE c.statusContrato = 'APROVADO'")
    long countContratosAprovados();

    @Query("SELECT COALESCE(SUM(c.valorAdicional), 0) FROM contrato c")
    double somaValoresAdicionais();

    @Query("SELECT COUNT(c) FROM contrato c WHERE c.descricaoObservacao IS NOT NULL AND LENGTH(c.descricaoObservacao) > 0")
    long countContratosComObservacoes();
}