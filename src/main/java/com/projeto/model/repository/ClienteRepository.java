package com.projeto.model.repository;

import com.projeto.model.entities.Cliente;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByNome(String nome);

    List<Cliente> id(Long id);
}
