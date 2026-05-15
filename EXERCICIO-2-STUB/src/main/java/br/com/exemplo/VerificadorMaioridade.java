package br.com.exemplo;

public class VerificadorMaioridade {

    private ConsultaAlunoService consultaAlunoService;

    public VerificadorMaioridade(ConsultaAlunoService consultaAlunoService) {
        this.consultaAlunoService = consultaAlunoService;
    }

    public boolean podeParticiparDoEvento(String matricula) {
        int idade = consultaAlunoService.buscarIdadeDoAluno(matricula);

        return idade >= 18;
    }
}
