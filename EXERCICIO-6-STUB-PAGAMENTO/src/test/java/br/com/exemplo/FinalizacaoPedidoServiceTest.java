package br.com.exemplo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class FinalizacaoPedidoServiceTest {

    @Test
    void deveFinalizarPedidoQuandoPagamentoForAprovado() {
        PagamentoService pagamentoServiceStub = mock(PagamentoService.class);

        Pedido pedido = new Pedido(1L, 100.00);

        when(pagamentoServiceStub.pagamentoAprovado(pedido))
                .thenReturn(true);

        FinalizacaoPedidoService finalizacaoPedidoService =
                new FinalizacaoPedidoService(pagamentoServiceStub);

        finalizacaoPedidoService.finalizarPedido(pedido);

        assertEquals(StatusPedido.FINALIZADO, pedido.getStatus());
    }

    @Test
    void deveRecusarPedidoQuandoPagamentoForRecusado() {
        PagamentoService pagamentoServiceStub = mock(PagamentoService.class);

        Pedido pedido = new Pedido(2L, 80.00);

        when(pagamentoServiceStub.pagamentoAprovado(pedido))
                .thenReturn(false);

        FinalizacaoPedidoService finalizacaoPedidoService =
                new FinalizacaoPedidoService(pagamentoServiceStub);

        finalizacaoPedidoService.finalizarPedido(pedido);

        assertEquals(StatusPedido.RECUSADO, pedido.getStatus());
    }
}
