package com.exemplo.empresaapi.model;


public enum PerfilUsuario {
    

    ADMINISTRADOR("Administrador"),
    

    COLABORADOR_INTERNO("Colaborador Interno"),
    

    PARCEIRO("Parceiro"),
    

    AGENCIA("Agência");
    
    private final String descricao;
    
    PerfilUsuario(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}

