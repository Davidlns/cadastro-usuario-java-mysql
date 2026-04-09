package com.david.cadastrousuario.unit;

import com.david.cadastrousuario.exception.ErrosValidacaoCadastro;
import com.david.cadastrousuario.util.ValidarCadastroUsuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidarCadastroUsuarioTest {

    @Test
    void deveAceitarNomeComNomeESobrenomeSemNumeros() {
        assertDoesNotThrow(() -> ValidarCadastroUsuario.validarNome("David Lins"));
    }

    @Test
    void deveRejeitarNomeComNumeros() {
        assertThrows(ErrosValidacaoCadastro.class,
                () -> ValidarCadastroUsuario.validarNome("David1 Lins"));
    }

    @Test
    void deveRejeitarUsuarioSemNumero() {
        assertThrows(ErrosValidacaoCadastro.class,
                () -> ValidarCadastroUsuario.validarUsuario("david"));
    }

    @Test
    void deveAceitarUsuarioComPeloMenosCincoCaracteresEUmNumero() {
        assertDoesNotThrow(() -> ValidarCadastroUsuario.validarUsuario("david1"));
    }

    @Test
    void deveRejeitarSenhaSemMaiuscula() {
        assertThrows(ErrosValidacaoCadastro.class,
                () -> ValidarCadastroUsuario.validarSenha("senha@123"));
    }

    @Test
    void deveAceitarSenhaForteBasica() {
        assertDoesNotThrow(() -> ValidarCadastroUsuario.validarSenha("Senha@123"));
    }
}
