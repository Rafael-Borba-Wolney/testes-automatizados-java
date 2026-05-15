package br.com.exemplo;

public class ConsultaAlunoComDezoitoAnosStub implements ConsultaAlunoService {

    @Override
    public int buscarIdadeDoAluno(String matricula) {
        return 18;
    }
}