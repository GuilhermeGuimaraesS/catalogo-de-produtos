package com.guimaraes.produtos.dto;

import com.guimaraes.produtos.enums.CategoriaProduto;

import java.math.BigDecimal;

public record ProdutoResponseDTO(
        String codigo,
        String nome,
        String marca,
        BigDecimal preco,
        CategoriaProduto categoriaProduto
){

}
