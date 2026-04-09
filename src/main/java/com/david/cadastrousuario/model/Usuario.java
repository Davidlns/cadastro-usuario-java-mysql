package com.david.cadastrousuario.model;

import com.david.cadastrousuario.util.ValidarCadastroUsuario;

public class Usuario {

    private String nome;
    private String usuario;
    private String senha;

    public Usuario(String nome, String usuario, String senha) {

        ValidarCadastroUsuario.validarConstrutor(nome, usuario, senha);
        this.nome = nome;
        this.usuario = usuario;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getSenha() {
        return senha;
    }

    public void alterarNome(String nome) {
        ValidarCadastroUsuario.validarNome(nome);
        this.nome = nome;
    }

    public void alterarUsuario(String usuario) {
        ValidarCadastroUsuario.validarUsuario(usuario);
        this.usuario = usuario;
    }

    public void alterarSenha(String senha) {
        ValidarCadastroUsuario.validarSenha(senha);
        this.senha = senha;
    }
}
