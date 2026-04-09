package com.david.cadastrousuario.unit;

import com.david.cadastrousuario.exception.ErrosValidacaoCadastro;
import com.david.cadastrousuario.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UsuarioTest {

    @Test
    void deveCriarUsuarioComDadosValidos() {
        Usuario usuario = new Usuario("David Lins", "david1", "Senha@123");

        assertEquals("David Lins", usuario.getNome());
        assertEquals("david1", usuario.getUsuario());
    }

    @Test
    void deveAlterarNomeQuandoValorForValido() {
        Usuario usuario = new Usuario("David Lins", "david1", "Senha@123");

        usuario.alterarNome("Joao Silva");

        assertEquals("Joao Silva", usuario.getNome());
    }

    @Test
    void deveRejeitarSenhaInvalidaNaAlteracao() {
        Usuario usuario = new Usuario("David Lins", "david1", "Senha@123");

        assertThrows(ErrosValidacaoCadastro.class,
                () -> usuario.alterarSenha("senha123"));
    }
}
