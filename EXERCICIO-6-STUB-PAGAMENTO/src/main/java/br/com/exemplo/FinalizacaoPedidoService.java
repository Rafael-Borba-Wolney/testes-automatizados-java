package br.com.exemplo;

public class FinalizacaoPedidoService {

    private PagamentoService pagamentoService;

    public FinalizacaoPedidoService(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    public void finalizarPedido(Pedido pedido) {
        boolean pagamentoAprovado = pagamentoService.pagamentoAprovado(pedido);

        if (pagamentoAprovado) {
            pedido.finalizar();
        } else {
            pedido.recusar();
        }
    }
}
