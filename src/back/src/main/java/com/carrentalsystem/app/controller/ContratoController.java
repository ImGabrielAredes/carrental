package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.dto.AdicionarObservacaoDTO;
import com.carrentalsystem.app.dto.ContratoReprovacaoRequestDTO;
import com.carrentalsystem.app.dto.ContratoResponseDTO;
import com.carrentalsystem.app.model.Contrato;
import com.carrentalsystem.app.service.ContratoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/contratos")
public class ContratoController {

    private final ContratoService contratoService;

    @Autowired
    public ContratoController(ContratoService contratoService) {
        this.contratoService = contratoService;
    }

    @GetMapping("/pendentes")
    public ResponseEntity<List<ContratoResponseDTO>> getContratosPendentes() {

        List<Contrato> contratosPendentes = contratoService.buscarPendentes();

        List<ContratoResponseDTO> dtos = contratosPendentes.stream()
                .map(ContratoResponseDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratoResponseDTO> getContrato(@PathVariable Long id) {
        Contrato contrato = contratoService.buscarPorId(id);
        return ResponseEntity.ok(ContratoResponseDTO.fromEntity(contrato));
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<ContratoResponseDTO>> getContratosAtivos() {
        List<Contrato> contratosAprovados = contratoService.buscarAprovados();
        List<ContratoResponseDTO> dtos = contratosAprovados.stream()
                .map(ContratoResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/finalizados")
    public ResponseEntity<List<ContratoResponseDTO>> getContratosFinalizados() {
        List<Contrato> contratosFinalizados = contratoService.buscarFinalizados();
        List<ContratoResponseDTO> dtos = contratosFinalizados.stream()
                .map(ContratoResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PatchMapping("/{id}/aprovar")
    public ResponseEntity<ContratoResponseDTO> aprovarContrato(@PathVariable Long id) {

        Contrato contratoAprovado = contratoService.aprovarContrato(id);

        ContratoResponseDTO dtoDeResposta = ContratoResponseDTO.fromEntity(contratoAprovado);

        return ResponseEntity.ok(dtoDeResposta);
    }


    @PatchMapping("/{id}/reprovar")
    public ResponseEntity<ContratoResponseDTO> reprovarContrato(
            @PathVariable Long id,
            @Valid @RequestBody ContratoReprovacaoRequestDTO dto
    ) {
        Contrato contratoReprovado = contratoService.reprovarContrato(id, dto.motivo());

        ContratoResponseDTO dtoDeResposta = ContratoResponseDTO.fromEntity(contratoReprovado);

        return ResponseEntity.ok(dtoDeResposta);
    }

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<ContratoResponseDTO> finalizarContrato(@PathVariable Long id, @RequestBody AdicionarObservacaoDTO adicionarObservacaoDTO) {
        Contrato finalizado = contratoService.finalizarContrato(id, adicionarObservacaoDTO);
        ContratoResponseDTO dto = ContratoResponseDTO.fromEntity(finalizado);
        return ResponseEntity.ok(dto);
    }
}
