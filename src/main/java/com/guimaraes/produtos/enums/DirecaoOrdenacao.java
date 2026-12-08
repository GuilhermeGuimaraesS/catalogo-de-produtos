package com.guimaraes.produtos.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.hibernate.query.SortDirection;
import org.springframework.data.domain.Sort;

public enum DirecaoOrdenacao {

    ASC("asc", Sort.Direction.ASC),
    DESC("desc", Sort.Direction.DESC);

    private final String direcaoOrdenacao;
    private final Sort.Direction sortDirection;

    DirecaoOrdenacao(String direcao, Sort.Direction sortDirection){
        this.direcaoOrdenacao = direcao;
        this.sortDirection = sortDirection;
    }

    @JsonValue
    public String getDirecao(){
        return direcaoOrdenacao;
    }


    public Sort.Direction toSortDirection(){
        return sortDirection;
    }

    @JsonCreator
    public static DirecaoOrdenacao stringParaDirecao(String direcao){

        for (DirecaoOrdenacao direcaoOrdenacao : DirecaoOrdenacao.values()){
            if (direcao.equalsIgnoreCase(direcaoOrdenacao.getDirecao())){
                return direcaoOrdenacao;
            }
        }

        throw new IllegalArgumentException("Direcao inválida: " + direcao);
    }
}
