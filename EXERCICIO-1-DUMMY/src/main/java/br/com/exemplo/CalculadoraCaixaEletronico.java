package br.com.exemplo;

public class CalculadoraCaixaEletronico {

    private LoggerService loggerService;

    public CalculadoraCaixaEletronico(LoggerService loggerService) {
        this.loggerService = loggerService;
    }

    public int somar(int numero1, int numero2) {
        return numero1 + numero2;
    }
}