package com.projeto.model.repository;

import com.projeto.model.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository <Pedido, Integer> {
    Pedido findById(Long id);
}
