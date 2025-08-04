package com.exemplo.empresaapi.model;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class Empresa {
    
    private Long id;
    
    @NotBlank(message = "Nome fantasia é obrigatório")
    @Size(max = 150, message = "Nome fantasia deve ter no máximo 150 caracteres")
    private String nomeFantasia;
    
    @NotBlank(message = "Razão social é obrigatória")
    @Size(max = 200, message = "Razão social deve ter no máximo 200 caracteres")
    private String razaoSocial;
    
    @NotBlank(message = "CNPJ é obrigatório")
    @Pattern(regexp = "\\d{2}\\.?\\d{3}\\.?\\d{3}/?\\d{4}-?\\d{2}", 
             message = "CNPJ deve estar no formato 00.000.000/0000-00")
    private String cnpj;
    
    @NotNull(message = "Endereço é obrigatório")
    @Valid
    private Endereco endereco;
    
    @NotEmpty(message = "A empresa deve ter pelo menos um sócio")
    @Valid
    private List<Socio> socios = new ArrayList<>();
    
    @NotNull(message = "Tipo da empresa é obrigatório")
    private TipoEmpresa tipoEmpresa;
    
    private boolean ativa = true;
    
    private LocalDateTime dataCadastro;
    
    private LocalDateTime dataAtualizacao;
    
    // Construtor padrão
    public Empresa() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    // Construtor com parâmetros principais
    public Empresa(String nomeFantasia, String razaoSocial, String cnpj, 
                   Endereco endereco, TipoEmpresa tipoEmpresa) {
        this();
        this.nomeFantasia = nomeFantasia;
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.tipoEmpresa = tipoEmpresa;
    }
    
    // Métodos utilitários
    public void adicionarSocio(Socio socio) {
        this.socios.add(socio);
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    public void removerSocio(Socio socio) {
        this.socios.remove(socio);
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    public void inativar() {
        this.ativa = false;
        this.dataAtualizacao = LocalDateTime.now();
    }
    
    public void ativar() {
        this.ativa = true;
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
    
    public String getNomeFantasia() {
        return nomeFantasia;
    }
    
    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
        atualizarDataModificacao();
    }
    
    public String getRazaoSocial() {
        return razaoSocial;
    }
    
    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
        atualizarDataModificacao();
    }
    
    public String getCnpj() {
        return cnpj;
    }
    
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
        atualizarDataModificacao();
    }
    
    public Endereco getEndereco() {
        return endereco;
    }
    
    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
        atualizarDataModificacao();
    }
    
    public List<Socio> getSocios() {
        return socios;
    }
    
    public void setSocios(List<Socio> socios) {
        this.socios = socios;
        atualizarDataModificacao();
    }
    
    public TipoEmpresa getTipoEmpresa() {
        return tipoEmpresa;
    }
    
    public void setTipoEmpresa(TipoEmpresa tipoEmpresa) {
        this.tipoEmpresa = tipoEmpresa;
        atualizarDataModificacao();
    }
    
    public boolean isAtiva() {
        return ativa;
    }
    
    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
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
        return String.format("Empresa{id=%d, nomeFantasia='%s', razaoSocial='%s', cnpj='%s', tipo=%s, ativa=%s}",
                id, nomeFantasia, razaoSocial, cnpj, tipoEmpresa, ativa);
    }
}

