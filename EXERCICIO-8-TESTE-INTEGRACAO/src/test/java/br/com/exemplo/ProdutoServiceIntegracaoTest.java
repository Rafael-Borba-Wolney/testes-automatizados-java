package br.com.exemplo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProdutoServiceIntegracaoTest {

    @Test
    void deveCadastrarEConsultarProduto() {
        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();

        ProdutoService produtoService =
                new ProdutoService(produtoRepository);

        Produto produto = new Produto(
                1L,
                "Notebook",
                3500.00
        );

        produtoService.cadastrarProduto(produto);

        Produto produtoEncontrado =
                produtoService.consultarProduto(1L);

        assertNotNull(produtoEncontrado);
        assertEquals(1L, produtoEncontrado.getId());
        assertEquals("Notebook", produtoEncontrado.getNome());
        assertEquals(3500.00, produtoEncontrado.getPreco());
    }

    @Test
    void deveListarTodosOsProdutosCadastrados() {
        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();

        ProdutoService produtoService =
                new ProdutoService(produtoRepository);

        Produto produto1 = new Produto(
                1L,
                "Mouse",
                80.00
        );

        Produto produto2 = new Produto(
                2L,
                "Teclado",
                150.00
        );

        produtoService.cadastrarProduto(produto1);
        produtoService.cadastrarProduto(produto2);

        List<Produto> produtos = produtoService.listarProdutos();

        assertEquals(2, produtos.size());
        assertEquals("Mouse", produtos.get(0).getNome());
        assertEquals("Teclado", produtos.get(1).getNome());
    }

    @Test
    void deveRetornarNullQuandoProdutoNaoExistir() {
        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();

        ProdutoService produtoService =
                new ProdutoService(produtoRepository);

        Produto produtoEncontrado =
                produtoService.consultarProduto(99L);

        assertNull(produtoEncontrado);
    }

    @Test
    void naoDeveCadastrarProdutoComNomeVazio() {
        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();

        ProdutoService produtoService =
                new ProdutoService(produtoRepository);

        Produto produto = new Produto(
                1L,
                "",
                100.00
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> produtoService.cadastrarProduto(produto)
        );
    }

    @Test
    void naoDeveCadastrarProdutoComPrecoInvalido() {
        ProdutoRepository produtoRepository = new ProdutoRepositoryMemoria();

        ProdutoService produtoService =
                new ProdutoService(produtoRepository);

        Produto produto = new Produto(
                1L,
                "Monitor",
                0.00
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> produtoService.cadastrarProduto(produto)
        );
    }
}
