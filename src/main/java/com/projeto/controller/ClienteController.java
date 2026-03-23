package com.projeto.controller;

import com.projeto.view.ClienteService;
import com.projeto.model.entities.Cliente;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Void> salvarCliente(@RequestBody Cliente cliente) {
        this.clienteService.salvarCliente(cliente);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Cliente> buscarClientePorNome(@RequestParam String nome) {
        return ResponseEntity.ok(this.clienteService.buscarPorNome(nome));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Cliente>> buscarTodosClientes() {
        List<Cliente> clientes = this.clienteService.buscarTodos();
        return ResponseEntity.ok(clientes);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarClientePorId(@RequestParam Long id) {
        this.clienteService.deletarPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarClientePorId(@RequestParam Long id, @RequestBody Cliente cliente) {
        this.clienteService.atualizarClientePorId(id, cliente);
        return ResponseEntity.ok().build();
    }
}

