package com.projeto.view;

import com.projeto.model.entities.Cliente;
import com.projeto.model.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public void salvarCliente(Cliente cliente) {
        cliente.setClienteDesde(LocalDate.now());
        this.repository.saveAndFlush(cliente);
    }

    public Cliente buscarPorNome(String nome) {
        return this.repository.findByNome(nome).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public List<Cliente> buscarTodos() {
        return this.repository.findAll();
    }

    public void deletarPorId(Long id) {
        this.repository.deleteById(Math.toIntExact(id));
    }

    public void atualizarClientePorId(Long id, Cliente cliente) {
        Cliente clienteEntity = this.repository.findById(Math.toIntExact(id)).orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
        Cliente clienteAtualizado = Cliente.builder()
                .nome(cliente.getNome() != null ? cliente.getNome() : clienteEntity.getNome())
                .id(clienteEntity.getId())
                .clienteDesde(cliente.getClienteDesde() != null ? cliente.getClienteDesde() : clienteEntity.getClienteDesde())
                .build();
        this.repository.saveAndFlush(clienteAtualizado);
    }
}
