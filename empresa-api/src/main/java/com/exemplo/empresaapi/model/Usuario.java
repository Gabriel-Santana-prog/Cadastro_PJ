package com.exemplo.empresaapi.model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;


public class Usuario {
    
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 150, message = "Nome deve ter no máximo 150 caracteres")
    private String nome;
    
    @NotBlank(message = "CPF é obrigatório")
    @Pattern(regexp = "\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}", 
             message = "CPF deve estar no formato 000.000.000-00")
    private String cpf;
    
    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email deve ter um formato válido")
    @Size(max = 200, message = "Email deve ter no máximo 200 caracteres")
    private String email;
    
    @Pattern(regexp = "\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}", 
             message = "Telefone deve estar no formato (00) 00000-0000")
    private String telefone;
    
    @NotNull(message = "Perfil do usuário é obrigatório")
    private PerfilUsuario perfil;
    
    @NotNull(message = "ID da empresa é obrigatório")
    private Long empresaId;
    
    private boolean ativo = true;
    
    private LocalDateTime dataCadastro;
    
    private LocalDateTime dataAtualizacao;
    
    // Construtor padrão
    public Usuario() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    // Construtor com parâmetros principais
    public Usuario(String nome, String cpf, String email, String telefone, 
                   PerfilUsuario perfil, Long empresaId) {
        this();
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.perfil = perfil;
        this.empresaId = empresaId;
    }
    
    // Métodos utilitários
    public void inativar() {
        this.ativo = false;
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    public void ativar() {
        this.ativo = true;
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    public void atualizarDataModificacao() {
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
        atualizarDataModificacao();
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
        atualizarDataModificacao();
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
        atualizarDataModificacao();
    }
    
    public String getTelefone() {
        return telefone;
    }
    
    public void setTelefone(String telefone) {
        this.telefone = telefone;
        atualizarDataModificacao();
    }
    
    public PerfilUsuario getPerfil() {
        return perfil;
    }
    
    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
        atualizarDataModificacao();
    }
    
    public Long getEmpresaId() {
        return empresaId;
    }
    
    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
        atualizarDataModificacao();
    }
    
    public boolean isAtivo() {
        return ativo;
    }
    
    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
        atualizarDataModificacao();
    }
    
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }
    
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
    
    @Override
    public String toString() {
        return String.format("Usuario{id=%d, nome='%s', cpf='%s', email='%s', perfil=%s, empresaId=%d, ativo=%s}",
                id, nome, cpf, email, perfil, empresaId, ativo);
    }
}

