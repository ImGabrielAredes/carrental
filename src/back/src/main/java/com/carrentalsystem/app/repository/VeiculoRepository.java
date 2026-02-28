package com.carrentalsystem.app.repository;

import com.carrentalsystem.app.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    long count();
}
