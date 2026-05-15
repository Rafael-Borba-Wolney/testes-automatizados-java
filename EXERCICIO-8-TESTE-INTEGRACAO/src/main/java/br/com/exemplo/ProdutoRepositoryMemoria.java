package br.com.exemplo;

import java.util.ArrayList;
import java.util.List;

public class ProdutoRepositoryMemoria implements ProdutoRepository {

    private List<Produto> produtos = new ArrayList<>();

    @Override
    public void salvar(Produto produto) {
        produtos.add(produto);
    }

    @Override
    public Produto buscarPorId(Long id) {
        for (Produto produto : produtos) {
            if (produto.getId().equals(id)) {
                return produto;
            }
        }

        return null;
    }

    @Override
    public List<Produto> listarTodos() {
        return produtos;
    }
}
