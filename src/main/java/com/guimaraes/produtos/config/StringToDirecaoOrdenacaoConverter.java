package com.guimaraes.produtos.config;

import com.guimaraes.produtos.enums.DirecaoOrdenacao;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToDirecaoOrdenacaoConverter implements Converter<String, DirecaoOrdenacao> {

    @Override
    public DirecaoOrdenacao convert(String source) {

        if (source == null || source.isBlank()){
            return null;
        }

        return DirecaoOrdenacao.stringParaDirecao(source.trim());
    }
}
