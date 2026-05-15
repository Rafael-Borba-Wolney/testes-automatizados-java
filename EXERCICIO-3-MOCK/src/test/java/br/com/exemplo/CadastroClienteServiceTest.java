package br.com.exemplo;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class CadastroClienteServiceTest {

    @Test
    void deveEnviarEmailQuandoClienteForCadastrado() {
        EmailService emailServiceMock = mock(EmailService.class);

        CadastroClienteService cadastroClienteService =
                new CadastroClienteService(emailServiceMock);

        Cliente cliente = new Cliente(
                "Rafael",
                "rafael@email.com"
        );

        cadastroClienteService.cadastrar(cliente);

        verify(emailServiceMock).enviarEmailBoasVindas(
                "rafael@email.com",
                "Rafael"
        );
    }
}
