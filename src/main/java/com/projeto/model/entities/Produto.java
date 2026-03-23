package com.projeto.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="produto")
@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "nome")
    public String nome;

    @Column(name = "preco")
    public BigDecimal preco;

    @Column(name = "estoque")
    public Boolean estoque;
}
