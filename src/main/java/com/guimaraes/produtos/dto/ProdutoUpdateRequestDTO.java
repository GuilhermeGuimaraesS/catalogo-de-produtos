package com.guimaraes.produtos.dto;

import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutoUpdateRequestDTO(

        String nome,
        String marca,

        @Positive(message = "O preço deve ser maior que zero")
        BigDecimal preco
) {}
