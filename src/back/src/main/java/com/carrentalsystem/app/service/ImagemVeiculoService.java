package com.carrentalsystem.app.service;

import com.carrentalsystem.app.model.ImagemVeiculo;
import com.carrentalsystem.app.model.Veiculo;
import com.carrentalsystem.app.repository.ImagemVeiculoRepository;
import com.carrentalsystem.app.repository.VeiculoRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ImagemVeiculoService {

    private final ImagemVeiculoRepository imagemRepo;
    private final VeiculoRepository veiculoRepo;

    public List<ImagemVeiculo> listarPorVeiculo(Long veiculoId) {
        return imagemRepo.findByVeiculoId(veiculoId);
    }

    public ImagemVeiculo buscarPorId(Long id) {
        return imagemRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Imagem não encontrada: " + id));
    }

    @Transactional
    public ImagemVeiculo salvar(Long veiculoId, MultipartFile file) throws IOException {
        Veiculo veiculo = veiculoRepo.findById(veiculoId)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado: " + veiculoId));

        ImagemVeiculo imagem = new ImagemVeiculo();
        imagem.setVeiculo(veiculo);
        imagem.setFileName(file.getOriginalFilename());
        imagem.setContentType(file.getContentType());
        imagem.setData(file.getBytes());
        imagem.setCreatedAt(LocalDateTime.now());
        return imagemRepo.save(imagem);
    }
}