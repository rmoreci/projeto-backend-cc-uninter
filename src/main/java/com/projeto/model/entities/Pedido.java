package com.projeto.model.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "pedido")
@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "clienteId")
    public Long clienteId;

    @Column(name = "produtoId")
    public Long produtoId;

    @Column(name = "quantidade")
    public  Integer quantidade;

}
