package com.projeto.controller;

import com.projeto.view.ProdutoService;
import com.projeto.model.entities.Produto;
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
@RequestMapping("/produto")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Void> salvarProduto(@RequestBody Produto produto) {
        this.produtoService.salvarProduto(produto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Produto> buscarProdutoPorId(@RequestParam Long id) {
        return ResponseEntity.ok(this.produtoService.buscarPorId(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Produto>> buscarTodosProdutos() {
        List<Produto> produtos = this.produtoService.buscarTodos();
        return ResponseEntity.ok(produtos);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarProduto(@RequestParam Long id) {
        this.produtoService.deletarPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarProduto(@RequestParam Long id, @RequestBody Produto produto) {
        this.produtoService.atualizarProdutoPorId(id, produto);
        return ResponseEntity.ok().build();
    }
}
