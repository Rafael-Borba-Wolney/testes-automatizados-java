package br.com.exemplo;

public class ConsultaAlunoMaiorDeIdadeStub implements ConsultaAlunoService {

    @Override
    public int buscarIdadeDoAluno(String matricula) {
        return 20;
    }
}