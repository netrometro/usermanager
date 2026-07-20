package br.com.usermanager.service;

import static org.junit.Assert.assertThrows;

import org.junit.Test;

import br.com.usermanager.exception.ValidacaoException;
import br.com.usermanager.model.Usuario;

public class UsuarioServiceTest {

    @Test
    public void deveLancarExcecaoQuandoNomeForNulo() {

        Usuario usuario = new Usuario();

        usuario.setNome(null);

        UsuarioService service = new UsuarioService();

        assertThrows(
                ValidacaoException.class,
                () -> service.cadastrar(usuario));

    }
    
    @Test
    public void deveCadastrarUsuarioQuandoNomeForValido() {

        Usuario usuario = new Usuario();

        usuario.setNome("João");

        UsuarioService service = new UsuarioService();

        service.cadastrar(usuario);

    }
}