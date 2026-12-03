package com.guimaraes.produtos.repositories;

import com.guimaraes.produtos.model.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    Produto save(Produto produto);
    boolean existsByCodigo(String codigo);
    boolean existsByNome(String nome);

}
