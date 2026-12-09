package com.guimaraes.produtos.model.entities;

import com.guimaraes.produtos.enums.CategoriaProduto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false, length = 8)
    private String codigo;

    @NotBlank
    @Size(max = 100)
    @Column(unique = true)
    private String nome;

    @NotBlank
    @Size(max = 100)
    private String marca;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_produto")
    private CategoriaProduto categoriaProduto;

    @NotNull
    @Positive
    private BigDecimal preco;

    @CreationTimestamp
    @Column(name = "registrado_em", updatable = false)
    private LocalDateTime registradoEm;

}
