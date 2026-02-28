package com.carrentalsystem.app.repository;

import com.carrentalsystem.app.model.ImagemVeiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImagemVeiculoRepository extends JpaRepository<ImagemVeiculo, Long> {
    List<ImagemVeiculo> findByVeiculoId(Long veiculoId);
}