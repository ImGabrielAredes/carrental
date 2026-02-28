package com.carrentalsystem.app.repository;

import com.carrentalsystem.app.model.Aluguel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface AluguelRepository extends JpaRepository<Aluguel,Long> {
    
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN TRUE ELSE FALSE END " +
            "FROM aluguel a " +
            "WHERE a.veiculo.id = :veiculoId " +
            "AND a.dataRetirada < :fim " +
            "AND a.dataDevolucaoEsperada > :inicio")
    boolean existsOverlappingAluguel(@Param("veiculoId") Long veiculoId,
                                     @Param("inicio") LocalDateTime inicio,
                                     @Param("fim") LocalDateTime fim);

    long count();

    @Query("SELECT COUNT(a) FROM aluguel a WHERE a.contrato.statusContrato = 'FINALIZADO'")
    long countAlugueisFinalizados();

    @Query("SELECT COUNT(a) FROM aluguel a WHERE a.dataDevolucaoDefinitiva <= a.dataDevolucaoEsperada AND a.contrato.statusContrato = 'FINALIZADO'")
    long countDevolucoesNoPrazo();

    @Query("SELECT COALESCE(SUM(a.valorTotal), 0) FROM aluguel a WHERE a.contrato.statusContrato = 'FINALIZADO'")
    double somaValorTotalAlugueis();

    // --- CORREÇÃO AQUI: Mudado de LocalDate para LocalDateTime ---
    @Query("SELECT COUNT(a) FROM aluguel a WHERE a.dataDevolucaoDefinitiva BETWEEN :inicio AND :fim")
    long countAlugueisPorPeriodo(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

}