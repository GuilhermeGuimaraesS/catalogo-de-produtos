package com.guimaraes.produtos.config;

import com.guimaraes.produtos.enums.TipoOrdenacao;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToTipoOrdenacaoConverter implements Converter<String, TipoOrdenacao> {

    @Override
    public TipoOrdenacao convert(String source){
        if (source == null || source.isBlank()){
            return null;
        }
        return TipoOrdenacao.stringParaTipo(source.trim());
    }
}
