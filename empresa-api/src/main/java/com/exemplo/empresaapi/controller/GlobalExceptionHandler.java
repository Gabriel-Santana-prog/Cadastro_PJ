package com.exemplo.empresaapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroValidacao> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        
        Map<String, String> erros = new HashMap<>();
        
        // Extrai todos os erros de validação
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String nomeCampo = ((FieldError) error).getField();
            String mensagemErro = error.getDefaultMessage();
            erros.put(nomeCampo, mensagemErro);
        });
        
        ErroValidacao erroValidacao = new ErroValidacao(
            "Erro de validação",
            "Os dados fornecidos são inválidos",
            erros,
            LocalDateTime.now()
        );
        
        return ResponseEntity.badRequest().body(erroValidacao);
    }
    
    /**
     * Trata exceções gerais não capturadas
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroGeral> handleGenericException(Exception ex) {
        
        ErroGeral erro = new ErroGeral(
            "Erro interno do servidor",
            "Ocorreu um erro inesperado. Tente novamente mais tarde.",
            LocalDateTime.now()
        );
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
    
    /**
     * Trata exceções de argumentos ilegais
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroGeral> handleIllegalArgumentException(IllegalArgumentException ex) {
        
        ErroGeral erro = new ErroGeral(
            "Argumento inválido",
            ex.getMessage(),
            LocalDateTime.now()
        );
        
        return ResponseEntity.badRequest().body(erro);
    }
    
    /**
     * Classe para representar erros de validação
     */
    public static class ErroValidacao {
        private String titulo;
        private String mensagem;
        private Map<String, String> erros;
        private LocalDateTime timestamp;
        
        public ErroValidacao(String titulo, String mensagem, Map<String, String> erros, LocalDateTime timestamp) {
            this.titulo = titulo;
            this.mensagem = mensagem;
            this.erros = erros;
            this.timestamp = timestamp;
        }
        
        // Getters
        public String getTitulo() { return titulo; }
        public String getMensagem() { return mensagem; }
        public Map<String, String> getErros() { return erros; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
    
    /**
     * Classe para representar erros gerais
     */
    public static class ErroGeral {
        private String titulo;
        private String mensagem;
        private LocalDateTime timestamp;
        
        public ErroGeral(String titulo, String mensagem, LocalDateTime timestamp) {
            this.titulo = titulo;
            this.mensagem = mensagem;
            this.timestamp = timestamp;
        }
        
        // Getters
        public String getTitulo() { return titulo; }
        public String getMensagem() { return mensagem; }
        public LocalDateTime getTimestamp() { return timestamp; }
    }
}

