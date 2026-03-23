package com.projeto.view;

import com.projeto.model.entities.Pedido;
import com.projeto.model.repository.PedidoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository, ClienteService clienteService, ProdutoService produtoService) {
        this.repository = repository;
//        this.clienteService = clienteService;
//        this.produtoService = produtoService;
    }

    public void salvarPedido(Pedido pedido) {
//        Long clienteId = clienteService.buscarPorNome(cliente.getNome()).getId();
//        Long produtoId = produtoService.buscarPorId(produto.getId()).getId();
        this.repository.saveAndFlush(pedido);
    }

    public Pedido buscarPorId(Long id) {
        return this.repository.findById(id);
    }

    public List<Pedido> buscarTodos() {
        return this.repository.findAll();
    }

    public void deletarPorId(Long id) {
        this.repository.deleteById(Math.toIntExact(id));
    }

}
