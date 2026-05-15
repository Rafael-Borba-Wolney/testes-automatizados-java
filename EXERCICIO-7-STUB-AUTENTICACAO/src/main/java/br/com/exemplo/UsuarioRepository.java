package br.com.exemplo;

public interface UsuarioRepository {

    Usuario buscarPorLogin(String login);
}