package com.guimaraes.produtos.repositories;

import com.guimaraes.produtos.enums.CategoriaProduto;
import com.guimaraes.produtos.model.entities.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    Produto save(Produto produto);
    boolean existsByCodigo(String codigo);
    boolean existsByNome(String nome);
    Page<Produto> findByCategoriaProduto(CategoriaProduto categoriaProduto, Pageable pageable);
    Optional<Produto> findByCodigo(String codigo);
}
