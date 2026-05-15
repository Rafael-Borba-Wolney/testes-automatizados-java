package br.com.exemplo;

public class AutenticacaoService {

    private UsuarioRepository usuarioRepository;

    public AutenticacaoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public boolean autenticar(String login, String senha) {
        Usuario usuario = usuarioRepository.buscarPorLogin(login);

        if (usuario == null) {
            return false;
        }

        if (!usuario.getSenha().equals(senha)) {
            return false;
        }

        return true;
    }
}
