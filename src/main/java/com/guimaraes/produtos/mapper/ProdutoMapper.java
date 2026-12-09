package com.guimaraes.produtos.mapper;

import com.guimaraes.produtos.dto.ProdutoRequestDTO;
import com.guimaraes.produtos.dto.ProdutoResponseDTO;
import com.guimaraes.produtos.model.entities.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProdutoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "codigo", ignore = true)
    @Mapping(target = "registradoEm", ignore = true)
    Produto map(ProdutoRequestDTO produtoRequestDTO);

    ProdutoResponseDTO map(Produto produto);
}
