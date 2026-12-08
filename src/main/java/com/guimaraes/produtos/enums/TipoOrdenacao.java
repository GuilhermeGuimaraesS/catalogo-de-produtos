package com.guimaraes.produtos.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoOrdenacao {

    NOME("nome"),
    PRECO("preco");

    private final String tipo;

    TipoOrdenacao(String tipo){
        this.tipo = tipo;
    }

    @JsonValue
    public String getTipo(){
        return tipo;
    }

    @JsonCreator
    public static TipoOrdenacao stringParaTipo(String tipo){

        for (TipoOrdenacao tipoOrdenacao : TipoOrdenacao.values()){
            if (tipo.equalsIgnoreCase(tipoOrdenacao.getTipo())){
                return tipoOrdenacao;
            }
        }

        throw new IllegalArgumentException("Tipo de ordenação inválida: " + tipo);
    }
}
