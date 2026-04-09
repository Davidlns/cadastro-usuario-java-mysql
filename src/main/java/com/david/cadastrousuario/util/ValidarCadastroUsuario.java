package com.david.cadastrousuario.util;

import com.david.cadastrousuario.exception.ErrosValidacaoCadastro;

public class ValidarCadastroUsuario {

    public static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw ErrosValidacaoCadastro.nomeVazio();
        }else if (nome.length() < 3) {
            throw ErrosValidacaoCadastro.nomeCurto();
        }else if (!nome.trim().contains(" ")) {
            throw ErrosValidacaoCadastro.nomeSobrenome();
        }else if (nome.matches(".*\\d.*")){
            throw ErrosValidacaoCadastro.nomeContemNumero();
        }
    }

    public static void validarUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw ErrosValidacaoCadastro.usuarioVazio();
        }else if (usuario.length() < 5) {
            throw ErrosValidacaoCadastro.usuarioCurto();
        }else if (!usuario.matches(".*\\d.*")) {
            throw ErrosValidacaoCadastro.usuarioSemNumeros();
        }
    }

    public static void validarSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw ErrosValidacaoCadastro.senhaVazio();
        }else if (senha.length() < 8) {
            throw ErrosValidacaoCadastro.senhaCurta();
        }else if(!senha.matches(".*\\d.*")) {
            throw ErrosValidacaoCadastro.senhaSemNumeros();
        }else if(!senha.matches(".*[^a-zA-Z0-9].*")){
            throw ErrosValidacaoCadastro.senhaCaracteresEspeciais();
        }else if(!senha.matches(".*[A-Z].*")){
            throw ErrosValidacaoCadastro.senhaMaiusculas();
        }
    }

    public static void validarConstrutor(String nome, String usuario, String senha) {
        validarNome(nome);
        validarUsuario(usuario);
        validarSenha(senha);
    }
}
