package br.com.exemplo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraCaixaEletronicoTest {

    @Test
    void deveSomarDoisNumerosInteiros() {
        LoggerService loggerDummy = new LoggerDummy();

        CalculadoraCaixaEletronico calculadora =
                new CalculadoraCaixaEletronico(loggerDummy);

        int resultado = calculadora.somar(10, 5);

        assertEquals(15, resultado);
    }

    @Test
    void deveSomarNumerosNegativos() {
        LoggerService loggerDummy = new LoggerDummy();

        CalculadoraCaixaEletronico calculadora =
                new CalculadoraCaixaEletronico(loggerDummy);

        int resultado = calculadora.somar(-10, -5);

        assertEquals(-15, resultado);
    }

    @Test
    void deveSomarNumeroPositivoComNegativo() {
        LoggerService loggerDummy = new LoggerDummy();

        CalculadoraCaixaEletronico calculadora =
                new CalculadoraCaixaEletronico(loggerDummy);

        int resultado = calculadora.somar(10, -3);

        assertEquals(7, resultado);
    }
}