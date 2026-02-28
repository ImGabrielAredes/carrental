package com.carrentalsystem.app.dto;

import java.time.LocalDateTime;

public record AluguelRequestDTO(
        Long idVeiculo,
        LocalDateTime dataRetirada,
        LocalDateTime dataDevolucao
)
{
}
