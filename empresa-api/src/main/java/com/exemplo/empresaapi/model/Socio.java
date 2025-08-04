package com.exemplo.empresaapi.model;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.math.BigDecimal;


public class Socio {
    
    @NotBlank(message = "Nome do sócio é obrigatório")
    @Size(max = 150, message = "Nome deve ter no máximo 150 caracteres")
    private String nome;
    
    @NotBlank(message = "CPF do sócio é obrigatório")
    @Pattern(regexp = "\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}", 
             message = "CPF deve estar no formato 000.000.000-00")
    private String cpf;
    
    @NotNull(message = "Participação societária é obrigatória")
    @DecimalMin(value = "0.01", message = "Participação deve ser maior que 0")
    @DecimalMax(value = "100.00", message = "Participação deve ser menor ou igual a 100")
    private BigDecimal participacao;
    
    // Construtor padrão
    public Socio() {}
    
    // Construtor com parâmetros
    public Socio(String nome, String cpf, BigDecimal participacao) {
        this.nome = nome;
        this.cpf = cpf;
        this.participacao = participacao;
    }
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public BigDecimal getParticipacao() {
        return participacao;
    }
    
    public void setParticipacao(BigDecimal participacao) {
        this.participacao = participacao;
    }
    
    @Override
    public String toString() {
        return String.format("%s (CPF: %s) - %.2f%%", nome, cpf, participacao);
    }
}

