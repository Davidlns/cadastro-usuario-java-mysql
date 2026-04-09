package com.david.cadastrousuario.service;

import com.david.cadastrousuario.exception.ErrosValidacaoCadastro;
import com.david.cadastrousuario.model.Usuario;
import com.david.cadastrousuario.repository.UsuarioRepository;

public class UsuarioService {

    public static void cadastrarUsuario(String nome, String usuario, String senha) {
        Usuario novoUsuario = new Usuario(nome, usuario, senha);
        UsuarioRepository.salvar(novoUsuario);
    }

    public static boolean autenticarLogin(String usuario, String senha) {
        return UsuarioRepository.autenticarSenha(usuario, senha);
    }

    public static String retornarNome(String usuario){
        if(UsuarioRepository.buscarNome(usuario)  == null){
            throw new ErrosValidacaoCadastro("Ocorreu um erro!! verifique seu usuário e tente novamente.");
        }else{
            return UsuarioRepository.buscarNome(usuario);
        }
    }
}
