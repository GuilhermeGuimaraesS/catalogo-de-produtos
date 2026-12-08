package com.guimaraes.produtos.controller;

import com.guimaraes.produtos.dto.ProdutoRequestDTO;
import com.guimaraes.produtos.dto.ProdutoResponseDTO;
import com.guimaraes.produtos.dto.ProdutoUpdateRequestDTO;
import com.guimaraes.produtos.enums.*;
import com.guimaraes.produtos.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> create(@RequestBody ProdutoRequestDTO produtoRequestDTO) {
        return produtoService.create(produtoRequestDTO);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> findAll(
            @RequestParam(required = false) CategoriaProduto categoriaProduto,
            @RequestParam(defaultValue = "0") int numeroPagina,
            @RequestParam(defaultValue = "5") int totalItens,
            @RequestParam(defaultValue = "nome") TipoOrdenacao ordenarPor,
            @RequestParam(defaultValue = "asc") DirecaoOrdenacao direcao
    ){
        List<ProdutoResponseDTO> produtos = produtoService.findAllBy(
                categoriaProduto, numeroPagina, totalItens, ordenarPor, direcao
        );

        if (produtos.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ProdutoResponseDTO> findByCodigo(@PathVariable String codigo){

        return ResponseEntity.ok(produtoService.findByCodigo(codigo));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ProdutoResponseDTO> update(
            @RequestBody ProdutoUpdateRequestDTO produtoUpdateRequestDTO,
            @PathVariable String codigo
    ){
        return ResponseEntity.ok(produtoService.update(produtoUpdateRequestDTO, codigo));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> delete(@PathVariable String codigo){
        produtoService.delete(codigo);
        return ResponseEntity.noContent().build();
    }
}
