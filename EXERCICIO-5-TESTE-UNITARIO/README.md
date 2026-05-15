# Exercício 5 - Teste Unitário

## Descrição do exercício

Este projeto representa uma empresa de vendas que deseja automatizar o cálculo de descontos aplicados em compras realizadas por clientes premium.

Compras acima de determinado valor devem receber desconto automático, enquanto valores inválidos devem ser tratados como erro.

---

## Regra de negócio implementada

A classe `CalculadoraDescontoPremium` aplica as seguintes regras:

1. Compras com valor menor ou igual a zero são inválidas.
2. Compras acima de R$ 500,00 recebem 10% de desconto.
3. Compras iguais ou abaixo de R$ 500,00 não recebem desconto.

---

## Classe principal

A classe principal do projeto é:

```java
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