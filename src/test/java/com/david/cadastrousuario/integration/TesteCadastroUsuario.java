package com.david.cadastrousuario.integration;

import com.david.cadastrousuario.service.UsuarioService;

public class TesteCadastroUsuario {
    public static void main(String[] args) {
        UsuarioService.cadastrarUsuario("Teste Um", "Teste01", "T1teste@");
    }
}
