package br.com.exemplo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class UsuarioServiceTest {

    @Test
    void deveCadastrarUsuario() {
        UsuarioRepository usuarioRepositoryFake = new UsuarioRepositoryFake();

        UsuarioService usuarioService =
                new UsuarioService(usuarioRepositoryFake);

        Usuario usuario = new Usuario(
                "Rafael",
                "rafael@email.com"
        );

        usuarioService.cadastrarUsuario(usuario);

        List<Usuario> usuarios = usuarioService.listarUsuarios();

        assertEquals(1, usuarios.size());
        assertEquals("Rafael", usuarios.get(0).getNome());
        assertEquals("rafael@email.com", usuarios.get(0).getEmail());
    }

    @Test
    void deveBuscarUsuarioPorEmail() {
        UsuarioRepository usuarioRepositoryFake = new UsuarioRepositoryFake();

        UsuarioService usuarioService =
                new UsuarioService(usuarioRepositoryFake);

        Usuario usuario = new Usuario(
                "Ana",
                "ana@email.com"
        );

        usuarioService.cadastrarUsuario(usuario);

        Usuario usuarioEncontrado =
                usuarioService.buscarUsuarioPorEmail("ana@email.com");

        assertNotNull(usuarioEncontrado);
        assertEquals("Ana", usuarioEncontrado.getNome());
        assertEquals("ana@email.com", usuarioEncontrado.getEmail());
    }

    @Test
    void deveRetornarNullQuandoEmailNaoExistir() {
        UsuarioRepository usuarioRepositoryFake = new UsuarioRepositoryFake();

        UsuarioService usuarioService =
                new UsuarioService(usuarioRepositoryFake);

        Usuario usuarioEncontrado =
                usuarioService.buscarUsuarioPorEmail("naoexiste@email.com");

        assertNull(usuarioEncontrado);
    }
}