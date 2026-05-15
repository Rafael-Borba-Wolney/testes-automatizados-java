package br.com.exemplo;

public class CalculadoraDescontoPremium {

    private static final double VALOR_MINIMO_PARA_DESCONTO = 500.00;
    private static final double PERCENTUAL_DESCONTO = 0.10;

    public double calcularValorFinal(double valorCompra) {
        if (valorCompra <= 0) {
            throw new IllegalArgumentException("O valor da compra deve ser maior que zero.");
        }

        if (valorCompra > VALOR_MINIMO_PARA_DESCONTO) {
            return valorCompra - (valorCompra * PERCENTUAL_DESCONTO);
        }

        return valorCompra;
    }
}
