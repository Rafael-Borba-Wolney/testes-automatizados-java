package br.com.exemplo;

import java.util.List;

public interface ProdutoRepository {

    void salvar(Produto produto);

    Produto buscarPorId(Long id);

    List<Produto> listarTodos();
}
