package com.projetos.msusuarios.models.enums;

public enum StatusProjeto {
    AGUARDANDO(0, "AGUARDANDO"), 
    EM_ANALISE(1, "EM_ANALISE"), 
    RECUSADO(2, "RECUSADO"), 
    EM_ANDAMENTO(3, "EM_ANDAMENTO"), 
    FINALIZADO(4, "FINALIZADO");

    private Integer codigo;
    private String descricao;
    
    private StatusProjeto(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static StatusProjeto toEnum(Integer cod){
        if(cod == null){
            return null;
        }

        for(StatusProjeto x : StatusProjeto.values()){
            if(cod.equals(x.getCodigo())){
                return x;
            }
        }

        throw new IllegalArgumentException("Status inválido");
    }
}