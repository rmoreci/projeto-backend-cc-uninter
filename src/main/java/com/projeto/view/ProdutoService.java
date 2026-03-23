package com.projeto.view;

import com.projeto.model.entities.Produto;
import com.projeto.model.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public void salvarProduto(Produto produto) {
        this.repository.saveAndFlush(produto);
    }

    public Produto buscarPorId(Long id) {
        return this.repository.findById(Math.toIntExact(id)).orElseThrow(
                () -> new RuntimeException("Produto não encontrado")
        );
    }

    public void deletarPorId(Long id) {
        this.repository.deleteById(Math.toIntExact(id));
    }

    public List<Produto> buscarTodos() {
        return this.repository.findAll();
    }

    public void atualizarProdutoPorId(Long id, Produto produto) {
        Produto produtoEntity = this.repository.findById(Math.toIntExact(id)).orElseThrow(
                ()-> new RuntimeException("Produto não encontrado")
        );
        Produto produtoAtualizado = Produto.builder()
                .nome(produto.getNome() != null ? produto.getNome(): produtoEntity.getNome())
                .id(produto.getId())
                .preco(produto.getPreco() != null ? produto.getPreco() : produtoEntity.getPreco())
                .estoque(produto.getEstoque() != null ? produto.getEstoque() : produtoEntity.getEstoque())
                .build();
        this.repository.saveAndFlush(produtoAtualizado);
    }
}
