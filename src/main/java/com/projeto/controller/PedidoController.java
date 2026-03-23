package com.projeto.controller;

import com.projeto.view.PedidoService;
import com.projeto.model.entities.Pedido;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<Void> salvarPedido(@RequestBody Pedido pedido) {
        this.pedidoService.salvarPedido(pedido);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Pedido> buscarPorId(@RequestParam Long id) {
        return ResponseEntity.ok(this.pedidoService.buscarPorId(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Pedido>> buscarTodosPedidos() {
        List<Pedido> pedidos = this.pedidoService.buscarTodos();
        return ResponseEntity.ok(pedidos);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarPedidoPorId(@RequestParam Long id) {
        this.pedidoService.deletarPorId(id);
        return ResponseEntity.ok().build();
    }

}
