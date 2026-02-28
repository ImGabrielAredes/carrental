package com.carrentalsystem.app.repository;

import com.carrentalsystem.app.model.IndicadorDesempenho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IndicadorDesempenhoRepository extends JpaRepository<IndicadorDesempenho, Long> {
}
