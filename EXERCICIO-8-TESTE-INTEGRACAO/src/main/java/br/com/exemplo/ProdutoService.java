package br.com.exemplo;

import java.util.List;

public class ProdutoService {

    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public void cadastrarProduto(Produto produto) {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }

        if (produto.getPreco() <= 0) {
            throw new IllegalArgumentException("O preço do produto deve ser maior que zero.");
        }

        produtoRepository.salvar(produto);
    }

    public Produto consultarProduto(Long id) {
        return produtoRepository.buscarPorId(id);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.listarTodos();
    }
}