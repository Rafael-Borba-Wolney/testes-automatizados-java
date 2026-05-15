package br.com.exemplo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VerificadorMaioridadeTest {

    @Test
    void devePermitirParticipacaoQuandoAlunoForMaiorDeIdade() {
        ConsultaAlunoService consultaAlunoStub = new ConsultaAlunoMaiorDeIdadeStub();

        VerificadorMaioridade verificador =
                new VerificadorMaioridade(consultaAlunoStub);

        boolean resultado = verificador.podeParticiparDoEvento("2024001");

        assertTrue(resultado);
    }

    @Test
    void naoDevePermitirParticipacaoQuandoAlunoForMenorDeIdade() {
        ConsultaAlunoService consultaAlunoStub = new ConsultaAlunoMenorDeIdadeStub();

        VerificadorMaioridade verificador =
                new VerificadorMaioridade(consultaAlunoStub);

        boolean resultado = verificador.podeParticiparDoEvento("2024002");

        assertFalse(resultado);
    }

    @Test
    void devePermitirParticipacaoQuandoAlunoTiverExatamenteDezoitoAnos() {
        ConsultaAlunoService consultaAlunoStub = new ConsultaAlunoComDezoitoAnosStub();

        VerificadorMaioridade verificador =
                new VerificadorMaioridade(consultaAlunoStub);

        boolean resultado = verificador.podeParticiparDoEvento("2024003");

        assertTrue(resultado);
    }
}
