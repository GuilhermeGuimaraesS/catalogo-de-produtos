package com.guimaraes.produtos.controller;

import com.guimaraes.produtos.dto.ProdutoRequestDTO;
import com.guimaraes.produtos.dto.ProdutoResponseDTO;
import com.guimaraes.produtos.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> create(@RequestBody ProdutoRequestDTO produtoRequestDTO) {
        return produtoService.create(produtoRequestDTO);
    }

}
