package br.com.exemplo;

public class UsuarioExistenteStub implements UsuarioRepository {

    @Override
    public Usuario buscarPorLogin(String login) {
        return new Usuario("rafael", "123456");
    }
}