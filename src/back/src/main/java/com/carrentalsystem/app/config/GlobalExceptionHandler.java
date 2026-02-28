package com.carrentalsystem.app.config;

import com.carrentalsystem.app.model.DataAluguelInvalidaException;
import com.carrentalsystem.app.model.VeiculoIndisponivelException;
import com.carrentalsystem.app.model.VeiculoNaoEncontradoException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({DataAluguelInvalidaException.class})
    public ResponseEntity<Map<String, String>> handleDataAluguelInvalida(DataAluguelInvalidaException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler({VeiculoIndisponivelException.class})
    public ResponseEntity<Map<String, String>> handleVeiculoIndisponivel(VeiculoIndisponivelException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler({VeiculoNaoEncontradoException.class, EntityNotFoundException.class})
    public ResponseEntity<Map<String, String>> handleNaoEncontrado(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler({IllegalStateException.class})
    public ResponseEntity<Map<String, String>> handleEstadoIlegal(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(Map.of("erro", ex.getMessage()));
    }
}