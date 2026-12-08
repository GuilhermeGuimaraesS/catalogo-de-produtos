package com.guimaraes.produtos.service;

import com.guimaraes.produtos.dto.ProdutoRequestDTO;
import com.guimaraes.produtos.dto.ProdutoResponseDTO;
import com.guimaraes.produtos.dto.ProdutoUpdateRequestDTO;
import com.guimaraes.produtos.enums.CategoriaProduto;
import com.guimaraes.produtos.enums.DirecaoOrdenacao;
import com.guimaraes.produtos.enums.TipoOrdenacao;
import com.guimaraes.produtos.infra.EntityRegisteredException;
import com.guimaraes.produtos.mapper.ProdutoMapper;
import com.guimaraes.produtos.model.entities.Produto;
import com.guimaraes.produtos.repositories.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.List;
import java.util.Optional;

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

    @Transactional(readOnly = true)
    public List<ProdutoResponseDTO> findAllBy(
            CategoriaProduto categoriaProduto,
            int numeroPagina,
            int totalItens,
            TipoOrdenacao ordenarPor,
            DirecaoOrdenacao direcao
    ){
        
        Page<Produto> pagina;
        List<ProdutoResponseDTO> produtos;

        Sort sort = resolverOrdenacao(ordenarPor, direcao);

        if (categoriaProduto == null){
            pagina = produtoRepository.findAll(PageRequest.of(
                    numeroPagina, totalItens, sort
            ));
            produtos = pagina.map(produtoMapper::map).getContent();
            return produtos;

        }

        pagina = produtoRepository.findByCategoriaProduto(
                categoriaProduto,
                PageRequest.of(numeroPagina, totalItens, sort)
        );

        produtos = pagina.map(produtoMapper::map).getContent();
        return produtos;
    }

    @Transactional(readOnly = true)
    public ProdutoResponseDTO findByCodigo(String codigo){

        String codigoNormalizado = normalizaCodigo(codigo);

        return produtoRepository.findByCodigo(codigoNormalizado)
                .map(produto -> produtoMapper.map(produto))
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado: " + codigoNormalizado));
    }

    @Transactional
    public ProdutoResponseDTO update(ProdutoUpdateRequestDTO produtoUpdateRequestDTO, String codigo){

        String codigoNormalizado = normalizaCodigo(codigo);

        Produto produtoAuxiliar = produtoRepository.findByCodigo(codigoNormalizado)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado: " + codigoNormalizado));

        if (produtoUpdateRequestDTO.nome() != null
                && !produtoUpdateRequestDTO.nome().isBlank()
                && !produtoRepository.existsByNome(produtoUpdateRequestDTO.nome())
        ){
            produtoAuxiliar.setNome(produtoUpdateRequestDTO.nome().trim());
        }

        if (produtoUpdateRequestDTO.marca() != null && !produtoUpdateRequestDTO.marca().isBlank()){
            produtoAuxiliar.setMarca(produtoUpdateRequestDTO.marca().trim());
        }

        if (produtoUpdateRequestDTO.preco() != null){
            produtoAuxiliar.setPreco(produtoUpdateRequestDTO.preco());
        }

        Produto produtoAtualizado = produtoRepository.save(produtoAuxiliar);
        return produtoMapper.map(produtoAtualizado);

    }

    public void delete(String codigo){

        String codigoNormalizado = normalizaCodigo(codigo);
        Optional<Produto> produto = produtoRepository.findByCodigo(codigoNormalizado);

        if (produto.isEmpty()){
            throw new EntityNotFoundException("Produto não encontrado: " + codigoNormalizado);
        }
        produtoRepository.delete(produto.get());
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

    private Sort resolverOrdenacao(TipoOrdenacao ordenarPor, DirecaoOrdenacao direcaoOrdenacao) {
        TipoOrdenacao tipo = (ordenarPor != null) ? ordenarPor : TipoOrdenacao.NOME;
        DirecaoOrdenacao direcao = (direcaoOrdenacao != null) ? direcaoOrdenacao : DirecaoOrdenacao.ASC;
        return Sort.by(direcao.toSortDirection(), tipo.getTipo());
    }

    private String normalizaCodigo(String codigo){
        if (codigo == null){
            return null;
        }
        return codigo.trim().toUpperCase();
    }

}
