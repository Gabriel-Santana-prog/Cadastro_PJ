package com.exemplo.empresaapi.model;


public enum TipoEmpresa {
    

    MEI("Microempreendedor Individual"),
    

    LTDA("Sociedade Limitada"),
    

    SA("Sociedade Anônima"),

    EIRELI("Empresa Individual de Responsabilidade Limitada"),

    SS("Sociedade Simples");
    
    private final String descricao;
    
    TipoEmpresa(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}

