package br.com.exemplo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraDescontoPremiumTest {

    @Test
    void deveAplicarDescontoQuandoCompraForAcimaDoValorMinimo() {
        CalculadoraDescontoPremium calculadora = new CalculadoraDescontoPremium();

        double resultado = calculadora.calcularValorFinal(1000.00);

        assertEquals(900.00, resultado);
    }

    @Test
    void naoDeveAplicarDescontoQuandoCompraForIgualAoValorMinimo() {
        CalculadoraDescontoPremium calculadora = new CalculadoraDescontoPremium();

        double resultado = calculadora.calcularValorFinal(500.00);

        assertEquals(500.00, resultado);
    }

    @Test
    void naoDeveAplicarDescontoQuandoCompraForAbaixoDoValorMinimo() {
        CalculadoraDescontoPremium calculadora = new CalculadoraDescontoPremium();

        double resultado = calculadora.calcularValorFinal(100.00);

        assertEquals(100.00, resultado);
    }

    @Test
    void deveLancarErroQuandoValorForZero() {
        CalculadoraDescontoPremium calculadora = new CalculadoraDescontoPremium();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcularValorFinal(0.00)
        );
    }

    @Test
    void deveLancarErroQuandoValorForNegativo() {
        CalculadoraDescontoPremium calculadora = new CalculadoraDescontoPremium();

        assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcularValorFinal(-50.00)
        );
    }
}