package br.com.exemplo;

public class ConsultaAlunoMenorDeIdadeStub implements ConsultaAlunoService {

    @Override
    public int buscarIdadeDoAluno(String matricula) {
        return 17;
    }
}