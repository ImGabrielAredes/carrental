package com.carrentalsystem.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record ContratoReprovacaoRequestDTO(

        @NotBlank(message = "O motivo da reprovação é obrigatório.")
        @Size(max = 200, message = "O motivo não pode exceder 200 caracteres.")
        String motivo
) {
}