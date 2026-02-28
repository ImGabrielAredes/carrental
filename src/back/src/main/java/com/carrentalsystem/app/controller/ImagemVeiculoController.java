package com.carrentalsystem.app.controller;

import com.carrentalsystem.app.model.ImagemVeiculo;
import com.carrentalsystem.app.service.ImagemVeiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class ImagemVeiculoController {

    @Autowired
    private ImagemVeiculoService imagemService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/veiculos/{id}/imagens/upload")
    public String uploadImagem(@PathVariable("id") Long veiculoId,
                               @RequestParam("file") MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return "redirect:/editveiculo?id=" + veiculoId;
        }
        imagemService.salvar(veiculoId, file);
        return "redirect:/editveiculo?id=" + veiculoId;
    }

    @GetMapping("/veiculos/{veiculoId}/imagens/{imageId}")
    @ResponseBody
    public ResponseEntity<byte[]> exibirImagem(@PathVariable Long veiculoId,
                                               @PathVariable Long imageId) {
        ImagemVeiculo imagem = imagemService.buscarPorId(imageId);
        if (imagem.getVeiculo() == null || !imagem.getVeiculo().getId().equals(veiculoId)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        HttpHeaders headers = new HttpHeaders();
        MediaType mt = MediaType.APPLICATION_OCTET_STREAM;
        try {
            if (imagem.getContentType() != null) {
                mt = MediaType.parseMediaType(imagem.getContentType());
            }
        } catch (Exception ignored) {}
        headers.setContentType(mt);
        return new ResponseEntity<>(imagem.getData(), headers, HttpStatus.OK);
    }
}