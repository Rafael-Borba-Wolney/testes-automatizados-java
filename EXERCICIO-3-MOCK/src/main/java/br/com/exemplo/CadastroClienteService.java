package br.com.exemplo;

public class CadastroClienteService {

    private EmailService emailService;

    public CadastroClienteService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void cadastrar(Cliente cliente) {
        // Aqui poderia salvar no banco de dados futuramente

        emailService.enviarEmailBoasVindas(
                cliente.getEmail(),
                cliente.getNome()
        );
    }
}