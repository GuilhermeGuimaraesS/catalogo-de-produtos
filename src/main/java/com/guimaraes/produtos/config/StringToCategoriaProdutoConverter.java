package com.guimaraes.produtos.config;

import com.guimaraes.produtos.enums.CategoriaProduto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToCategoriaProdutoConverter implements Converter<String, CategoriaProduto> {

    @Override
    public CategoriaProduto convert(String source) {

        if (source == null || source.isBlank()) {
            return null;
        }

        return CategoriaProduto.stringParaCategoria(source.trim());
    }
}