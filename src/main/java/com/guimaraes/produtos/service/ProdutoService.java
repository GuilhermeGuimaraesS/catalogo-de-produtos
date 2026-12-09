package com.guimaraes.produtos.service;

import com.guimaraes.produtos.dto.ProdutoRequestDTO;
import com.guimaraes.produtos.dto.ProdutoResponseDTO;
import com.guimaraes.produtos.enums.CategoriaProduto;
import com.guimaraes.produtos.infra.EntityRegisteredException;
import com.guimaraes.produtos.mapper.ProdutoMapper;
import com.guimaraes.produtos.model.entities.Produto;
import com.guimaraes.produtos.repositories.ProdutoRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@RequiredArgsConstructor
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;

    private static final SecureRandom RANDOM = new SecureRandom();

    public ResponseEntity<ProdutoResponseDTO> create(@Valid ProdutoRequestDTO produtoRequestDTO){

        if (produtoRepository.existsByNome(produtoRequestDTO.nome())){
            throw new EntityRegisteredException("Produto já foi registrado: " + produtoRequestDTO.nome());
        }

        Produto novoProduto = produtoMapper.map(produtoRequestDTO);
        novoProduto.setCodigo(gerarCodigoUnico(produtoRequestDTO.categoriaProduto()));
        Produto produtoCadastrado = produtoRepository.save(novoProduto);

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoMapper.map(produtoCadastrado));
    }

    private String gerarCodigoUnico(CategoriaProduto categoria) {
        String prefixo = categoria.name().substring(0, 3);
        String codigo;

        do {
            int numero = RANDOM.nextInt(10000);
            codigo = String.format("%s-%04d", prefixo, numero);
        } while (produtoRepository.existsByCodigo(codigo));

        return codigo;
    }

}
