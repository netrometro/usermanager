package br.com.usermanager.service;

import br.com.usermanager.exception.ValidacaoException;
import br.com.usermanager.model.Usuario;

public class UsuarioService {

    public void cadastrar(Usuario usuario) {

	    	validarNome(usuario);

    }
    
    private void validarNome(Usuario usuario) {

        if (usuario.getNome() == null
                || usuario.getNome().trim().isEmpty()) {

            throw new ValidacaoException(
                    "Nome é obrigatório.");

        }

    }

}