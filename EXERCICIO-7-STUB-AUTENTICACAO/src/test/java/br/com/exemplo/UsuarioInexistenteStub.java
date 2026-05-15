package br.com.exemplo;

public class UsuarioInexistenteStub implements UsuarioRepository {

    @Override
    public Usuario buscarPorLogin(String login) {
        return null;
    }
}
