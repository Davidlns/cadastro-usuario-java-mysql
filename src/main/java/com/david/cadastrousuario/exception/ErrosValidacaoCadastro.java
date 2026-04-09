package com.david.cadastrousuario.exception;

public class ErrosValidacaoCadastro extends RuntimeException {

    public ErrosValidacaoCadastro(String message) {
        super(message);
    }

    //dados em branco
    public static ErrosValidacaoCadastro nomeVazio() {
        throw new ErrosValidacaoCadastro("O nome e Obrigatorio!");
    }

    public static ErrosValidacaoCadastro usuarioVazio() {
        throw new ErrosValidacaoCadastro("O usuario e obrigatorio!");
    }

    public static ErrosValidacaoCadastro senhaVazio() {
        throw new ErrosValidacaoCadastro("A senha e obrigatoria!");
    }

    //regras de cadastro

    //erros de nome
    public static ErrosValidacaoCadastro nomeCurto() {
        throw new ErrosValidacaoCadastro("O nome deve conter pelo menos 3 caracteres!");
    }
    public static ErrosValidacaoCadastro nomeSobrenome() {
        throw new ErrosValidacaoCadastro("O campo nome deve conter Nome e Sobrenome!");
    }
    public static ErrosValidacaoCadastro nomeContemNumero() {
        throw new ErrosValidacaoCadastro("O campo nome deve conter apenas letras!");
    }

    //erros de usuario
    public static ErrosValidacaoCadastro usuarioCurto() {
        throw new ErrosValidacaoCadastro("O usuario deve conter pelo menos 5 caracteres!");
    }
    public static ErrosValidacaoCadastro usuarioSemNumeros() {
        throw new ErrosValidacaoCadastro("O usuario deve conter pelo menos 1 numero");
    }

    //erros de senha
    public static ErrosValidacaoCadastro senhaCurta() {
        throw new ErrosValidacaoCadastro("A senha deve conter pelo menos 8 caracteres!");
    }
    public static ErrosValidacaoCadastro senhaSemNumeros() {
        throw new ErrosValidacaoCadastro("A senha deve conter pelo menos 1 numero!");
    }
    public static ErrosValidacaoCadastro senhaCaracteresEspeciais() {
        throw new ErrosValidacaoCadastro("A senha deve conter pelo menos 1 caractere especial(@./,)");
    }
    public static ErrosValidacaoCadastro senhaMaiusculas() {
        throw new ErrosValidacaoCadastro("A senha deve conter pelo menos 1 letra maiuscula");
    }

}
