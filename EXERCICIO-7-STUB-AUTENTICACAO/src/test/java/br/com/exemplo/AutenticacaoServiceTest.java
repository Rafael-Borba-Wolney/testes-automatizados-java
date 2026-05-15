package br.com.exemplo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AutenticacaoServiceTest {

    @Test
    void naoDeveAutenticarQuandoUsuarioNaoExistir() {
        UsuarioRepository usuarioRepositoryStub = new UsuarioInexistenteStub();

        AutenticacaoService autenticacaoService =
                new AutenticacaoService(usuarioRepositoryStub);

        boolean resultado = autenticacaoService.autenticar("usuario_inexistente", "123456");

        assertFalse(resultado);
    }

    @Test
    void naoDeveAutenticarQuandoSenhaForIncorreta() {
        UsuarioRepository usuarioRepositoryStub = new UsuarioExistenteStub();

        AutenticacaoService autenticacaoService =
                new AutenticacaoService(usuarioRepositoryStub);

        boolean resultado = autenticacaoService.autenticar("rafael", "senha_errada");

        assertFalse(resultado);
    }

    @Test
    void deveAutenticarQuandoUsuarioESenhaForemCorretos() {
        UsuarioRepository usuarioRepositoryStub = new UsuarioExistenteStub();

        AutenticacaoService autenticacaoService =
                new AutenticacaoService(usuarioRepositoryStub);

        boolean resultado = autenticacaoService.autenticar("rafael", "123456");

        assertTrue(resultado);
    }
}
